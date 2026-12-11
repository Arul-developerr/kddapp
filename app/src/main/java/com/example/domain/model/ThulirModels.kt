package com.example.domain.model

import com.example.core.i18n.AppLocale
import com.example.core.i18n.BiText

enum class UserRole(val displayEn: String, val displayTa: String) {
    FARMER("Farmer", "விவசாயி"),
    MENTOR("Mentor", "வழிகாட்டி"),
    BUYER("Buyer / trader", "வாங்குபவர் / வியாபாரி"),
    SHOP("Shop owner", "கடை உரிமையாளர்");

    fun label(locale: AppLocale) = if (locale == AppLocale.TAMIL) displayTa else displayEn
}

data class UserProfile(
    val uid: String = "demo_farmer_1",
    val displayName: String = "Arulselvan",
    val phoneMasked: String = "+91 ••••• 43210",
    val role: UserRole = UserRole.FARMER,
    val locale: AppLocale = AppLocale.ENGLISH,
    val state: String = "Tamil Nadu",
    val district: String = "Krishnagiri",
    val village: String = "Bargur",
    val lat: Double? = 12.5446,
    val lon: Double? = 78.3614,
    val contactConsent: Boolean = false,
    val sharePreciseLocation: Boolean = false,
    val allowVoiceInput: Boolean = false,
    val readAloudEnabled: Boolean = false,
    val lowDataMode: Boolean = false,
    val onboardingComplete: Boolean = false,
    val verificationStatus: String = "Not verified",
    val crops: List<String> = listOf("Paddy", "Tomato"),
    val isGoogleSignedIn: Boolean = false,
    val isAdminClaim: Boolean = false
)

enum class SchemeLevel { STATE, CENTRAL }
enum class BenefitType { SUBSIDY, INSURANCE, CREDIT }
enum class EligibilityMatchStatus { POTENTIAL_MATCH, NEEDS_REVIEW, NOT_MATCHED }

data class SchemeRule(
    val key: String,
    val descriptionEn: String,
    val descriptionTa: String,
    val mandatory: Boolean,
    val requiredState: String? = null,
    val maxAcres: Double? = null,
    val allowedCrops: List<String> = emptyList(),
    val requiredTenure: String? = null
)

data class SchemeItem(
    val id: String,
    val title: BiText,
    val summary: BiText,
    val authority: String,
    val level: SchemeLevel,
    val benefitType: BenefitType,
    val deadlineIso: String?, // nullable = open-ended / verify on portal
    val deadlineDisplay: BiText,
    val sourceUrl: String,
    val sourceCheckedAt: String,
    val rulesVersion: String,
    val rules: List<SchemeRule>,
    val documentKeys: List<BiText>,
    val isDemo: Boolean = true
)

data class EligibilityInput(
    val state: String,
    val district: String,
    val acres: Double?,
    val tenure: String?,
    val crop: String?
)

data class RuleEvaluation(
    val ruleDescription: String,
    val passed: Boolean?, // null = unknown
    val mandatory: Boolean
)

data class EligibilityResult(
    val scheme: SchemeItem,
    val status: EligibilityMatchStatus,
    val reasons: List<RuleEvaluation>,
    val checkedAt: String
)

data class PersonalApplication(
    val id: String,
    val schemeId: String,
    val schemeTitle: String,
    val stage: String, // Shortlisted, Documents prepared, Submitted to department, Official decision
    val updatedDate: String,
    val notes: String
)

enum class ListingType(val labelEn: String, val labelTa: String) {
    PRODUCE("Produce", "விளைபொருள்"),
    SEED("Seeds", "விதைகள்"),
    CATTLE("Cattle", "கால்நடை"),
    EQUIPMENT("Equipment", "இயந்திரம்");

    fun label(locale: AppLocale) = if (locale == AppLocale.TAMIL) labelTa else labelEn
}

enum class ListingStatus { ACTIVE, PAUSED, SOLD, HIDDEN }

data class MarketplaceListing(
    val id: String,
    val sellerUid: String,
    val sellerName: String,
    val sellerVerified: Boolean,
    val type: ListingType,
    val title: String,
    val cropOrBreed: String,
    val quantity: Double,
    val unit: String,
    val pricePaise: Long,
    val district: String,
    val village: String,
    val distanceKm: Double?,
    val detailPrimary: String,
    val detailSecondary: String,
    val safetyNote: String,
    val status: ListingStatus = ListingStatus.ACTIVE,
    val photoUri: String? = null,
    val contactConsent: Boolean = false,
    val isDemo: Boolean = true
)

enum class OfferStatus { PENDING, COUNTERED, ACCEPTED, REJECTED, WITHDRAWN }

data class BuyerOffer(
    val id: String,
    val listingId: String,
    val listingTitle: String,
    val buyerUid: String,
    val buyerName: String,
    val sellerUid: String,
    val quantity: Double,
    val unit: String,
    val pricePaise: Long,
    val pickupIncluded: Boolean,
    val status: OfferStatus = OfferStatus.PENDING,
    val version: Int = 1
)

data class AgreedTradeRecord(
    val id: String,
    val listingId: String,
    val offerId: String,
    val listingTitle: String,
    val quantity: Double,
    val unit: String,
    val agreedTotalPaise: Long,
    val agreedAt: String
)

data class ProductSku(
    val skuId: String,
    val name: String,
    val category: String,
    val packQuantity: Double,
    val packUnit: String,
    val brand: String
)

data class AgriShop(
    val id: String,
    val name: String,
    val district: String,
    val village: String,
    val lat: Double?,
    val lon: Double?,
    val verified: Boolean,
    val hours: String,
    val categories: String
)

data class ShopPriceEntry(
    val id: String,
    val shop: AgriShop,
    val skuId: String,
    val pricePaise: Long,
    val inStock: Boolean,
    val daysSinceUpdate: Int,
    val updatedLabel: String,
    val isDemo: Boolean = true
)

data class CropGroup(
    val id: String,
    val cropName: String,
    val memberLabel: String,
    val district: String,
    val pinnedGuide: String,
    val joined: Boolean = false
)

data class CommunityPost(
    val id: String,
    val groupId: String,
    val groupName: String,
    val authorUid: String,
    val authorName: String,
    val authorRole: String,
    val title: String,
    val body: String,
    val timeAgo: String,
    val answers: List<PostAnswer> = emptyList(),
    val hidden: Boolean = false
)

data class PostAnswer(
    val id: String,
    val authorUid: String,
    val authorName: String,
    val authorRole: String,
    val text: String,
    val helpfulCount: Int,
    val votedByMe: Boolean = false
)

data class MentorProfile(
    val uid: String,
    val name: String,
    val primaryCrop: String,
    val crops: List<String>,
    val district: String,
    val yearsReported: Int,
    val verified: Boolean,
    val languages: String
)

data class ChatThread(
    val id: String,
    val peerUid: String,
    val peerName: String,
    val peerRole: String,
    val lastMessage: String,
    val lastTime: String,
    val unreadCount: Int,
    val messages: List<ChatMessage>
)

data class ChatMessage(
    val id: String,
    val senderIsMe: Boolean,
    val text: String,
    val timestamp: String,
    val pending: Boolean = false
)

data class FarmWorkspace(
    val id: String,
    val name: String,
    val acres: Double,
    val tenure: String,
    val irrigation: String,
    val district: String,
    val primaryCrop: String,
    val seasonName: String,
    val sowingDateIso: String
)

data class FarmActivityItem(
    val id: String,
    val farmId: String,
    val farmName: String,
    val title: String,
    val dateLocal: String,
    val done: Boolean,
    val notes: String,
    val reminderEnabled: Boolean = false
)

data class SoilTestRecord(
    val id: String,
    val dateLocal: String,
    val ph: Double,
    val organicCarbonPct: Double,
    val nitrogen: String,
    val phosphorus: String,
    val potassium: String
)

data class PestObservation(
    val id: String,
    val crop: String,
    val region: String,
    val symptom: String,
    val verified: Boolean,
    val observedAt: String
)

data class MandiRate(
    val id: String,
    val crop: String,
    val marketName: String,
    val district: String,
    val modalPaisePerQuintal: Long,
    val deltaPercent: Double,
    val distanceKm: Int?,
    val fetchedAt: String,
    val isDemo: Boolean = true
)

enum class TransactionKind { INCOME, EXPENSE }

data class FinanceTransactionItem(
    val id: String,
    val kind: TransactionKind,
    val category: String,
    val crop: String,
    val amountPaise: Long,
    val dateLocal: String,
    val note: String
)

enum class ServiceRequestType { RENTAL, LABOUR, TRANSPORT, GROUP_BUYING }

data class FarmServiceRequest(
    val id: String,
    val type: ServiceRequestType,
    val title: String,
    val subtitle: String,
    val district: String,
    val status: String,
    val memberCount: Int = 1,
    val joinedByMe: Boolean = false
)

data class AgriOfficer(
    val id: String,
    val officeName: String,
    val roleTitle: String,
    val district: String,
    val sourceUrl: String,
    val verifiedAt: String
)

data class AiChatMessage(
    val id: String,
    val conversationId: String,
    val isUser: Boolean,
    val text: String,
    val sources: List<String> = emptyList(),
    val safetyNote: String? = null,
    val timestamp: String
)

data class SavedAiAnswer(
    val id: String,
    val question: String,
    val answer: String,
    val sources: List<String>,
    val savedAt: String
)

data class AppNotification(
    val id: String,
    val title: BiText,
    val body: BiText,
    val timeAgo: String,
    val targetRoute: Int,
    val read: Boolean = false
)

data class VerificationTicket(
    val id: String,
    val uid: String,
    val name: String,
    val roleLabel: String,
    val evidenceSummary: String,
    val status: String = "PENDING"
)

data class ModerationReportItem(
    val id: String,
    val targetType: String,
    val targetId: String,
    val summary: String,
    val status: String = "OPEN"
)
