package com.example.presentation

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.core.i18n.AppLocale
import com.example.core.i18n.BiText
import com.example.data.fixtures.ThulirSeedData
import com.example.data.local.ListingDraftEntity
import com.example.data.local.LocalProfileEntity
import com.example.data.local.LocalTransactionEntity
import com.example.data.local.OfflineDownloadEntity
import com.example.data.local.SchemeChecklistEntity
import com.example.data.local.ThulirDao
import com.example.data.local.ThulirRoomDatabase
import com.example.data.remote.FirestoreCloudSync
import com.example.data.remote.ThulirAiService
import com.example.domain.engine.EligibilityEngine
import com.example.domain.engine.OfferStateMachine
import com.example.domain.engine.PaiseFinanceEngine
import com.example.domain.model.AgreedTradeRecord
import com.example.domain.model.AgriOfficer
import com.example.domain.model.AgriShop
import com.example.domain.model.AiChatMessage
import com.example.domain.model.AppNotification
import com.example.domain.model.BenefitType
import com.example.domain.model.BuyerOffer
import com.example.domain.model.ChatMessage
import com.example.domain.model.ChatThread
import com.example.domain.model.CommunityPost
import com.example.domain.model.CropGroup
import com.example.domain.model.EligibilityInput
import com.example.domain.model.EligibilityResult
import com.example.domain.model.FarmActivityItem
import com.example.domain.model.FarmServiceRequest
import com.example.domain.model.FarmWorkspace
import com.example.domain.model.FinanceTransactionItem
import com.example.domain.model.ListingStatus
import com.example.domain.model.ListingType
import com.example.domain.model.MandiRate
import com.example.domain.model.MarketplaceListing
import com.example.domain.model.MentorProfile
import com.example.domain.model.ModerationReportItem
import com.example.domain.model.PersonalApplication
import com.example.domain.model.PestObservation
import com.example.domain.model.PostAnswer
import com.example.domain.model.ProductSku
import com.example.domain.model.SavedAiAnswer
import com.example.domain.model.SchemeItem
import com.example.domain.model.SchemeLevel
import com.example.domain.model.ServiceRequestType
import com.example.domain.model.ShopPriceEntry
import com.example.domain.model.SoilTestRecord
import com.example.domain.model.TransactionKind
import com.example.domain.model.UserProfile
import com.example.domain.model.UserRole
import com.example.domain.model.VerificationTicket
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SchemeFilterState(
    val level: SchemeLevel? = null,
    val benefitType: BenefitType? = null,
    val cropQuery: String = "",
    val smallFarmerOnly: Boolean = false
)

data class ListingDraftState(
    val draftId: String = "draft_active",
    val type: ListingType = ListingType.PRODUCE,
    val title: String = "Fresh Farm Tomatoes",
    val cropOrBreed: String = "Tomato",
    val quantityText: String = "80",
    val unit: String = "kg",
    val priceRupeesText: String = "32",
    val district: String = "Krishnagiri",
    val village: String = "Bargur",
    val photoUri: String? = null,
    val contactInAppOnly: Boolean = true
)

sealed interface AiUiState {
    data object Idle : AiUiState
    data object Loading : AiUiState
    data class Streaming(val partial: String) : AiUiState
    data class Error(val message: String) : AiUiState
}

data class ThulirAppState(
    val initialized: Boolean = false,
    val profile: UserProfile = UserProfile(),
    val pendingPhoneNumber: String = "+91 98765 43210",
    val recentSearches: List<String> = listOf("Paddy seed", "Crop insurance", "Drip irrigation", "Tomato price", "Tractor rental"),
    val notifications: List<AppNotification> = ThulirSeedData.notifications,
    val notificationPrefs: Map<String, Boolean> = mapOf(
        "Scheme deadlines" to true,
        "Weather alerts" to true,
        "Market price updates" to false,
        "Community messages" to true,
        "Farm reminders" to true
    ),
    val schemes: List<SchemeItem> = EligibilityEngine.sortSchemesByDeadline(ThulirSeedData.schemes),
    val schemeFilter: SchemeFilterState = SchemeFilterState(),
    val savedSchemeIds: Set<String> = setOf("sch_micro_irrigation", "sch_pmfby"),
    val checklists: Map<String, Set<Int>> = mapOf("sch_micro_irrigation" to setOf(0, 1)),
    val eligibilityInput: EligibilityInput = EligibilityInput("Tamil Nadu", "Krishnagiri", 2.5, "Owned", "Paddy"),
    val eligibilityResults: List<EligibilityResult> = emptyList(),
    val applications: List<PersonalApplication> = ThulirSeedData.initialApplications,
    val listings: List<MarketplaceListing> = ThulirSeedData.listings,
    val savedListingIds: Set<String> = setOf("lst_seed_co51", "lst_equip_tractor", "lst_cattle_jersey"),
    val listingDraft: ListingDraftState = ListingDraftState(),
    val offers: List<BuyerOffer> = ThulirSeedData.initialOffers,
    val agreedTrades: List<AgreedTradeRecord> = emptyList(),
    val skus: List<ProductSku> = ThulirSeedData.productSkus,
    val shops: List<AgriShop> = ThulirSeedData.shops,
    val shopPrices: List<ShopPriceEntry> = ThulirSeedData.shopPrices,
    val selectedSkuId: String = "sku_neem_1l",
    val groups: List<CropGroup> = ThulirSeedData.cropGroups,
    val posts: List<CommunityPost> = ThulirSeedData.communityPosts,
    val mentors: List<MentorProfile> = ThulirSeedData.mentors,
    val chatThreads: List<ChatThread> = ThulirSeedData.chatThreads,
    val blockedUserUids: Set<String> = emptySet(),
    val farms: List<FarmWorkspace> = ThulirSeedData.farms,
    val activities: List<FarmActivityItem> = ThulirSeedData.farmActivities,
    val soilRecords: List<SoilTestRecord> = ThulirSeedData.soilRecords,
    val pestObservations: List<PestObservation> = ThulirSeedData.pestObservations,
    val mandiRates: List<MandiRate> = ThulirSeedData.mandiRates,
    val transactions: List<FinanceTransactionItem> = ThulirSeedData.financeTransactions,
    val serviceRequests: List<FarmServiceRequest> = ThulirSeedData.serviceRequests,
    val officers: List<AgriOfficer> = ThulirSeedData.agriOfficers,
    val aiMessages: List<AiChatMessage> = ThulirSeedData.initialAiMessages,
    val savedAiAnswers: List<SavedAiAnswer> = ThulirSeedData.savedAiAnswers,
    val aiUiState: AiUiState = AiUiState.Idle,
    val voiceTranscript: String = "",
    val offlineDownloads: List<OfflineDownloadEntity> = emptyList(),
    val verificationTickets: List<VerificationTicket> = ThulirSeedData.verificationTickets,
    val reports: List<ModerationReportItem> = ThulirSeedData.moderationReports,
    val auditLogs: List<String> = listOf("10:42 · System initialized deterministic audit trail"),
    val statusMessage: String? = null
)

class ThulirViewModel(
    private val dao: ThulirDao,
    private val cloudSync: FirestoreCloudSync,
    private val aiService: ThulirAiService
) : ViewModel() {

    private val _state = MutableStateFlow(ThulirAppState())
    val state: StateFlow<ThulirAppState> = _state.asStateFlow()

    init {
        hydrateFromLocalAndAuth()
    }

    private fun hydrateFromLocalAndAuth() {
        viewModelScope.launch {
            val savedProfile = dao.observeProfile().first()
            val savedChecklists = dao.observeChecklists().first()
            val savedDrafts = dao.observeDrafts().first()
            val savedDownloads = dao.observeOfflineDownloads().first()
            val savedTx = dao.observeTransactions().first()

            val firebaseUser = Firebase.auth.currentUser
            val isGoogle = firebaseUser != null
            val isAdmin = firebaseUser?.email.equals("akashparamesh21@gmail.com", ignoreCase = true) &&
                firebaseUser?.isEmailVerified == true

            val hydratedProfile = if (savedProfile != null) {
                UserProfile(
                    uid = firebaseUser?.uid ?: savedProfile.uid,
                    displayName = firebaseUser?.displayName?.takeIf { it.isNotBlank() } ?: savedProfile.displayName,
                    role = UserRole.entries.firstOrNull { it.name == savedProfile.roleName } ?: UserRole.FARMER,
                    locale = AppLocale.fromCode(savedProfile.localeCode),
                    district = savedProfile.district,
                    village = savedProfile.village,
                    crops = savedProfile.cropsCsv.split(",").filter { it.isNotBlank() },
                    contactConsent = savedProfile.contactConsent,
                    sharePreciseLocation = savedProfile.sharePreciseLocation,
                    allowVoiceInput = savedProfile.allowVoiceInput,
                    readAloudEnabled = savedProfile.readAloudEnabled,
                    lowDataMode = savedProfile.lowDataMode,
                    onboardingComplete = savedProfile.onboardingComplete,
                    isGoogleSignedIn = isGoogle,
                    isAdminClaim = isAdmin
                )
            } else {
                UserProfile(
                    uid = firebaseUser?.uid ?: "demo_farmer_1",
                    displayName = firebaseUser?.displayName?.takeIf { it.isNotBlank() } ?: "Arulselvan",
                    isGoogleSignedIn = isGoogle,
                    isAdminClaim = isAdmin
                )
            }

            val checklistMap = if (savedChecklists.isNotEmpty()) {
                savedChecklists.associate { ent ->
                    ent.schemeId to ent.readyKeysCsv.split(",").mapNotNull { it.toIntOrNull() }.toSet()
                }
            } else {
                _state.value.checklists
            }

            val draft = savedDrafts.firstOrNull()?.let { d ->
                ListingDraftState(
                    draftId = d.draftId,
                    type = ListingType.entries.firstOrNull { it.name == d.typeName } ?: ListingType.PRODUCE,
                    title = d.title,
                    cropOrBreed = d.cropOrBreed,
                    quantityText = d.quantityText,
                    unit = d.unit,
                    priceRupeesText = d.priceRupeesText,
                    district = d.district,
                    village = d.village,
                    photoUri = d.photoUri
                )
            } ?: _state.value.listingDraft

            val mergedTx = if (savedTx.isNotEmpty()) {
                savedTx.map {
                    FinanceTransactionItem(
                        id = it.id,
                        kind = TransactionKind.entries.firstOrNull { k -> k.name == it.kindName } ?: TransactionKind.EXPENSE,
                        category = it.category,
                        crop = it.crop,
                        amountPaise = it.amountPaise,
                        dateLocal = it.dateLocal,
                        note = it.note
                    )
                }
            } else {
                ThulirSeedData.financeTransactions
            }

            val initialElig = EligibilityEngine.evaluateAll(
                _state.value.schemes,
                _state.value.eligibilityInput,
                hydratedProfile.locale
            )

            _state.update {
                it.copy(
                    initialized = true,
                    profile = hydratedProfile,
                    checklists = checklistMap,
                    listingDraft = draft,
                    offlineDownloads = savedDownloads,
                    transactions = mergedTx,
                    eligibilityResults = initialElig
                )
            }
        }
    }

    fun clearStatusMessage() {
        _state.update { it.copy(statusMessage = null) }
    }

    fun showMessage(msg: String) {
        _state.update { it.copy(statusMessage = msg) }
    }

    fun setLocale(locale: AppLocale) {
        _state.update { st ->
            val updated = st.profile.copy(locale = locale)
            st.copy(
                profile = updated,
                eligibilityResults = EligibilityEngine.evaluateAll(st.schemes, st.eligibilityInput, locale)
            )
        }
        persistProfile()
    }

    fun setPendingPhone(phone: String) {
        _state.update { it.copy(pendingPhoneNumber = phone) }
    }

    fun onGoogleSignInSuccess() {
        val user = Firebase.auth.currentUser ?: return
        val isAdmin = user.email.equals("akashparamesh21@gmail.com", ignoreCase = true) && user.isEmailVerified
        _state.update { st ->
            st.copy(
                profile = st.profile.copy(
                    uid = user.uid,
                    displayName = user.displayName?.takeIf { it.isNotBlank() } ?: st.profile.displayName,
                    isGoogleSignedIn = true,
                    isAdminClaim = isAdmin
                ),
                statusMessage = "Signed in with Google · Cloud sync enabled"
            )
        }
        persistProfile()
    }

    fun onSignedOut() {
        viewModelScope.launch {
            dao.clearProfile()
            dao.clearTransactions()
            _state.update { st ->
                st.copy(
                    profile = UserProfile(locale = st.profile.locale, onboardingComplete = false),
                    statusMessage = "Signed out · Private local cache cleared"
                )
            }
        }
    }

    fun selectRole(role: UserRole) {
        _state.update { it.copy(profile = it.profile.copy(role = role)) }
        persistProfile()
    }

    fun updateLocation(district: String, village: String, lat: Double? = null, lon: Double? = null) {
        _state.update { st ->
            st.copy(
                profile = st.profile.copy(
                    district = district.trim().ifBlank { "Krishnagiri" },
                    village = village.trim().ifBlank { "Bargur" },
                    lat = lat ?: st.profile.lat,
                    lon = lon ?: st.profile.lon
                ),
                eligibilityInput = st.eligibilityInput.copy(district = district.trim().ifBlank { "Krishnagiri" })
            )
        }
        persistProfile()
    }

    fun savePrimaryFarm(name: String, acres: Double, tenure: String, irrigation: String, crop: String = "Paddy") {
        val newFarm = FarmWorkspace(
            id = "farm_${System.currentTimeMillis()}",
            name = name.trim().ifBlank { "Green Valley Farm" },
            acres = acres.coerceAtLeast(0.1),
            tenure = tenure,
            irrigation = irrigation,
            district = _state.value.profile.district,
            primaryCrop = crop,
            seasonName = "Samba",
            sowingDateIso = "2026-12-01"
        )
        _state.update { st ->
            val updatedFarms = listOf(newFarm) + st.farms.filterNot { it.name.equals(newFarm.name, ignoreCase = true) }
            st.copy(
                farms = updatedFarms,
                eligibilityInput = st.eligibilityInput.copy(acres = newFarm.acres, tenure = newFarm.tenure)
            )
        }
        viewModelScope.launch {
            if (cloudSync.isSignedIn()) cloudSync.syncFarm(newFarm)
        }
    }

    fun toggleCropSelection(crop: String) {
        _state.update { st ->
            val cur = st.profile.crops.toMutableList()
            if (cur.contains(crop)) cur.remove(crop) else cur.add(crop)
            st.copy(profile = st.profile.copy(crops = cur))
        }
    }

    fun finishOnboarding() {
        _state.update { st ->
            val crops = st.profile.crops.ifEmpty { listOf("Paddy") }
            val updated = st.profile.copy(crops = crops, onboardingComplete = true)
            st.copy(
                profile = updated,
                eligibilityInput = st.eligibilityInput.copy(crop = crops.first())
            )
        }
        persistProfile()
    }

    fun updateProfileSafe(displayName: String, district: String, village: String, contactConsent: Boolean) {
        _state.update { st ->
            st.copy(
                profile = st.profile.copy(
                    displayName = displayName.trim().ifBlank { st.profile.displayName },
                    district = district.trim().ifBlank { st.profile.district },
                    village = village.trim(),
                    contactConsent = contactConsent
                ),
                statusMessage = "Profile updated"
            )
        }
        persistProfile()
    }

    fun updatePrivacySettings(showPhone: Boolean, preciseLoc: Boolean, allowVoice: Boolean) {
        _state.update { st ->
            st.copy(
                profile = st.profile.copy(
                    contactConsent = showPhone,
                    sharePreciseLocation = preciseLoc,
                    allowVoiceInput = allowVoice
                ),
                statusMessage = "Privacy preferences saved"
            )
        }
        persistProfile()
    }

    fun toggleReadAloud(enabled: Boolean) {
        _state.update { it.copy(profile = it.profile.copy(readAloudEnabled = enabled)) }
        persistProfile()
    }

    fun toggleLowDataMode(enabled: Boolean) {
        _state.update { it.copy(profile = it.profile.copy(lowDataMode = enabled)) }
        persistProfile()
    }

    fun toggleNotificationPref(key: String, enabled: Boolean) {
        _state.update { st ->
            st.copy(notificationPrefs = st.notificationPrefs + (key to enabled))
        }
    }

    fun markNotificationRead(id: String) {
        _state.update { st ->
            st.copy(notifications = st.notifications.map { if (it.id == id) it.copy(read = true) else it })
        }
    }

    fun markAllNotificationsRead() {
        _state.update { st ->
            st.copy(
                notifications = st.notifications.map { it.copy(read = true) },
                statusMessage = "All notifications marked as read"
            )
        }
    }

    fun addSearchHistory(query: String) {
        val clean = query.trim()
        if (clean.isBlank()) return
        _state.update { st ->
            st.copy(recentSearches = (listOf(clean) + st.recentSearches.filterNot { it.equals(clean, true) }).take(8))
        }
    }

    // --- Schemes ---
    fun updateSchemeFilter(filter: SchemeFilterState) {
        _state.update { it.copy(schemeFilter = filter) }
    }

    fun toggleSaveScheme(schemeId: String) {
        val scheme = _state.value.schemes.firstOrNull { it.id == schemeId } ?: return
        val wasSaved = _state.value.savedSchemeIds.contains(schemeId)
        _state.update { st ->
            val next = if (wasSaved) st.savedSchemeIds - schemeId else st.savedSchemeIds + schemeId
            st.copy(
                savedSchemeIds = next,
                statusMessage = if (wasSaved) "Removed from saved schemes" else "Saved scheme for offline review"
            )
        }
        viewModelScope.launch {
            if (!wasSaved) {
                dao.saveOfflineDownload(
                    OfflineDownloadEntity(
                        itemId = scheme.id,
                        kind = "SCHEME",
                        title = scheme.title.get(_state.value.profile.locale),
                        summary = scheme.summary.get(_state.value.profile.locale),
                        sourceCheckedAt = scheme.sourceCheckedAt
                    )
                )
            } else {
                dao.deleteOfflineDownload(scheme.id)
            }
            refreshOfflineDownloads()
        }
    }

    fun evaluateEligibility(input: EligibilityInput) {
        val results = EligibilityEngine.evaluateAll(_state.value.schemes, input, _state.value.profile.locale)
        _state.update { it.copy(eligibilityInput = input, eligibilityResults = results) }
    }

    fun toggleChecklistDoc(schemeId: String, docIndex: Int, totalDocs: Int) {
        val current = _state.value.checklists[schemeId] ?: emptySet()
        val next = if (current.contains(docIndex)) current - docIndex else current + docIndex
        _state.update { st ->
            st.copy(checklists = st.checklists + (schemeId to next))
        }
        viewModelScope.launch {
            dao.saveChecklist(
                SchemeChecklistEntity(
                    schemeId = schemeId,
                    readyKeysCsv = next.sorted().joinToString(","),
                    totalCount = totalDocs
                )
            )
            if (cloudSync.isSignedIn()) {
                cloudSync.syncChecklist(schemeId, next.map { "doc_$it" }, totalDocs)
            }
        }
    }

    fun updateApplicationStage(appId: String, nextStage: String, note: String) {
        _state.update { st ->
            st.copy(
                applications = st.applications.map {
                    if (it.id == appId) it.copy(stage = nextStage, notes = note, updatedDate = "11 Dec 2026") else it
                },
                statusMessage = "Personal tracker updated (not an official agency status)"
            )
        }
    }

    fun addPersonalApplication(scheme: SchemeItem) {
        if (_state.value.applications.any { it.schemeId == scheme.id }) return
        val newApp = PersonalApplication(
            id = "app_${System.currentTimeMillis()}",
            schemeId = scheme.id,
            schemeTitle = scheme.title.get(_state.value.profile.locale),
            stage = "Shortlisted",
            updatedDate = "11 Dec 2026",
            notes = "Verify current terms on ${scheme.sourceUrl}"
        )
        _state.update { it.copy(applications = listOf(newApp) + it.applications, statusMessage = "Added to personal tracker") }
    }

    // --- Marketplace ---
    fun updateListingDraft(draft: ListingDraftState) {
        _state.update { it.copy(listingDraft = draft) }
        viewModelScope.launch {
            dao.saveDraft(
                ListingDraftEntity(
                    draftId = draft.draftId,
                    ownerUid = _state.value.profile.uid,
                    typeName = draft.type.name,
                    title = draft.title,
                    cropOrBreed = draft.cropOrBreed,
                    quantityText = draft.quantityText,
                    unit = draft.unit,
                    priceRupeesText = draft.priceRupeesText,
                    district = draft.district,
                    village = draft.village,
                    photoUri = draft.photoUri
                )
            )
        }
    }

    fun publishListingDraft(): Boolean {
        val d = _state.value.listingDraft
        val qty = d.quantityText.toDoubleOrNull()
        val priceRupees = d.priceRupeesText.toDoubleOrNull()
        if (d.title.isBlank() || qty == null || qty <= 0.0 || priceRupees == null || priceRupees <= 0.0) {
            showMessage("Enter valid title, positive quantity, and positive price.")
            return false
        }
        val listingId = "lst_user_${d.draftId.hashCode().toUInt()}"
        if (_state.value.listings.any { it.id == listingId }) {
            showMessage("This draft was already published.")
            return true
        }
        val profile = _state.value.profile
        val newListing = MarketplaceListing(
            id = listingId,
            sellerUid = profile.uid,
            sellerName = profile.displayName,
            sellerVerified = false,
            type = d.type,
            title = d.title.trim(),
            cropOrBreed = d.cropOrBreed.trim().ifBlank { d.title.trim() },
            quantity = qty,
            unit = d.unit.ifBlank { "kg" },
            pricePaise = PaiseFinanceEngine.rupeesToPaise(priceRupees),
            district = d.district.ifBlank { profile.district },
            village = d.village.ifBlank { profile.village },
            distanceKm = null,
            detailPrimary = "Posted by ${profile.displayName} · Seller reported",
            detailSecondary = if (d.contactInAppOnly) "In-app chat first" else "Consented contact",
            safetyNote = "Inspect item in person before paying outside the app.",
            photoUri = d.photoUri,
            isDemo = !profile.isGoogleSignedIn
        )
        _state.update { st ->
            st.copy(
                listings = listOf(newListing) + st.listings,
                listingDraft = ListingDraftState(draftId = "draft_${System.currentTimeMillis()}"),
                statusMessage = "Listing published"
            )
        }
        viewModelScope.launch {
            dao.deleteDraft(d.draftId)
            if (cloudSync.isSignedIn()) cloudSync.publishListing(newListing)
        }
        return true
    }

    fun toggleSaveListing(listingId: String) {
        _state.update { st ->
            val next = if (st.savedListingIds.contains(listingId)) st.savedListingIds - listingId else st.savedListingIds + listingId
            st.copy(savedListingIds = next)
        }
    }

    fun updateListingStatus(listingId: String, status: ListingStatus) {
        _state.update { st ->
            st.copy(
                listings = st.listings.map { if (it.id == listingId) it.copy(status = status) else it },
                statusMessage = "Listing marked ${status.name.lowercase()}"
            )
        }
    }

    fun deleteOwnListing(listingId: String) {
        _state.update { st ->
            st.copy(
                listings = st.listings.filterNot { it.id == listingId && it.sellerUid == st.profile.uid },
                statusMessage = "Listing removed"
            )
        }
    }

    fun createBuyerOffer(listing: MarketplaceListing, qty: Double, priceRupees: Double, pickup: Boolean) {
        if (qty <= 0.0 || priceRupees <= 0.0 || listing.status != ListingStatus.ACTIVE) {
            showMessage("Offer cannot be placed on unavailable listing or invalid quantity.")
            return
        }
        val offer = BuyerOffer(
            id = "off_${System.currentTimeMillis()}",
            listingId = listing.id,
            listingTitle = listing.title,
            buyerUid = _state.value.profile.uid,
            buyerName = _state.value.profile.displayName,
            sellerUid = listing.sellerUid,
            quantity = qty,
            unit = listing.unit,
            pricePaise = PaiseFinanceEngine.rupeesToPaise(priceRupees),
            pickupIncluded = pickup
        )
        _state.update { st ->
            st.copy(offers = listOf(offer) + st.offers, statusMessage = "Offer submitted (no payment processed in app)")
        }
    }

    fun acceptOffer(offerId: String) {
        val offer = _state.value.offers.firstOrNull { it.id == offerId } ?: return
        val listing = _state.value.listings.firstOrNull { it.id == offer.listingId } ?: return
        when (val res = OfferStateMachine.acceptOffer(offer, listing, _state.value.profile.uid, "11 Dec 2026")) {
            is OfferStateMachine.TransitionResult.Accepted -> {
                _state.update { st ->
                    st.copy(
                        offers = st.offers.map { if (it.id == offerId) res.updatedOffer else it },
                        listings = st.listings.map { if (it.id == listing.id) res.updatedListing else it },
                        agreedTrades = listOf(res.trade) + st.agreedTrades,
                        statusMessage = "Offer accepted · Agreed trade recorded (payments outside app)"
                    )
                }
            }
            is OfferStateMachine.TransitionResult.Conflict -> showMessage(res.reason)
            else -> Unit
        }
    }

    fun rejectOffer(offerId: String) {
        val offer = _state.value.offers.firstOrNull { it.id == offerId } ?: return
        when (val res = OfferStateMachine.rejectOffer(offer, _state.value.profile.uid)) {
            is OfferStateMachine.TransitionResult.Updated -> {
                _state.update { st ->
                    st.copy(offers = st.offers.map { if (it.id == offerId) res.updatedOffer else it }, statusMessage = "Offer rejected")
                }
            }
            is OfferStateMachine.TransitionResult.Conflict -> showMessage(res.reason)
            else -> Unit
        }
    }

    fun counterOffer(offerId: String, newRupees: Double) {
        val offer = _state.value.offers.firstOrNull { it.id == offerId } ?: return
        when (val res = OfferStateMachine.counterOffer(offer, PaiseFinanceEngine.rupeesToPaise(newRupees), _state.value.profile.uid)) {
            is OfferStateMachine.TransitionResult.Updated -> {
                _state.update { st ->
                    st.copy(offers = st.offers.map { if (it.id == offerId) res.updatedOffer else it }, statusMessage = "Counter offer sent")
                }
            }
            is OfferStateMachine.TransitionResult.Conflict -> showMessage(res.reason)
            else -> Unit
        }
    }

    // --- Price Compare & Shop ---
    fun selectSku(skuId: String) {
        _state.update { it.copy(selectedSkuId = skuId) }
    }

    fun updateShopSkuPrice(skuId: String, priceRupees: Double, inStock: Boolean) {
        if (priceRupees <= 0.0) {
            showMessage("Enter a valid positive price")
            return
        }
        val paise = PaiseFinanceEngine.rupeesToPaise(priceRupees)
        val ownShop = _state.value.shops.first()
        _state.update { st ->
            val exists = st.shopPrices.any { it.shop.id == ownShop.id && it.skuId == skuId }
            val updated = if (exists) {
                st.shopPrices.map {
                    if (it.shop.id == ownShop.id && it.skuId == skuId) {
                        it.copy(pricePaise = paise, inStock = inStock, daysSinceUpdate = 0, updatedLabel = "Updated just now")
                    } else it
                }
            } else {
                listOf(ShopPriceEntry("pr_${System.currentTimeMillis()}", ownShop, skuId, paise, inStock, 0, "Updated just now")) + st.shopPrices
            }
            st.copy(shopPrices = updated, statusMessage = "Shop price published with timestamp")
        }
    }

    fun updateShopProfile(name: String, district: String, village: String, categories: String) {
        _state.update { st ->
            val first = st.shops.firstOrNull() ?: return@update st
            val updated = first.copy(
                name = name.trim().ifBlank { first.name },
                district = district.trim().ifBlank { first.district },
                village = village.trim().ifBlank { first.village },
                categories = categories.trim().ifBlank { first.categories },
                verified = false // Material change resets verification per spec 094
            )
            st.copy(shops = listOf(updated) + st.shops.drop(1), statusMessage = "Shop details saved · Verification reset on edit")
        }
    }

    // --- Community & Messaging ---
    fun toggleJoinGroup(groupId: String) {
        _state.update { st ->
            st.copy(groups = st.groups.map { if (it.id == groupId) it.copy(joined = !it.joined) else it })
        }
    }

    fun createCommunityPost(groupId: String, title: String, body: String): String? {
        if (title.isBlank() || body.isBlank()) {
            showMessage("Please enter a title and description.")
            return null
        }
        val group = _state.value.groups.firstOrNull { it.id == groupId } ?: _state.value.groups.first()
        val id = "post_${System.currentTimeMillis()}"
        val post = CommunityPost(
            id = id,
            groupId = group.id,
            groupName = group.cropName,
            authorUid = _state.value.profile.uid,
            authorName = _state.value.profile.displayName,
            authorRole = _state.value.profile.role.displayEn,
            title = title.trim(),
            body = body.trim(),
            timeAgo = "Just now"
        )
        _state.update { st -> st.copy(posts = listOf(post) + st.posts, statusMessage = "Question posted") }
        return id
    }

    fun addAnswerToPost(postId: String, text: String) {
        if (text.isBlank()) return
        val ans = PostAnswer(
            id = "ans_${System.currentTimeMillis()}",
            authorUid = _state.value.profile.uid,
            authorName = _state.value.profile.displayName,
            authorRole = _state.value.profile.role.displayEn,
            text = text.trim(),
            helpfulCount = 0
        )
        _state.update { st ->
            st.copy(posts = st.posts.map { if (it.id == postId) it.copy(answers = it.answers + ans) else it })
        }
    }

    fun toggleHelpfulVote(postId: String, answerId: String) {
        _state.update { st ->
            st.copy(
                posts = st.posts.map { post ->
                    if (post.id != postId) post else post.copy(
                        answers = post.answers.map { ans ->
                            if (ans.id != answerId) ans
                            else if (ans.votedByMe) ans.copy(votedByMe = false, helpfulCount = (ans.helpfulCount - 1).coerceAtLeast(0))
                            else ans.copy(votedByMe = true, helpfulCount = ans.helpfulCount + 1)
                        }
                    )
                }
            )
        }
    }

    fun openOrCreateChat(peerUid: String, peerName: String, peerRole: String): String {
        val existing = _state.value.chatThreads.firstOrNull { it.peerUid == peerUid }
        if (existing != null) return existing.id
        val newId = "chat_${peerUid}"
        val thread = ChatThread(
            id = newId,
            peerUid = peerUid,
            peerName = peerName,
            peerRole = peerRole,
            lastMessage = "Conversation started",
            lastTime = "Now",
            unreadCount = 0,
            messages = emptyList()
        )
        _state.update { st -> st.copy(chatThreads = listOf(thread) + st.chatThreads) }
        return newId
    }

    fun sendChatMessage(chatId: String, text: String) {
        if (text.isBlank()) return
        val thread = _state.value.chatThreads.firstOrNull { it.id == chatId } ?: return
        if (_state.value.blockedUserUids.contains(thread.peerUid)) {
            showMessage("You have blocked this user. Unblock in Privacy settings to chat.")
            return
        }
        val msg = ChatMessage("msg_${System.currentTimeMillis()}", true, text.trim(), "Now")
        _state.update { st ->
            st.copy(
                chatThreads = st.chatThreads.map {
                    if (it.id == chatId) it.copy(
                        messages = it.messages + msg,
                        lastMessage = msg.text,
                        lastTime = "Now",
                        unreadCount = 0
                    ) else it
                }
            )
        }
    }

    fun blockUser(uid: String, name: String) {
        _state.update { st ->
            st.copy(
                blockedUserUids = st.blockedUserUids + uid,
                statusMessage = "$name blocked · Messages and posts hidden"
            )
        }
    }

    fun unblockUser(uid: String) {
        _state.update { st ->
            st.copy(blockedUserUids = st.blockedUserUids - uid, statusMessage = "User unblocked")
        }
    }

    fun submitModerationReport(targetType: String, targetId: String, reason: String) {
        val id = "rep_${System.currentTimeMillis().toString().takeLast(4)}"
        val report = ModerationReportItem(id, targetType, targetId, "$targetType ($targetId) · $reason")
        _state.update { st ->
            st.copy(reports = listOf(report) + st.reports, statusMessage = "Report submitted for review")
        }
        viewModelScope.launch {
            if (cloudSync.isSignedIn()) cloudSync.submitReport(id, targetType, targetId, reason)
        }
    }

    // --- My Farm & Advisory ---
    fun addFarmActivity(farmId: String, title: String, dateLocal: String, notes: String, reminder: Boolean) {
        if (title.isBlank()) return
        val farmName = _state.value.farms.firstOrNull { it.id == farmId }?.name ?: _state.value.farms.first().name
        val item = FarmActivityItem(
            id = "act_${System.currentTimeMillis()}",
            farmId = farmId,
            farmName = farmName,
            title = title.trim(),
            dateLocal = dateLocal.ifBlank { "2026-12-12" },
            done = false,
            notes = notes.trim(),
            reminderEnabled = reminder
        )
        _state.update { st -> st.copy(activities = listOf(item) + st.activities, statusMessage = "Farm activity saved") }
        viewModelScope.launch {
            if (cloudSync.isSignedIn()) cloudSync.syncActivity(item)
        }
    }

    fun toggleActivityDone(activityId: String) {
        _state.update { st ->
            st.copy(activities = st.activities.map { if (it.id == activityId) it.copy(done = !it.done) else it })
        }
    }

    fun saveSoilRecord(ph: Double, oc: Double, n: String, p: String, k: String) {
        val rec = SoilTestRecord("soil_${System.currentTimeMillis()}", "2026-12-11", ph, oc, n, p, k)
        _state.update { st ->
            st.copy(soilRecords = listOf(rec) + st.soilRecords, statusMessage = "Soil record saved · Discuss values with your agri officer")
        }
    }

    fun reportPestObservation(crop: String, symptom: String) {
        if (symptom.isBlank()) return
        val obs = PestObservation("pest_${System.currentTimeMillis()}", crop, _state.value.profile.district, "$symptom · Unverified", false, "Today")
        _state.update { st ->
            st.copy(pestObservations = listOf(obs) + st.pestObservations, statusMessage = "Observation recorded as unverified report")
        }
    }

    fun saveCropGuideOffline(cropName: String) {
        viewModelScope.launch {
            dao.saveOfflineDownload(
                OfflineDownloadEntity(
                    itemId = "guide_${cropName.lowercase()}",
                    kind = "GUIDE",
                    title = "$cropName Seasonal Planning Guide",
                    summary = "Land preparation, certified seed selection, crop monitoring, and harvest maturity checks.",
                    sourceCheckedAt = "11 Dec 2026 (demo)"
                )
            )
            refreshOfflineDownloads()
            showMessage("$cropName guide saved offline")
        }
    }

    fun removeOfflineDownload(itemId: String) {
        viewModelScope.launch {
            dao.deleteOfflineDownload(itemId)
            refreshOfflineDownloads()
            showMessage("Removed offline copy")
        }
    }

    private suspend fun refreshOfflineDownloads() {
        val list = dao.observeOfflineDownloads().first()
        _state.update { it.copy(offlineDownloads = list) }
    }

    // --- Finance ---
    fun addTransaction(kind: TransactionKind, category: String, crop: String, amountRupees: Double, dateLocal: String, note: String): Boolean {
        if (amountRupees <= 0.0 || category.isBlank()) {
            showMessage("Enter a valid positive amount and category.")
            return false
        }
        val tx = FinanceTransactionItem(
            id = "tx_${System.currentTimeMillis()}",
            kind = kind,
            category = category.trim(),
            crop = crop.trim().ifBlank { "Paddy" },
            amountPaise = PaiseFinanceEngine.rupeesToPaise(amountRupees),
            dateLocal = dateLocal.ifBlank { "2026-12-11" },
            note = note.trim()
        )
        _state.update { st -> st.copy(transactions = listOf(tx) + st.transactions, statusMessage = "Transaction recorded") }
        viewModelScope.launch {
            dao.saveTransaction(
                LocalTransactionEntity(tx.id, _state.value.profile.uid, tx.kind.name, tx.category, tx.crop, tx.amountPaise, tx.dateLocal, tx.note)
            )
            if (cloudSync.isSignedIn()) cloudSync.syncTransaction(tx)
        }
        return true
    }

    fun deleteTransaction(txId: String) {
        _state.update { st -> st.copy(transactions = st.transactions.filterNot { it.id == txId }, statusMessage = "Transaction deleted") }
        viewModelScope.launch { dao.deleteTransaction(txId) }
    }

    // --- Farm Services ---
    fun postServiceRequest(type: ServiceRequestType, title: String, subtitle: String) {
        if (title.isBlank()) return
        val req = FarmServiceRequest(
            id = "srv_${System.currentTimeMillis()}",
            type = type,
            title = title.trim(),
            subtitle = subtitle.trim().ifBlank { "Request posted · Confirm terms directly" },
            district = _state.value.profile.district,
            status = "Request pending",
            memberCount = 1,
            joinedByMe = true
        )
        _state.update { st -> st.copy(serviceRequests = listOf(req) + st.serviceRequests, statusMessage = "Request posted (no booking/payment claimed)") }
    }

    fun toggleJoinServiceRequest(requestId: String) {
        _state.update { st ->
            st.copy(
                serviceRequests = st.serviceRequests.map { req ->
                    if (req.id != requestId) req
                    else if (req.joinedByMe) req.copy(joinedByMe = false, memberCount = (req.memberCount - 1).coerceAtLeast(1))
                    else req.copy(joinedByMe = true, memberCount = req.memberCount + 1)
                },
                statusMessage = "Updated service request participation"
            )
        }
    }

    // --- Thulir AI (Live Firebase AI Logic) ---
    fun setVoiceTranscript(transcript: String) {
        _state.update { it.copy(voiceTranscript = transcript) }
    }

    fun askThulirAi(question: String) {
        val clean = question.trim()
        if (clean.isBlank()) return
        val userMsg = AiChatMessage("ai_u_${System.currentTimeMillis()}", "conv_1", true, clean, timestamp = "Now")
        _state.update { st ->
            st.copy(
                aiMessages = st.aiMessages + userMsg,
                aiUiState = AiUiState.Loading
            )
        }

        viewModelScope.launch {
            try {
                val prof = _state.value.profile
                val fullAnswer = aiService.askStream(
                    question = clean,
                    locale = prof.locale,
                    district = prof.district,
                    crops = prof.crops
                ) { partial ->
                    _state.update { it.copy(aiUiState = AiUiState.Streaming(partial)) }
                }

                if (fullAnswer.isBlank()) {
                    _state.update { it.copy(aiUiState = AiUiState.Error("Thulir AI returned an empty response. Please try again.")) }
                } else {
                    val botMsg = AiChatMessage(
                        id = "ai_b_${System.currentTimeMillis()}",
                        conversationId = "conv_1",
                        isUser = false,
                        text = fullAnswer,
                        sources = listOf("tnagrisnet.tn.gov.in", "Local AAO Verification"),
                        safetyNote = "AI-assisted response · Confirm official terms & treatments locally.",
                        timestamp = "Now"
                    )
                    _state.update { st ->
                        st.copy(aiMessages = st.aiMessages + botMsg, aiUiState = AiUiState.Idle)
                    }
                }
            } catch (e: TimeoutCancellationException) {
                Log.e("ThulirViewModel", "Thulir AI timed out", e)
                _state.update { it.copy(aiUiState = AiUiState.Error("Request timed out. Check your connection and retry.")) }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("ThulirViewModel", "Thulir AI failed", e)
                _state.update { it.copy(aiUiState = AiUiState.Error(e.localizedMessage ?: "Unable to reach Thulir AI right now.")) }
            }
        }
    }

    fun saveAiAnswer(question: String, answer: String, sources: List<String>) {
        val saved = SavedAiAnswer("sav_${System.currentTimeMillis()}", question, answer, sources, "Saved today")
        _state.update { st -> st.copy(savedAiAnswers = listOf(saved) + st.savedAiAnswers, statusMessage = "Answer saved") }
    }

    fun removeSavedAiAnswer(id: String) {
        _state.update { st -> st.copy(savedAiAnswers = st.savedAiAnswers.filterNot { it.id == id }) }
    }

    fun startNewAiConversation() {
        _state.update { st ->
            st.copy(aiMessages = ThulirSeedData.initialAiMessages, aiUiState = AiUiState.Idle)
        }
    }

    // --- Verification & Admin (Role-guarded) ---
    fun submitVerificationRequest(roleLabel: String, summary: String) {
        val ticket = VerificationTicket(
            id = "ver_${System.currentTimeMillis()}",
            uid = _state.value.profile.uid,
            name = _state.value.profile.displayName,
            roleLabel = roleLabel,
            evidenceSummary = summary.ifBlank { "Reference details submitted (no sensitive Aadhaar/bank upload)" }
        )
        _state.update { st ->
            st.copy(
                verificationTickets = listOf(ticket) + st.verificationTickets,
                profile = st.profile.copy(verificationStatus = "Pending admin review"),
                statusMessage = "Verification submitted for admin review"
            )
        }
    }

    fun adminDecideVerification(ticketId: String, approve: Boolean, reason: String) {
        if (!_state.value.profile.isAdminClaim) {
            showMessage("Access denied: verified admin claim required.")
            return
        }
        val status = if (approve) "APPROVED" else "REJECTED"
        _state.update { st ->
            st.copy(
                verificationTickets = st.verificationTickets.map { if (it.id == ticketId) it.copy(status = status) else it },
                auditLogs = listOf("Now · Admin $status verification $ticketId ($reason)") + st.auditLogs,
                statusMessage = "Verification $status and audited"
            )
        }
    }

    fun adminModerateListing(listingId: String, hide: Boolean, reason: String) {
        if (!_state.value.profile.isAdminClaim) {
            showMessage("Access denied: verified admin claim required.")
            return
        }
        val next = if (hide) ListingStatus.HIDDEN else ListingStatus.ACTIVE
        _state.update { st ->
            st.copy(
                listings = st.listings.map { if (it.id == listingId) it.copy(status = next) else it },
                auditLogs = listOf("Now · Admin set listing $listingId -> $next ($reason)") + st.auditLogs,
                statusMessage = "Listing moderation audited"
            )
        }
    }

    fun adminResolveReport(reportId: String, status: String) {
        if (!_state.value.profile.isAdminClaim) {
            showMessage("Access denied: verified admin claim required.")
            return
        }
        _state.update { st ->
            st.copy(
                reports = st.reports.map { if (it.id == reportId) it.copy(status = status) else it },
                auditLogs = listOf("Now · Admin marked report $reportId -> $status") + st.auditLogs,
                statusMessage = "Report updated"
            )
        }
    }

    fun adminPublishScheme(titleEn: String, titleTa: String, authority: String, sourceUrl: String): Boolean {
        if (!_state.value.profile.isAdminClaim) {
            showMessage("Access denied: verified admin claim required.")
            return false
        }
        if (titleEn.isBlank() || !sourceUrl.startsWith("https://")) {
            showMessage("Scheme requires title and verified https:// official source URL.")
            return false
        }
        val scheme = SchemeItem(
            id = "sch_adm_${System.currentTimeMillis()}",
            title = BiText(titleEn.trim(), titleTa.trim().ifBlank { titleEn.trim() }),
            summary = BiText("Published by Thulir scheme editor. Confirm current guidelines on official portal.", "துளிர் திட்ட பதிப்பாளரால் வெளியிடப்பட்டது."),
            authority = authority.trim().ifBlank { "Tamil Nadu Agriculture Dept" },
            level = SchemeLevel.STATE,
            benefitType = BenefitType.SUBSIDY,
            deadlineIso = null,
            deadlineDisplay = BiText("Verify official deadline", "அதிகாரப்பூர்வ கடைசி தேதியை சரிபார்க்கவும்"),
            sourceUrl = sourceUrl.trim(),
            sourceCheckedAt = "11 Dec 2026",
            rulesVersion = "v1.1",
            rules = emptyList(),
            documentKeys = listOf(BiText("Land record", "நில ஆவணம்"), BiText("Farmer ID", "விவசாயி அடையாளம்")),
            isDemo = false
        )
        _state.update { st ->
            st.copy(
                schemes = EligibilityEngine.sortSchemesByDeadline(listOf(scheme) + st.schemes),
                auditLogs = listOf("Now · Admin published scheme ${scheme.id} ($sourceUrl)") + st.auditLogs,
                statusMessage = "Scheme published and audited"
            )
        }
        return true
    }

    private fun persistProfile() {
        val p = _state.value.profile
        viewModelScope.launch {
            dao.saveProfile(
                LocalProfileEntity(
                    uid = p.uid,
                    displayName = p.displayName,
                    roleName = p.role.name,
                    localeCode = p.locale.code,
                    district = p.district,
                    village = p.village,
                    cropsCsv = p.crops.joinToString(","),
                    contactConsent = p.contactConsent,
                    sharePreciseLocation = p.sharePreciseLocation,
                    allowVoiceInput = p.allowVoiceInput,
                    readAloudEnabled = p.readAloudEnabled,
                    lowDataMode = p.lowDataMode,
                    onboardingComplete = p.onboardingComplete
                )
            )
            if (cloudSync.isSignedIn()) {
                cloudSync.syncUserProfile(p)
            }
        }
    }

    companion object {
        fun factory(context: Context): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val db = ThulirRoomDatabase.getInstance(context)
                return ThulirViewModel(
                    dao = db.thulirDao(),
                    cloudSync = FirestoreCloudSync(context),
                    aiService = ThulirAiService()
                ) as T
            }
        }
    }
}
