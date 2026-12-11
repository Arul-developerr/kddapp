package com.example.feature.prices

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Scale
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.core.designsystem.AccessibleTrendChart
import com.example.core.designsystem.CinematicScaffold
import com.example.core.designsystem.DockTab
import com.example.core.designsystem.EditorialHero
import com.example.core.designsystem.GlassFieldCard
import com.example.core.designsystem.LimeButton
import com.example.core.designsystem.SecondaryForestButton
import com.example.core.designsystem.SmartBanner
import com.example.core.designsystem.StatusPill
import com.example.core.designsystem.ThulirChoiceChip
import com.example.core.designsystem.ThulirColors
import com.example.core.designsystem.ThulirField
import com.example.core.designsystem.VignetteCardRow
import com.example.core.i18n.ThulirText
import com.example.domain.engine.PaiseFinanceEngine
import com.example.domain.engine.PriceRankEngine
import com.example.navigation.ScreenIds
import com.example.presentation.ThulirAppState
import com.example.presentation.ThulirViewModel

@Composable
fun PriceCompareScreenHost(
    screenId: Int,
    argId: String,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    when (screenId) {
        ScreenIds.PRICE_COMPARISON_HOME -> PriceComparisonHome038(state, viewModel, onNavigate, onSelectTab, onBack)
        ScreenIds.PRODUCT_SEARCH_RESULTS -> ProductSearchResults039(argId, state, viewModel, onNavigate, onBack)
        ScreenIds.SHOP_COMPARISON -> ShopComparison040(argId, state, viewModel, onNavigate, onBack)
        ScreenIds.PRODUCT_PRICE_HISTORY -> ProductPriceHistory041(argId, state, onNavigate, onBack)
        ScreenIds.SHOP_DETAILS -> ShopDetails042(argId, state, onNavigate, onBack)
        ScreenIds.TRUE_COST_CALCULATOR -> TrueCostCalculator043(argId, state, onBack)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PriceComparisonHome038(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    var query by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }
    val categories = listOf("All", "Seeds", "Fertilizer", "Bio-Input", "Equipment")

    val matchingSkus = remember(state.skus, query, selectedCategory) {
        state.skus.filter { sku ->
            val catOk = selectedCategory == "All" || sku.category.equals(selectedCategory, ignoreCase = true)
            val qOk = query.isBlank() || sku.name.contains(query, true) || sku.brand.contains(query, true)
            catOk && qOk
        }
    }

    CinematicScaffold(
        screenTag = "screen_038",
        showBack = true,
        activeTab = DockTab.MARKET,
        showDemoBanner = true,
        unreadCount = state.notifications.count { !it.read },
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") },
        onSelectTab = onSelectTab
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = ThulirText.pick(locale, "INPUT PRICE COMPARE", "உள்ளீட்டு விலை ஒப்பீடு"),
                title = ThulirText.pick(locale, "Compare exact packs nearby", "அருகிலுள்ள கடைகளில் துல்லிய ஒப்பீடு"),
                subtitle = ThulirText.pick(
                    locale,
                    "Matches identical SKU brand and pack size only. Prices show shop timestamps and freshness.",
                    "ஒரே பிராண்ட் மற்றும் பேக் அளவு மட்டுமே ஒப்பிடப்படும். கடை புதுப்பிப்பு நேரம் காட்டப்படும்."
                )
            )

            Column(
                modifier = Modifier.padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ThulirField(
                    label = ThulirText.pick(locale, "Search agri input SKU", "உள்ளீட்டு பொருளைத் தேடுங்கள்"),
                    value = query,
                    onValueChange = { query = it },
                    placeholder = "Neem oil 1L, DAP 50kg, Paddy seed...",
                    tag = "price_search_input",
                    onDone = { onNavigate(ScreenIds.PRODUCT_SEARCH_RESULTS, query) }
                )

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    categories.forEach { cat ->
                        ThulirChoiceChip(
                            label = cat,
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = cat }
                        )
                    }
                }

                SecondaryForestButton(
                    text = ThulirText.pick(locale, "Search Exact SKUs", "துல்லிய பேக் தேடல்"),
                    onClick = { onNavigate(ScreenIds.PRODUCT_SEARCH_RESULTS, query) },
                    tag = "open_sku_search_btn"
                )

                SmartBanner(onClick = { onNavigate(ScreenIds.TRUE_COST_CALCULATOR, state.selectedSkuId) }) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                ThulirText.pick(locale, "True Cost Calculator", "மொத்த உண்மை செலவு கணக்கீடு"),
                                style = MaterialTheme.typography.titleMedium,
                                color = ThulirColors.IvoryText
                            )
                            Text(
                                ThulirText.pick(locale, "Include travel + loading cost in exact ₹ paise", "பயண + ஏற்றுதல் செலவைச் சேர்த்து கணக்கிடுங்கள்"),
                                style = MaterialTheme.typography.bodyMedium,
                                color = ThulirColors.SageSecondary
                            )
                        }
                        StatusPill(text = "₹ Exact", isGold = true)
                    }
                }

                matchingSkus.forEach { sku ->
                    val offersForSku = state.shopPrices.filter { it.skuId == sku.skuId }
                    val minPrice = offersForSku.minOfOrNull { it.pricePaise }
                    VignetteCardRow(
                        title = sku.name,
                        subtitle = "${sku.brand} · ${sku.packQuantity} ${sku.packUnit} · ${
                            minPrice?.let { "From ${PaiseFinanceEngine.formatInr(it)} (${offersForSku.size} shops)" } ?: "No shop quotes yet"
                        }",
                        badge = sku.category,
                        icon = Icons.Filled.Scale,
                        tag = "sku_card_${sku.skuId}",
                        onClick = {
                            viewModel.selectSku(sku.skuId)
                            onNavigate(ScreenIds.SHOP_COMPARISON, sku.skuId)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun ProductSearchResults039(
    initialQuery: String,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    var query by remember { mutableStateOf(initialQuery) }
    val filtered = remember(state.skus, query) {
        if (query.isBlank()) state.skus
        else state.skus.filter {
            it.name.contains(query, true) || it.brand.contains(query, true) || it.category.contains(query, true)
        }
    }

    CinematicScaffold(
        screenTag = "screen_039",
        showBack = true,
        showDemoBanner = true,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "SKU CATALOG",
                title = ThulirText.pick(locale, "Exact pack matches", "துல்லிய பேக் முடிவுகள்"),
                subtitle = ThulirText.pick(
                    locale,
                    "Different pack weights are listed separately so comparisons stay honest.",
                    "வேறுபட்ட எடைகள் தனித்தனியாக காட்டப்படும்."
                )
            )

            ThulirField(
                label = ThulirText.pick(locale, "Filter SKU", "பொருளை வடிகட்டுக"),
                value = query,
                onValueChange = { query = it },
                placeholder = "e.g., Neem, Urea, Seed",
                tag = "sku_filter_input"
            )

            if (filtered.isEmpty()) {
                GlassFieldCard {
                    Text(
                        ThulirText.pick(locale, "No matching SKU found in sample catalog.", "மாதிரி பட்டியலில் பொருந்தும் பொருள் இல்லை."),
                        style = MaterialTheme.typography.titleMedium,
                        color = ThulirColors.InkPrimary
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        ThulirText.pick(locale, "Try clearing the filter or searching by category (Seeds, Fertilizer, Bio-Input).", "வடிகட்டியை அழித்து மீண்டும் முயற்சிக்கவும்."),
                        style = MaterialTheme.typography.bodyMedium,
                        color = ThulirColors.InkMuted
                    )
                }
            } else {
                filtered.forEach { sku ->
                    val quoteCount = state.shopPrices.count { it.skuId == sku.skuId }
                    VignetteCardRow(
                        title = sku.name,
                        subtitle = "Pack: ${sku.packQuantity} ${sku.packUnit} · Brand: ${sku.brand} · $quoteCount demo quotes",
                        badge = sku.category,
                        icon = Icons.Filled.Storefront,
                        onClick = {
                            viewModel.selectSku(sku.skuId)
                            onNavigate(ScreenIds.SHOP_COMPARISON, sku.skuId)
                        }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ShopComparison040(
    argSkuId: String,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    val skuId = argSkuId.ifBlank { state.selectedSkuId }
    val sku = state.skus.firstOrNull { it.skuId == skuId } ?: state.skus.first()
    var radiusKm by remember { mutableStateOf<Double?>(null) }
    var sortByDistance by remember { mutableStateOf(false) }

    val entriesForSku = remember(state.shopPrices, sku.skuId) {
        state.shopPrices.filter { it.skuId == sku.skuId }
    }
    val ranked = remember(entriesForSku, state.profile.lat, state.profile.lon, radiusKm, sortByDistance) {
        PriceRankEngine.rankShops(
            entries = entriesForSku,
            userLat = state.profile.lat,
            userLon = state.profile.lon,
            radiusKm = radiusKm,
            sortByDistance = sortByDistance
        )
    }

    CinematicScaffold(
        screenTag = "screen_040",
        showBack = true,
        showDemoBanner = true,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "${sku.brand} · ${sku.packQuantity} ${sku.packUnit}",
                title = sku.name,
                subtitle = ThulirText.pick(
                    locale,
                    "Fresh quotes (≤7 days) rank ahead of stale entries. Confirm stock with the shop before travelling.",
                    "புதிய விலை (≤7 நாட்கள்) முதலில் காட்டப்படும். பயணிக்கும் முன் இருப்பை உறுதிசெய்க."
                )
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ThulirChoiceChip("Lowest price", !sortByDistance, { sortByDistance = false })
                ThulirChoiceChip("Nearest", sortByDistance, { sortByDistance = true })
                ThulirChoiceChip("All distances", radiusKm == null, { radiusKm = null })
                ThulirChoiceChip("≤ 15 km", radiusKm == 15.0, { radiusKm = 15.0 })
                ThulirChoiceChip("≤ 35 km", radiusKm == 35.0, { radiusKm = 35.0 })
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SecondaryForestButton(
                    text = ThulirText.pick(locale, "Price History", "விலை வரலாறு"),
                    onClick = { onNavigate(ScreenIds.PRODUCT_PRICE_HISTORY, sku.skuId) },
                    modifier = Modifier.weight(1f),
                    tag = "view_price_history_btn"
                )
                SecondaryForestButton(
                    text = ThulirText.pick(locale, "True Cost", "உண்மை செலவு"),
                    onClick = { onNavigate(ScreenIds.TRUE_COST_CALCULATOR, sku.skuId) },
                    modifier = Modifier.weight(1f),
                    tag = "open_true_cost_btn"
                )
            }

            if (ranked.isEmpty()) {
                GlassFieldCard {
                    Text(
                        ThulirText.pick(locale, "No shops within this radius.", "இந்த தூரத்திற்குள் கடைகள் இல்லை."),
                        style = MaterialTheme.typography.titleMedium,
                        color = ThulirColors.InkPrimary
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        ThulirText.pick(locale, "Expand the radius to 'All distances' to inspect nearby districts.", "அனைத்து தூரங்களையும் தேர்ந்தெடுத்து பார்க்கவும்."),
                        style = MaterialTheme.typography.bodyMedium,
                        color = ThulirColors.InkMuted
                    )
                }
            } else {
                ranked.forEach { item ->
                    val distLabel = item.distanceKm?.let { "$it km away" } ?: "Distance unavailable"
                    GlassFieldCard(
                        onClick = { onNavigate(ScreenIds.SHOP_DETAILS, item.entry.shop.id) }
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    item.entry.shop.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = ThulirColors.InkPrimary
                                )
                                Text(
                                    "${item.entry.shop.village}, ${item.entry.shop.district} · $distLabel",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = ThulirColors.InkMuted
                                )
                            }
                            Text(
                                PaiseFinanceEngine.formatInr(item.entry.pricePaise),
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                color = ThulirColors.InkPrimary
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            StatusPill(
                                text = if (item.entry.inStock) "In stock (shop reported)" else "Out of stock",
                                isError = !item.entry.inStock
                            )
                            StatusPill(
                                text = if (item.isStale) "Stale · ${item.entry.updatedLabel}" else item.entry.updatedLabel,
                                isWarning = item.isStale
                            )
                            if (item.entry.shop.verified) {
                                StatusPill(text = "Verified shop", isGold = true)
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun ProductPriceHistory041(
    argSkuId: String,
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    val sku = state.skus.firstOrNull { it.skuId == argSkuId } ?: state.skus.first()
    val base = state.shopPrices.firstOrNull { it.skuId == sku.skuId }?.pricePaise ?: 48000L

    // Explicit missing data gap (Week 3 = null) per spec: never fabricate continuous line across gaps
    val points = remember(base) {
        listOf(
            "Week 1 (Nov 12)" to (base - 2500L),
            "Week 2 (Nov 19)" to (base - 1000L),
            "Week 3 (Nov 26)" to null,
            "Week 4 (Dec 03)" to (base + 500L),
            "Week 5 (Dec 10)" to base
        )
    }

    CinematicScaffold(
        screenTag = "screen_041",
        showBack = true,
        showDemoBanner = true,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "SKU PRICE TREND (DEMO)",
                title = sku.name,
                subtitle = ThulirText.pick(
                    locale,
                    "Missing shop reporting weeks are shown as honest gaps rather than interpolated estimates.",
                    "அறிக்கை இல்லாத வாரங்கள் இடைவெளியாக காட்டப்படும்."
                )
            )

            AccessibleTrendChart(
                title = "${sku.brand} · ${sku.packQuantity} ${sku.packUnit}",
                unitLabel = "INR per exact pack · Illustrative demo series",
                points = points,
                formatter = { PaiseFinanceEngine.formatInr(it) }
            )

            LimeButton(
                text = ThulirText.pick(locale, "Calculate True Cost with Travel", "பயண செலவுடன் உண்மை செலவு கணக்கிடுக"),
                onClick = { onNavigate(ScreenIds.TRUE_COST_CALCULATOR, sku.skuId) },
                tag = "history_to_true_cost_btn"
            )
        }
    }
}

@Composable
private fun ShopDetails042(
    shopId: String,
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    val shop = state.shops.firstOrNull { it.id == shopId } ?: state.shops.first()
    val shopQuotes = state.shopPrices.filter { it.shop.id == shop.id }
    val dist = PriceRankEngine.haversineKm(state.profile.lat, state.profile.lon, shop.lat, shop.lon)

    CinematicScaffold(
        screenTag = "screen_042",
        showBack = true,
        showDemoBanner = true,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = if (shop.verified) "VERIFIED AGRI SHOP" else "UNVERIFIED DEMO SHOP",
                title = shop.name,
                subtitle = "${shop.village}, ${shop.district} · ${dist?.let { "$it km from your location" } ?: "Distance unavailable"}"
            )

            GlassFieldCard {
                Text("Shop Profile", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                Spacer(Modifier.height(6.dp))
                Text("Hours: ${shop.hours}", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkPrimary)
                Text("Categories: ${shop.categories}", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                Spacer(Modifier.height(8.dp))
                StatusPill(
                    text = if (shop.verified) "License checked (demo)" else "Self-listed · Verify locally",
                    isGold = shop.verified,
                    isWarning = !shop.verified
                )
            }

            Text(
                ThulirText.pick(locale, "Reported SKU Prices", "பதிவு செய்யப்பட்ட விலைகள்"),
                style = MaterialTheme.typography.titleMedium,
                color = ThulirColors.IvoryText
            )

            shopQuotes.forEach { quote ->
                val sku = state.skus.firstOrNull { it.skuId == quote.skuId }
                GlassFieldCard(onClick = { onNavigate(ScreenIds.TRUE_COST_CALCULATOR, quote.skuId) }) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(sku?.name ?: quote.skuId, style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                            Text(quote.updatedLabel, style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                        }
                        Text(
                            PaiseFinanceEngine.formatInr(quote.pricePaise),
                            style = MaterialTheme.typography.titleLarge,
                            color = ThulirColors.InkPrimary
                        )
                    }
                }
            }

            SecondaryForestButton(
                text = ThulirText.pick(locale, "Compare Other Shops", "பிற கடைகளுடன் ஒப்பிடு"),
                onClick = onBack,
                tag = "shop_back_compare"
            )
        }
    }
}

@Composable
private fun TrueCostCalculator043(
    argSkuId: String,
    state: ThulirAppState,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    val sku = state.skus.firstOrNull { it.skuId == argSkuId } ?: state.skus.first()
    val defaultPriceRupees = ((state.shopPrices.firstOrNull { it.skuId == sku.skuId }?.pricePaise ?: 48000L) / 100.0).toString()

    var unitPriceText by remember(argSkuId) { mutableStateOf(defaultPriceRupees) }
    var quantityText by remember { mutableStateOf("2") }
    var travelText by remember { mutableStateOf("80") }
    var otherText by remember { mutableStateOf("20") }

    val unitPrice = unitPriceText.toDoubleOrNull()
    val qty = quantityText.toDoubleOrNull()
    val travel = travelText.toDoubleOrNull() ?: 0.0
    val other = otherText.toDoubleOrNull() ?: 0.0

    val resultPaise = remember(unitPrice, qty, travel, other) {
        if (unitPrice != null && unitPrice > 0.0 && qty != null && qty > 0.0 && travel >= 0.0 && other >= 0.0) {
            PaiseFinanceEngine.calculateTrueCostPaise(
                unitPricePaise = PaiseFinanceEngine.rupeesToPaise(unitPrice),
                quantity = qty,
                travelPaise = PaiseFinanceEngine.rupeesToPaise(travel),
                otherPaise = PaiseFinanceEngine.rupeesToPaise(other)
            )
        } else null
    }

    CinematicScaffold(
        screenTag = "screen_043",
        showBack = true,
        showActions = false,
        onBack = onBack
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "TRUE LANDED COST",
                title = ThulirText.pick(locale, "True Cost Calculator", "உண்மை செலவு கணக்கீடு"),
                subtitle = "${sku.name} (${sku.packQuantity} ${sku.packUnit}) · Integer paise arithmetic"
            )

            ThulirField(
                label = ThulirText.pick(locale, "Shop price per pack (₹)", "ஒரு பேக் விலை (₹)"),
                value = unitPriceText,
                onValueChange = { unitPriceText = it },
                keyboardType = KeyboardType.Decimal,
                tag = "true_cost_unit_price"
            )
            ThulirField(
                label = ThulirText.pick(locale, "Packs needed", "தேவையான பேக்குகள்"),
                value = quantityText,
                onValueChange = { quantityText = it },
                keyboardType = KeyboardType.Decimal,
                tag = "true_cost_qty"
            )
            ThulirField(
                label = ThulirText.pick(locale, "Round-trip travel / fuel (₹)", "பயண / எரிபொருள் செலவு (₹)"),
                value = travelText,
                onValueChange = { travelText = it },
                keyboardType = KeyboardType.Decimal,
                tag = "true_cost_travel"
            )
            ThulirField(
                label = ThulirText.pick(locale, "Loading / handling (₹)", "ஏற்றுதல் / இதர செலவு (₹)"),
                value = otherText,
                onValueChange = { otherText = it },
                keyboardType = KeyboardType.Decimal,
                tag = "true_cost_other"
            )

            GlassFieldCard(selected = resultPaise != null) {
                Text(
                    ThulirText.pick(locale, "Estimated Total Landed Cost", "மதிப்பிடப்பட்ட மொத்த செலவு"),
                    style = MaterialTheme.typography.labelMedium,
                    color = ThulirColors.InkMuted
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = resultPaise?.let { PaiseFinanceEngine.formatInr(it) } ?: "Enter positive price & quantity",
                    style = MaterialTheme.typography.displayMedium,
                    color = ThulirColors.InkPrimary
                )
                if (resultPaise != null && qty != null && qty > 0.0) {
                    val effectivePerUnit = (resultPaise / qty).toLong()
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "Effective cost per pack: ${PaiseFinanceEngine.formatInr(effectivePerUnit)}",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = ThulirColors.InkPrimary
                    )
                }
            }
            Spacer(Modifier.height(20.dp))
        }
    }
}
