package com.example.feature.marketplace

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material.icons.filled.Agriculture
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.designsystem.CinematicScaffold
import com.example.core.designsystem.DockTab
import com.example.core.designsystem.EditorialHero
import com.example.core.designsystem.GlassFieldCard
import com.example.core.designsystem.LimeButton
import com.example.core.designsystem.SecondaryForestButton
import com.example.core.designsystem.StatusPill
import com.example.core.designsystem.ThulirChoiceChip
import com.example.core.designsystem.ThulirColors
import com.example.core.designsystem.ThulirField
import com.example.core.designsystem.VignetteCardRow
import com.example.core.i18n.ThulirText
import com.example.domain.engine.PaiseFinanceEngine
import com.example.domain.model.ListingStatus
import com.example.domain.model.ListingType
import com.example.domain.model.OfferStatus
import com.example.navigation.ScreenIds
import com.example.presentation.ThulirAppState
import com.example.presentation.ThulirViewModel

@Composable
fun MarketplaceScreenHost(
    screenId: Int,
    argId: String,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    when (screenId) {
        ScreenIds.MARKETPLACE_HOME -> MarketplaceHomeScreen023(state, onNavigate, onSelectTab, onBack)
        ScreenIds.PRODUCE_LISTINGS -> CategoryCatalogScreen(24, ListingType.PRODUCE, state, onNavigate, onSelectTab, onBack)
        ScreenIds.SEED_LISTINGS -> CategoryCatalogScreen(25, ListingType.SEED, state, onNavigate, onSelectTab, onBack)
        ScreenIds.CATTLE_LISTINGS -> CategoryCatalogScreen(26, ListingType.CATTLE, state, onNavigate, onSelectTab, onBack)
        ScreenIds.EQUIPMENT_LISTINGS -> CategoryCatalogScreen(27, ListingType.EQUIPMENT, state, onNavigate, onSelectTab, onBack)
        ScreenIds.PRODUCE_DETAILS -> ListingDetailScreen(28, argId, ListingType.PRODUCE, state, viewModel, onNavigate, onBack)
        ScreenIds.SEED_DETAILS -> ListingDetailScreen(29, argId, ListingType.SEED, state, viewModel, onNavigate, onBack)
        ScreenIds.CATTLE_DETAILS -> ListingDetailScreen(30, argId, ListingType.CATTLE, state, viewModel, onNavigate, onBack)
        ScreenIds.EQUIPMENT_DETAILS -> ListingDetailScreen(31, argId, ListingType.EQUIPMENT, state, viewModel, onNavigate, onBack)
        ScreenIds.CREATE_LISTING -> CreateListingScreen032(state, viewModel, onNavigate, onBack)
        ScreenIds.LISTING_PREVIEW -> ListingPreviewScreen033(state, viewModel, onNavigate, onBack)
        ScreenIds.MY_LISTINGS -> MyListingsScreen034(state, viewModel, onNavigate, onSelectTab, onBack)
        ScreenIds.BUYER_OFFERS -> BuyerOffersScreen035(state, viewModel, onNavigate, onBack)
        ScreenIds.SAVED_LISTINGS -> SavedListingsScreen036(state, viewModel, onNavigate, onSelectTab, onBack)
        ScreenIds.SELLER_PROFILE -> SellerProfileScreen037(argId, state, viewModel, onNavigate, onBack)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MarketplaceHomeScreen023(
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    CinematicScaffold(
        screenTag = "screen_023",
        activeTab = DockTab.MARKET,
        showDemoBanner = true,
        demoBannerText = ThulirText.noPaymentDisclaimer.get(locale),
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") },
        onSelectTab = onSelectTab,
        bottomCta = {
            LimeButton(
                text = ThulirText.pick(locale, "Create a listing", "விளம்பரம் பதிவிடு"),
                onClick = { onNavigate(ScreenIds.CREATE_LISTING, "") },
                tag = "cta_023_create"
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
                eyebrow = ThulirText.pick(locale, "Direct marketplace", "நேரடி சந்தை"),
                title = ThulirText.pick(locale, "From your field to a fair deal.", "வயலிலிருந்து நியாயமான விலை."),
                subtitle = ThulirText.pick(locale, "Direct trade with local farmers and buyers. No in-app payments.", "இடைத்தரகர் இன்றி நேரடி வர்த்தகம்.")
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    ThulirChoiceChip("My listings", false, { onNavigate(ScreenIds.MY_LISTINGS, "") })
                    ThulirChoiceChip("Offers (${state.offers.size})", false, { onNavigate(ScreenIds.BUYER_OFFERS, "") })
                    ThulirChoiceChip("Saved (${state.savedListingIds.size})", false, { onNavigate(ScreenIds.SAVED_LISTINGS, "") })
                }

                VignetteCardRow("Produce", "Fresh local harvest", icon = Icons.Filled.Storefront, imageRes = R.drawable.img_vignette_market_1797010622815) {
                    onNavigate(ScreenIds.PRODUCE_LISTINGS, "")
                }
                VignetteCardRow("Seeds", "Quality varieties · seller reported", icon = Icons.Filled.Eco, imageRes = R.drawable.img_vignette_farm_1797010623399) {
                    onNavigate(ScreenIds.SEED_LISTINGS, "")
                }
                VignetteCardRow("Cattle", "Livestock from local sellers", icon = Icons.Filled.Pets) {
                    onNavigate(ScreenIds.CATTLE_LISTINGS, "")
                }
                VignetteCardRow("Equipment", "Rent or buy machinery", icon = Icons.Filled.Agriculture) {
                    onNavigate(ScreenIds.EQUIPMENT_LISTINGS, "")
                }

                Text("Featured nearby", style = MaterialTheme.typography.titleMedium, color = ThulirColors.IvoryText)
                state.listings.filter { it.status == ListingStatus.ACTIVE }.take(3).forEach { l ->
                    VignetteCardRow(
                        title = l.title,
                        subtitle = "${PaiseFinanceEngine.formatInr(l.pricePaise)} / ${l.unit} · ${l.village}",
                        badge = l.type.label(locale),
                        onClick = { onNavigate(detailScreenFor(l.type), l.id) }
                    )
                }
            }
        }
    }
}

private fun detailScreenFor(type: ListingType): Int = when (type) {
    ListingType.PRODUCE -> ScreenIds.PRODUCE_DETAILS
    ListingType.SEED -> ScreenIds.SEED_DETAILS
    ListingType.CATTLE -> ScreenIds.CATTLE_DETAILS
    ListingType.EQUIPMENT -> ScreenIds.EQUIPMENT_DETAILS
}

@Composable
private fun CategoryCatalogScreen(
    screenId: Int,
    type: ListingType,
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    var filterText by remember { mutableStateOf("") }
    val items = remember(state.listings, filterText, type) {
        state.listings.filter {
            it.type == type && it.status == ListingStatus.ACTIVE &&
                (filterText.isBlank() || it.title.contains(filterText, true) || it.village.contains(filterText, true))
        }
    }
    CinematicScaffold(
        screenTag = "screen_${screenId.toString().padStart(3, '0')}",
        activeTab = DockTab.MARKET,
        onBack = onBack,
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
            EditorialHero(
                eyebrow = "Marketplace",
                title = "${type.label(locale)} listings",
                subtitle = "Seller-reported availability · Inspect before paying."
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                ThulirField(
                    label = "Filter by crop, breed, or village",
                    value = filterText,
                    onValueChange = { filterText = it },
                    placeholder = "Search..."
                )
                if (items.isEmpty()) {
                    GlassFieldCard {
                        Text("No active ${type.label(locale).lowercase()} listings matched.", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                    }
                } else {
                    items.forEach { l ->
                        VignetteCardRow(
                            title = l.title,
                            subtitle = "${PaiseFinanceEngine.formatInr(l.pricePaise)} / ${l.unit} · ${l.quantity} ${l.unit} · ${l.village}",
                            badge = if (l.isDemo) "Sample · Seller reported" else "Seller reported",
                            imageRes = if (type == ListingType.PRODUCE) R.drawable.img_vignette_market_1797010622815 else null,
                            onClick = { onNavigate(detailScreenFor(type), l.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ListingDetailScreen(
    screenId: Int,
    listingId: String,
    fallbackType: ListingType,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val listing = state.listings.firstOrNull { it.id == listingId }
        ?: state.listings.firstOrNull { it.type == fallbackType }
        ?: state.listings.first()
    val saved = state.savedListingIds.contains(listing.id)
    var showOfferDialog by remember { mutableStateOf(false) }
    var offerQty by remember { mutableStateOf(listing.quantity.toString()) }
    var offerPrice by remember { mutableStateOf((listing.pricePaise / 100.0).toString()) }

    CinematicScaffold(
        screenTag = "screen_${screenId.toString().padStart(3, '0')}",
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") },
        bottomCta = {
            LimeButton(
                text = if (listing.status == ListingStatus.ACTIVE) "Chat with seller" else "Listing unavailable",
                enabled = listing.status == ListingStatus.ACTIVE,
                onClick = {
                    val chatId = viewModel.openOrCreateChat(listing.sellerUid, listing.sellerName, "Seller")
                    onNavigate(ScreenIds.PRIVATE_CHAT, chatId)
                },
                tag = "cta_listing_chat"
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
                eyebrow = listing.type.labelEn,
                title = listing.title,
                subtitle = "${PaiseFinanceEngine.formatInr(listing.pricePaise)} / ${listing.unit} · ${listing.village}, ${listing.district}"
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                GlassFieldCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        StatusPill(text = listing.status.name, isWarning = listing.status != ListingStatus.ACTIVE)
                        IconButton(onClick = { viewModel.toggleSaveListing(listing.id) }) {
                            Icon(if (saved) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder, contentDescription = "Save listing", tint = ThulirColors.InkPrimary)
                        }
                    }
                    Text("Quantity: ${listing.quantity} ${listing.unit}", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                    Text(listing.detailPrimary, style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                    Text(listing.detailSecondary, style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                }

                GlassFieldCard {
                    StatusPill(text = "Safety reminder", isWarning = true)
                    Spacer(Modifier.height(6.dp))
                    Text(listing.safetyNote, style = MaterialTheme.typography.bodyMedium, color = ThulirColors.WarningOnIvory)
                }

                VignetteCardRow(
                    title = "Seller · ${listing.sellerName}",
                    subtitle = if (listing.sellerVerified) "Verified seller · Tap for profile" else "Verification pending · Contact consent required",
                    onClick = { onNavigate(ScreenIds.SELLER_PROFILE, listing.sellerUid) }
                )

                if (listing.status == ListingStatus.ACTIVE && listing.sellerUid != state.profile.uid) {
                    SecondaryForestButton(
                        text = "Make an offer",
                        onClick = { showOfferDialog = true },
                        tag = "btn_make_offer"
                    )
                }
            }
        }
    }

    if (showOfferDialog) {
        AlertDialog(
            onDismissRequest = { showOfferDialog = false },
            title = { Text("Make an offer (No in-app payment)") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    ThulirField("Quantity (${listing.unit})", offerQty, { offerQty = it }, keyboardType = KeyboardType.Decimal)
                    ThulirField("Offer price (₹ / ${listing.unit})", offerPrice, { offerPrice = it }, keyboardType = KeyboardType.Decimal)
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val q = offerQty.toDoubleOrNull() ?: 0.0
                    val p = offerPrice.toDoubleOrNull() ?: 0.0
                    viewModel.createBuyerOffer(listing, q, p, pickup = true)
                    showOfferDialog = false
                    onNavigate(ScreenIds.BUYER_OFFERS, "")
                }) { Text("Submit offer") }
            },
            dismissButton = {
                TextButton(onClick = { showOfferDialog = false }) { Text("Cancel") }
            }
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CreateListingScreen032(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val d = state.listingDraft
    val photoPicker = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        if (uri != null) {
            viewModel.updateListingDraft(d.copy(photoUri = uri.toString()))
        }
    }

    CinematicScaffold(
        screenTag = "screen_032",
        onBack = onBack,
        showActions = false,
        bottomCta = {
            LimeButton(
                text = "Preview listing",
                onClick = { onNavigate(ScreenIds.LISTING_PREVIEW, "") },
                tag = "cta_032_preview"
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
                eyebrow = "Offline draft auto-saved",
                title = "Create listing",
                subtitle = "Tell buyers what you are offering. Draft survives app restart."
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    ListingType.entries.forEach { t ->
                        ThulirChoiceChip(t.labelEn, d.type == t, { viewModel.updateListingDraft(d.copy(type = t)) })
                    }
                }
                ThulirField("Listing title", d.title, { viewModel.updateListingDraft(d.copy(title = it)) }, tag = "input_listing_title")
                ThulirField("Crop / Variety / Breed", d.cropOrBreed, { viewModel.updateListingDraft(d.copy(cropOrBreed = it)) })
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Column(modifier = Modifier.weight(1f)) {
                        ThulirField("Quantity", d.quantityText, { viewModel.updateListingDraft(d.copy(quantityText = it)) }, keyboardType = KeyboardType.Decimal)
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        ThulirField("Unit (kg/quintal/hour)", d.unit, { viewModel.updateListingDraft(d.copy(unit = it)) })
                    }
                }
                ThulirField("Price (₹ per unit)", d.priceRupeesText, { viewModel.updateListingDraft(d.copy(priceRupeesText = it)) }, keyboardType = KeyboardType.Decimal)
                ThulirField("Pickup village", d.village, { viewModel.updateListingDraft(d.copy(village = it)) })
                GlassFieldCard(onClick = {
                    photoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                }) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(Icons.Filled.Image, contentDescription = null, tint = ThulirColors.InkPrimary)
                        Column {
                            Text("Attach photo (Android Photo Picker)", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                            Text(if (d.photoUri != null) "1 photo attached" else "Tap to choose photo · Zero storage permissions required", style = MaterialTheme.typography.labelMedium, color = ThulirColors.InkMuted)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ListingPreviewScreen033(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val d = state.listingDraft
    CinematicScaffold(
        screenTag = "screen_033",
        onBack = onBack,
        showActions = false,
        bottomCta = {
            LimeButton(
                text = "Publish listing",
                onClick = {
                    if (viewModel.publishListingDraft()) {
                        onNavigate(ScreenIds.MY_LISTINGS, "")
                    }
                },
                tag = "cta_033_publish"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
        ) {
            EditorialHero(eyebrow = "Review", title = "Check before you publish.", subtitle = "Idempotent publish prevents duplicate listings.")
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                GlassFieldCard {
                    StatusPill(text = d.type.labelEn)
                    Spacer(Modifier.height(6.dp))
                    Text(d.title, style = MaterialTheme.typography.titleLarge, color = ThulirColors.InkPrimary)
                    Text("₹${d.priceRupeesText} / ${d.unit} · ${d.quantityText} ${d.unit}", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                    Text("Pickup: ${d.village}, ${d.district}", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                    Text("Contact preference: In-app chat only", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                }
                SecondaryForestButton("Edit details", onClick = onBack)
            }
        }
    }
}

@Composable
private fun MyListingsScreen034(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    val mine = state.listings.filter { it.sellerUid == state.profile.uid || it.sellerUid == "demo_farmer_1" }
    var confirmDeleteId by remember { mutableStateOf<String?>(null) }

    CinematicScaffold(
        screenTag = "screen_034",
        activeTab = DockTab.MARKET,
        onBack = onBack,
        onSelectTab = onSelectTab,
        bottomCta = {
            LimeButton("Create another listing", onClick = { onNavigate(ScreenIds.CREATE_LISTING, "") }, tag = "cta_034_create")
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
        ) {
            EditorialHero(eyebrow = "Seller workspace", title = "My listings", subtitle = "Manage status, pause, mark sold, or view buyer offers.")
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                mine.forEach { l ->
                    GlassFieldCard {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            StatusPill(text = l.status.name, isWarning = l.status != ListingStatus.ACTIVE)
                            Text("${l.quantity} ${l.unit}", style = MaterialTheme.typography.labelMedium, color = ThulirColors.InkMuted)
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(l.title, style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                        Text("${PaiseFinanceEngine.formatInr(l.pricePaise)} / ${l.unit}", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            TextButton(onClick = { viewModel.updateListingStatus(l.id, ListingStatus.PAUSED) }) { Text("Pause") }
                            TextButton(onClick = { viewModel.updateListingStatus(l.id, ListingStatus.SOLD) }) { Text("Mark Sold") }
                            TextButton(onClick = { onNavigate(ScreenIds.BUYER_OFFERS, l.id) }) { Text("Offers") }
                            TextButton(onClick = { confirmDeleteId = l.id }) { Text("Delete") }
                        }
                    }
                }
            }
        }
    }

    if (confirmDeleteId != null) {
        AlertDialog(
            onDismissRequest = { confirmDeleteId = null },
            title = { Text("Delete listing?") },
            text = { Text("This removes your listing from the marketplace.") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.deleteOwnListing(confirmDeleteId!!)
                    confirmDeleteId = null
                }) { Text("Delete") }
            },
            dismissButton = { TextButton(onClick = { confirmDeleteId = null }) { Text("Cancel") } }
        )
    }
}

@Composable
private fun BuyerOffersScreen035(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    CinematicScaffold(
        screenTag = "screen_035",
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = "Compare net revenue",
                onClick = { onNavigate(ScreenIds.SMART_SELLING_CALCULATOR, "") },
                tag = "cta_035_compare_net"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
        ) {
            EditorialHero(eyebrow = "Trade negotiations", title = "Buyer offers", subtitle = "Atomic stock checks prevent double acceptance. Payments stay outside app.")
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                state.offers.forEach { offer ->
                    GlassFieldCard {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            StatusPill(
                                text = offer.status.name,
                                isWarning = offer.status == OfferStatus.COUNTERED,
                                isError = offer.status == OfferStatus.REJECTED
                            )
                            Text(if (offer.pickupIncluded) "Pickup offered" else "Delivery needed", style = MaterialTheme.typography.labelMedium, color = ThulirColors.InkMuted)
                        }
                        Spacer(Modifier.height(6.dp))
                        Text("${offer.buyerName} · ${offer.listingTitle}", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                        Text("${PaiseFinanceEngine.formatInr(offer.pricePaise)} / ${offer.unit} × ${offer.quantity} ${offer.unit}", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                        if (offer.status == OfferStatus.PENDING || offer.status == OfferStatus.COUNTERED) {
                            Spacer(Modifier.height(6.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                TextButton(onClick = { viewModel.acceptOffer(offer.id) }) { Text("Accept") }
                                TextButton(onClick = { viewModel.counterOffer(offer.id, (offer.pricePaise / 100.0) + 2.0) }) { Text("Counter +₹2") }
                                TextButton(onClick = { viewModel.rejectOffer(offer.id) }) { Text("Reject") }
                            }
                        }
                    }
                }
                if (state.agreedTrades.isNotEmpty()) {
                    Text("Agreed trade records (not payment receipts)", style = MaterialTheme.typography.titleMedium, color = ThulirColors.IvoryText)
                    state.agreedTrades.forEach { t ->
                        GlassFieldCard {
                            Text("${t.listingTitle} · ${t.quantity} ${t.unit}", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                            Text("Agreed total: ${PaiseFinanceEngine.formatInr(t.agreedTotalPaise)} · ${t.agreedAt}", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SavedListingsScreen036(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    val saved = state.listings.filter { state.savedListingIds.contains(it.id) }
    CinematicScaffold(
        screenTag = "screen_036",
        activeTab = DockTab.MARKET,
        onBack = onBack,
        onSelectTab = onSelectTab,
        bottomCta = { LimeButton("Browse marketplace", onClick = { onNavigate(ScreenIds.MARKETPLACE_HOME, "") }) }
    ) {
        Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(bottom = 16.dp)) {
            EditorialHero(eyebrow = "Shortlist", title = "Saved listings", subtitle = "Your shortlist for later.")
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                saved.forEach { l ->
                    VignetteCardRow(
                        title = l.title,
                        subtitle = "${PaiseFinanceEngine.formatInr(l.pricePaise)} / ${l.unit} · ${l.status.name}",
                        badge = l.type.labelEn,
                        onClick = { onNavigate(detailScreenFor(l.type), l.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun SellerProfileScreen037(
    sellerUid: String,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val listing = state.listings.firstOrNull { it.sellerUid == sellerUid } ?: state.listings.first()
    CinematicScaffold(
        screenTag = "screen_037",
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = "Message seller",
                onClick = {
                    val chatId = viewModel.openOrCreateChat(listing.sellerUid, listing.sellerName, "Seller")
                    onNavigate(ScreenIds.PRIVATE_CHAT, chatId)
                }
            )
        }
    ) {
        Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(bottom = 16.dp)) {
            EditorialHero(eyebrow = "Public profile", title = "${listing.sellerName} · ${listing.village}", subtitle = "Private contact fields remain hidden until explicit consent.")
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                GlassFieldCard {
                    StatusPill(text = if (listing.sellerVerified) "Verified" else "Verification pending", isWarning = !listing.sellerVerified)
                    Spacer(Modifier.height(6.dp))
                    Text("District: ${listing.district}", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                    Text("Contact sharing: In-app chat first (consent required)", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    SecondaryForestButton(
                        text = "Report profile",
                        onClick = { viewModel.submitModerationReport("SellerProfile", listing.sellerUid, "Reported from profile") },
                        modifier = Modifier.weight(1f)
                    )
                    SecondaryForestButton(
                        text = "Block user",
                        onClick = { viewModel.blockUser(listing.sellerUid, listing.sellerName) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}
