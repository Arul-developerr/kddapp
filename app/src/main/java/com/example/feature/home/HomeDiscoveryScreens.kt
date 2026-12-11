package com.example.feature.home

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Agriculture
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Scale
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.designsystem.CinematicScaffold
import com.example.core.designsystem.DockTab
import com.example.core.designsystem.EditorialHero
import com.example.core.designsystem.GlassFieldCard
import com.example.core.designsystem.LimeButton
import com.example.core.designsystem.SmartBanner
import com.example.core.designsystem.StatusPill
import com.example.core.designsystem.ThulirChoiceChip
import com.example.core.designsystem.ThulirColors
import com.example.core.designsystem.ThulirField
import com.example.core.designsystem.VignetteCardRow
import com.example.core.i18n.ThulirText
import com.example.domain.engine.PaiseFinanceEngine
import com.example.navigation.ScreenIds
import com.example.presentation.ThulirAppState
import com.example.presentation.ThulirViewModel

@Composable
fun HomeDiscoveryScreenHost(
    screenId: Int,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    when (screenId) {
        ScreenIds.HOME_DASHBOARD -> HomeDashboardScreen010(state, onNavigate, onSelectTab)
        ScreenIds.GLOBAL_SEARCH -> GlobalSearchScreen011(state, viewModel, onNavigate, onSelectTab, onBack)
        ScreenIds.NOTIFICATIONS -> NotificationsScreen012(state, viewModel, onNavigate, onSelectTab, onBack)
        ScreenIds.ALL_SERVICES -> AllServicesScreen013(state, onNavigate, onSelectTab, onBack)
        ScreenIds.DAILY_BRIEFING -> DailyBriefingScreen014(state, onNavigate, onSelectTab, onBack)
    }
}

@Composable
private fun HomeDashboardScreen010(
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit
) {
    val locale = state.profile.locale
    val unread = state.notifications.count { !it.read }
    val pendingTasks = state.activities.count { !it.done }

    CinematicScaffold(
        screenTag = "screen_010",
        showBack = false,
        unreadCount = unread,
        activeTab = DockTab.HOME,
        showDemoBanner = true,
        demoBannerText = ThulirText.demoDisclaimer.get(locale),
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") },
        onSelectTab = onSelectTab
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = ThulirText.pick(locale, "YOUR FARMING DAY", "உங்கள் விவசாய நாள்"),
                        style = MaterialTheme.typography.labelMedium,
                        color = ThulirColors.AccentLime
                    )
                    Text(
                        text = "${ThulirText.greetingPrefix.get(locale)}, ${state.profile.displayName}",
                        style = MaterialTheme.typography.displayMedium,
                        color = ThulirColors.IvoryText
                    )
                }
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(ThulirColors.RaisedGreenStart)
                        .clickable { onNavigate(ScreenIds.PROFILE, "") }
                        .testTag("home_profile_avatar"),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.Person, contentDescription = "Open Profile", tint = ThulirColors.LimeStart)
                }
            }

            Spacer(Modifier.height(12.dp))

            Column(
                modifier = Modifier.padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SmartBanner(
                    modifier = Modifier.testTag("home_weather_banner"),
                    onClick = { onNavigate(ScreenIds.WEATHER_DASHBOARD, "") }
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Icon(Icons.Filled.Cloud, contentDescription = null, tint = ThulirColors.LimeStart, modifier = Modifier.size(30.dp))
                            Column {
                                Text(
                                    text = "29°C · ${state.profile.village}",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = ThulirColors.IvoryText
                                )
                                Text(
                                    text = ThulirText.pick(locale, "Partly cloudy · Sample forecast", "பகுதி மேகமூட்டம் · மாதிரி வானிலை"),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = ThulirColors.SageSecondary
                                )
                            }
                        }
                        StatusPill(text = ThulirText.pick(locale, "Demo", "மாதிரி"), isGold = true)
                    }
                }

                GlassFieldCard(
                    modifier = Modifier.testTag("home_daily_brief_card"),
                    onClick = { onNavigate(ScreenIds.DAILY_BRIEFING, "") }
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(Icons.Filled.NotificationsActive, contentDescription = null, tint = ThulirColors.InkPrimary)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = ThulirText.pick(locale, "Your daily brief", "இன்றைய சுருக்கம்"),
                                style = MaterialTheme.typography.titleMedium,
                                color = ThulirColors.InkPrimary
                            )
                            Text(
                                text = ThulirText.pick(
                                    locale,
                                    "${state.savedSchemeIds.size} saved schemes · $pendingTasks farm activities open",
                                    "${state.savedSchemeIds.size} சேமித்த திட்டங்கள் · $pendingTasks பண்ணை பணிகள்"
                                ),
                                style = MaterialTheme.typography.bodyMedium,
                                color = ThulirColors.InkMuted
                            )
                        }
                    }
                }

                Text(
                    text = ThulirText.pick(locale, "What would you like to do?", "இன்று என்ன செய்ய விரும்புகிறீர்கள்?"),
                    style = MaterialTheme.typography.titleMedium,
                    color = ThulirColors.IvoryText
                )

                val tiles = listOf(
                    ServiceTileSpec(ThulirText.pick(locale, "Schemes", "திட்டங்கள்"), ThulirText.pick(locale, "Find support", "அரசு உதவி"), R.drawable.img_vignette_schemes_1797010623150, ScreenIds.SCHEME_DISCOVERY),
                    ServiceTileSpec(ThulirText.pick(locale, "Price compare", "விலை ஒப்பீடு"), ThulirText.pick(locale, "Save on inputs", "இடுபொருள் சேமிப்பு"), R.drawable.img_vignette_market_1797010622815, ScreenIds.PRICE_COMPARISON_HOME),
                    ServiceTileSpec(ThulirText.pick(locale, "Marketplace", "சந்தை"), ThulirText.pick(locale, "Buy & sell direct", "நேரடி வர்த்தகம்"), R.drawable.img_vignette_market_1797010622815, ScreenIds.MARKETPLACE_HOME),
                    ServiceTileSpec(ThulirText.pick(locale, "My Farm", "என் பண்ணை"), ThulirText.pick(locale, "Plan season", "பருவ திட்டம்"), R.drawable.img_vignette_farm_1797010623399, ScreenIds.FARM_OVERVIEW),
                    ServiceTileSpec(ThulirText.pick(locale, "Mandi prices", "மண்டி விலை"), ThulirText.pick(locale, "Compare rates", "சந்தை விலை"), R.drawable.img_vignette_schemes_1797010623150, ScreenIds.MANDI_DASHBOARD),
                    ServiceTileSpec(ThulirText.pick(locale, "Thulir AI", "துளிர் AI"), ThulirText.pick(locale, "Ask in TA / EN", "தமிழில் கேளுங்கள்"), R.drawable.img_vignette_farm_1797010623399, ScreenIds.AI_ASSISTANT)
                )

                tiles.chunked(2).forEach { pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        pair.forEach { tile ->
                            HomeServiceTile(
                                spec = tile,
                                modifier = Modifier.weight(1f),
                                onClick = { onNavigate(tile.routeId, "") }
                            )
                        }
                    }
                }

                Spacer(Modifier.height(4.dp))
                LimeButton(
                    text = ThulirText.pick(locale, "Explore all services", "அனைத்து சேவைகளையும் காண்க"),
                    onClick = { onNavigate(ScreenIds.ALL_SERVICES, "") },
                    tag = "cta_010_explore_services"
                )
            }
        }
    }
}

private data class ServiceTileSpec(
    val title: String,
    val subtitle: String,
    @DrawableRes val imageRes: Int,
    val routeId: Int
)

@Composable
private fun HomeServiceTile(
    spec: ServiceTileSpec,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(Brush.verticalGradient(listOf(ThulirColors.PaperTop, ThulirColors.PaperBottom)))
            .clickable(onClick = onClick)
            .padding(10.dp)
            .testTag("home_tile_${spec.routeId}")
    ) {
        Image(
            painter = painterResource(id = spec.imageRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(82.dp)
                .clip(RoundedCornerShape(14.dp))
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = spec.title,
            style = MaterialTheme.typography.titleMedium,
            color = ThulirColors.InkPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = spec.subtitle,
            style = MaterialTheme.typography.labelMedium,
            color = ThulirColors.InkMuted,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun GlobalSearchScreen011(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    var query by remember { mutableStateOf("") }

    val matchingSchemes = remember(query, state.schemes) {
        if (query.isBlank()) emptyList()
        else state.schemes.filter {
            it.title.en.contains(query, true) || it.title.ta.contains(query, true) || it.authority.contains(query, true)
        }
    }
    val matchingListings = remember(query, state.listings) {
        if (query.isBlank()) emptyList()
        else state.listings.filter {
            it.status == com.example.domain.model.ListingStatus.ACTIVE &&
                (it.title.contains(query, true) || it.cropOrBreed.contains(query, true) || it.district.contains(query, true))
        }
    }
    val matchingSkus = remember(query, state.skus) {
        if (query.isBlank()) emptyList()
        else state.skus.filter { it.name.contains(query, true) || it.category.contains(query, true) }
    }

    CinematicScaffold(
        screenTag = "screen_011",
        activeTab = DockTab.HOME,
        onBack = onBack,
        onSearch = {},
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") },
        onSelectTab = onSelectTab
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
        ) {
            EditorialHero(
                eyebrow = ThulirText.pick(locale, "Search", "தேடல்"),
                title = ThulirText.pick(locale, "Global search", "அனைத்திலும் தேடுங்கள்"),
                subtitle = ThulirText.pick(locale, "Find schemes, listings, input prices, or services.", "திட்டங்கள், சந்தை, விலை அல்லது சேவைகளைத் தேடவும்.")
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(modifier = Modifier.weight(1f)) {
                        ThulirField(
                            label = ThulirText.pick(locale, "Search by name or category", "பெயர் அல்லது வகையால் தேடவும்"),
                            value = query,
                            onValueChange = { query = it },
                            placeholder = "Paddy, Tomato, Neem oil, PM-KISAN...",
                            tag = "global_search_input",
                            onDone = { viewModel.addSearchHistory(query) }
                        )
                    }
                    Box(
                        modifier = Modifier
                            .padding(top = 18.dp)
                            .size(52.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(ThulirColors.LimeEnd)
                            .clickable { onNavigate(ScreenIds.VOICE_INTERACTION, "") }
                            .testTag("search_voice_btn"),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Filled.Mic, contentDescription = "Voice search", tint = ThulirColors.InkPrimary)
                    }
                }

                if (query.isBlank()) {
                    Text(ThulirText.pick(locale, "Recent & popular", "சமீபத்திய தேடல்கள்"), style = MaterialTheme.typography.titleMedium, color = ThulirColors.IvoryText)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        state.recentSearches.forEach { term ->
                            ThulirChoiceChip(label = term, selected = false, onClick = { query = term })
                        }
                    }
                    VignetteCardRow("Drip irrigation", "Government schemes", icon = Icons.Filled.AccountBalance) {
                        onNavigate(ScreenIds.SCHEME_DETAILS, "sch_micro_irrigation")
                    }
                    VignetteCardRow("Tomato price", "Mandi rates & comparison", icon = Icons.Filled.ShowChart) {
                        onNavigate(ScreenIds.MANDI_DASHBOARD, "")
                    }
                    VignetteCardRow("Tractor rental", "Farm services directory", icon = Icons.Filled.Agriculture) {
                        onNavigate(ScreenIds.EQUIPMENT_RENTAL, "")
                    }
                } else {
                    val total = matchingSchemes.size + matchingListings.size + matchingSkus.size
                    if (total == 0) {
                        GlassFieldCard {
                            Text(
                                text = ThulirText.pick(locale, "No results for \"$query\"", "\"$query\" க்கு முடிவுகள் இல்லை"),
                                style = MaterialTheme.typography.titleMedium,
                                color = ThulirColors.InkPrimary
                            )
                            Text(
                                text = ThulirText.pick(locale, "Try searching Paddy, Tomato, Neem oil, or PM-KISAN.", "நெல், தக்காளி, வேப்பெண்ணெய் அல்லது PM-KISAN என தேடவும்."),
                                style = MaterialTheme.typography.bodyMedium,
                                color = ThulirColors.InkMuted
                            )
                            Spacer(Modifier.height(8.dp))
                            LimeButton(text = "Clear search", onClick = { query = "" })
                        }
                    } else {
                        matchingSchemes.forEach { s ->
                            VignetteCardRow(
                                title = s.title.get(locale),
                                subtitle = s.authority,
                                badge = "Scheme",
                                icon = Icons.Filled.AccountBalance,
                                onClick = {
                                    viewModel.addSearchHistory(query)
                                    onNavigate(ScreenIds.SCHEME_DETAILS, s.id)
                                }
                            )
                        }
                        matchingListings.forEach { l ->
                            VignetteCardRow(
                                title = l.title,
                                subtitle = "${PaiseFinanceEngine.formatInr(l.pricePaise)} / ${l.unit} · ${l.village}",
                                badge = l.type.label(locale),
                                icon = Icons.Filled.Storefront,
                                onClick = {
                                    viewModel.addSearchHistory(query)
                                    val target = when (l.type) {
                                        com.example.domain.model.ListingType.PRODUCE -> ScreenIds.PRODUCE_DETAILS
                                        com.example.domain.model.ListingType.SEED -> ScreenIds.SEED_DETAILS
                                        com.example.domain.model.ListingType.CATTLE -> ScreenIds.CATTLE_DETAILS
                                        com.example.domain.model.ListingType.EQUIPMENT -> ScreenIds.EQUIPMENT_DETAILS
                                    }
                                    onNavigate(target, l.id)
                                }
                            )
                        }
                        matchingSkus.forEach { sku ->
                            VignetteCardRow(
                                title = "${sku.name} (${sku.packUnit})",
                                subtitle = "Compare nearby shop prices",
                                badge = "Price Compare",
                                icon = Icons.Filled.Scale,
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
    }
}

@Composable
private fun NotificationsScreen012(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    CinematicScaffold(
        screenTag = "screen_012",
        activeTab = DockTab.HOME,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = {},
        onSelectTab = onSelectTab,
        bottomCta = {
            LimeButton(
                text = ThulirText.pick(locale, "Mark all as read", "அனைத்தையும் படித்ததாகக் குறி"),
                onClick = { viewModel.markAllNotificationsRead() },
                tag = "cta_012_mark_read"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
        ) {
            EditorialHero(
                eyebrow = ThulirText.pick(locale, "Updates", "அறிவிப்புகள்"),
                title = ThulirText.pick(locale, "Notifications", "அறிவிப்புகள்"),
                subtitle = ThulirText.pick(locale, "Updates that matter to your farm.", "உங்கள் பண்ணைக்கு முக்கியமான புதுப்பிப்புகள்.")
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                state.notifications.forEach { item ->
                    VignetteCardRow(
                        title = item.title.get(locale),
                        subtitle = "${item.body.get(locale)} · ${item.timeAgo}",
                        badge = if (item.read) "Read" else "New",
                        imageRes = R.drawable.img_vignette_schemes_1797010623150,
                        selected = !item.read,
                        onClick = {
                            viewModel.markNotificationRead(item.id)
                            onNavigate(item.targetRoute, "")
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun AllServicesScreen013(
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    val items = listOf(
        Triple(ThulirText.pick(locale, "Government schemes", "அரசுத் திட்டங்கள்"), Icons.Filled.AccountBalance, ScreenIds.SCHEME_DISCOVERY),
        Triple(ThulirText.pick(locale, "Price comparison", "விலை ஒப்பீடு"), Icons.Filled.Scale, ScreenIds.PRICE_COMPARISON_HOME),
        Triple(ThulirText.pick(locale, "Marketplace", "சந்தை"), Icons.Filled.Storefront, ScreenIds.MARKETPLACE_HOME),
        Triple(ThulirText.pick(locale, "My Farm", "என் பண்ணை"), Icons.Filled.Eco, ScreenIds.FARM_OVERVIEW),
        Triple(ThulirText.pick(locale, "Weather", "வானிலை"), Icons.Filled.Cloud, ScreenIds.WEATHER_DASHBOARD),
        Triple(ThulirText.pick(locale, "Mandi", "மண்டி"), Icons.Filled.ShowChart, ScreenIds.MANDI_DASHBOARD),
        Triple(ThulirText.pick(locale, "Finance", "நிதி"), Icons.Filled.AccountBalanceWallet, ScreenIds.FINANCE_DASHBOARD),
        Triple(ThulirText.pick(locale, "Community", "சமூகம்"), Icons.Filled.Groups, ScreenIds.COMMUNITY_FEED),
        Triple(ThulirText.pick(locale, "Farm services", "பண்ணை சேவைகள்"), Icons.Filled.Agriculture, ScreenIds.SERVICES_DIRECTORY),
        Triple(ThulirText.pick(locale, "Thulir AI", "துளிர் AI"), Icons.Filled.AutoAwesome, ScreenIds.AI_ASSISTANT),
        Triple(ThulirText.pick(locale, "Profile & settings", "சுயவிவரம்"), Icons.Filled.Person, ScreenIds.PROFILE),
        Triple(ThulirText.pick(locale, "Business workspace", "வணிகப் பலகம்"), Icons.Filled.BusinessCenter, ScreenIds.ROLE_DASHBOARD)
    )

    CinematicScaffold(
        screenTag = "screen_013",
        activeTab = DockTab.HOME,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") },
        onSelectTab = onSelectTab,
        bottomCta = {
            LimeButton(
                text = ThulirText.pick(locale, "Back to home", "முகப்புக்குத் திரும்பு"),
                onClick = { onNavigate(ScreenIds.HOME_DASHBOARD, "") },
                tag = "cta_013_home"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
        ) {
            EditorialHero(
                eyebrow = ThulirText.pick(locale, "Module directory", "சேவைப் பட்டியல்"),
                title = ThulirText.pick(locale, "All services", "அனைத்து சேவைகளும்"),
                subtitle = ThulirText.pick(locale, "Everything you need, in one place.", "உங்களுக்குத் தேவையான அனைத்தும் ஒரே இடத்தில்.")
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items.chunked(2).forEach { pair ->
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        pair.forEach { (label, icon, route) ->
                            GlassFieldCard(
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("service_tile_$route"),
                                onClick = { onNavigate(route, "") }
                            ) {
                                Icon(icon, contentDescription = null, tint = ThulirColors.InkPrimary)
                                Spacer(Modifier.height(8.dp))
                                Text(label, style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                                Text(ThulirText.pick(locale, "Explore", "திறக்க"), style = MaterialTheme.typography.labelMedium, color = ThulirColors.InkMuted)
                            }
                        }
                    }
                }
                if (state.profile.isAdminClaim) {
                    VignetteCardRow(
                        title = "Admin workspace (Verified claim)",
                        subtitle = "Moderation, scheme publishing & audit trail",
                        badge = "Restricted",
                        icon = Icons.Filled.AdminPanelSettings,
                        onClick = { onNavigate(ScreenIds.ADMIN_DASHBOARD, "") }
                    )
                }
            }
        }
    }
}

@Composable
private fun DailyBriefingScreen014(
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    val nextAct = state.activities.firstOrNull { !it.done }
    CinematicScaffold(
        screenTag = "screen_014",
        activeTab = DockTab.HOME,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") },
        onSelectTab = onSelectTab,
        bottomCta = {
            LimeButton(
                text = ThulirText.pick(locale, "Open my farm", "என் பண்ணையைத் திற"),
                onClick = { onNavigate(ScreenIds.FARM_OVERVIEW, "") },
                tag = "cta_014_open_farm"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
        ) {
            EditorialHero(
                eyebrow = ThulirText.pick(locale, "Daily planning", "தினசரி திட்டம்"),
                title = ThulirText.pick(locale, "Daily briefing", "தினசரி சுருக்கம்"),
                subtitle = ThulirText.pick(locale, "A little planning goes a long way.", "சிறிய திட்டமிடல் பெரிய பலன் தரும்.")
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                VignetteCardRow(
                    title = ThulirText.pick(locale, "Weather outlook", "வானிலை முன்னறிவிப்பு"),
                    subtitle = "29°C · Sample forecast indicates light showers tomorrow. Confirm live local conditions before spraying.",
                    badge = "Sample",
                    imageRes = R.drawable.img_vignette_farm_1797010623399,
                    onClick = { onNavigate(ScreenIds.WEATHER_DASHBOARD, "") }
                )
                VignetteCardRow(
                    title = ThulirText.pick(locale, "My Farm", "என் பண்ணை"),
                    subtitle = nextAct?.let { "${it.title} · ${it.dateLocal}" } ?: "No pending tasks today",
                    imageRes = R.drawable.img_vignette_farm_1797010623399,
                    onClick = { onNavigate(ScreenIds.ACTIVITY_PLANNER, "") }
                )
                VignetteCardRow(
                    title = ThulirText.pick(locale, "Government schemes", "அரசுத் திட்டங்கள்"),
                    subtitle = "${state.savedSchemeIds.size} saved schemes to review checklists",
                    imageRes = R.drawable.img_vignette_schemes_1797010623150,
                    onClick = { onNavigate(ScreenIds.SAVED_SCHEMES, "") }
                )
                VignetteCardRow(
                    title = ThulirText.pick(locale, "Market watch", "சந்தை நிலவரம்"),
                    subtitle = "${state.offers.count { it.status == com.example.domain.model.OfferStatus.PENDING }} pending buyer offers to compare",
                    imageRes = R.drawable.img_vignette_market_1797010622815,
                    onClick = { onNavigate(ScreenIds.BUYER_OFFERS, "") }
                )
            }
        }
    }
}
