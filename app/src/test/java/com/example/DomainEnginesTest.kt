package com.example

import com.example.core.i18n.AppLocale
import com.example.core.i18n.BiText
import com.example.domain.engine.EligibilityEngine
import com.example.domain.engine.OfferStateMachine
import com.example.domain.engine.PaiseFinanceEngine
import com.example.domain.engine.PriceRankEngine
import com.example.domain.model.AgriShop
import com.example.domain.model.BenefitType
import com.example.domain.model.BuyerOffer
import com.example.domain.model.EligibilityInput
import com.example.domain.model.EligibilityMatchStatus
import com.example.domain.model.FinanceTransactionItem
import com.example.domain.model.ListingStatus
import com.example.domain.model.ListingType
import com.example.domain.model.MarketplaceListing
import com.example.domain.model.OfferStatus
import com.example.domain.model.SchemeItem
import com.example.domain.model.SchemeLevel
import com.example.domain.model.SchemeRule
import com.example.domain.model.ShopPriceEntry
import com.example.domain.model.TransactionKind
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class DomainEnginesTest {

    private fun sampleScheme(id: String, deadlineIso: String?, maxAcres: Double? = 5.0): SchemeItem =
        SchemeItem(
            id = id,
            title = BiText("Scheme $id", "திட்டம் $id"),
            summary = BiText("Summary", "சுருக்கம்"),
            authority = "TN Agri Dept",
            level = SchemeLevel.STATE,
            benefitType = BenefitType.SUBSIDY,
            deadlineIso = deadlineIso,
            deadlineDisplay = BiText(deadlineIso ?: "Verify portal", "சரிபார்க்கவும்"),
            sourceUrl = "https://www.tnagrisnet.tn.gov.in",
            sourceCheckedAt = "11 Dec 2026",
            rulesVersion = "v1",
            rules = listOf(
                SchemeRule("state", "Must be in Tamil Nadu", "தமிழ்நாடு", mandatory = true, requiredState = "Tamil Nadu"),
                SchemeRule("acres", "Max 5 acres", "அதிகபட்சம் 5 ஏக்கர்", mandatory = true, maxAcres = maxAcres)
            ),
            documentKeys = emptyList()
        )

    @Test
    fun eligibilityEngine_mandatoryPassFailUnknownAndDeadlineSort() {
        val openEnded = sampleScheme("open", null)
        val sooner = sampleScheme("soon", "2026-12-20")
        val later = sampleScheme("later", "2027-01-15")

        val sorted = EligibilityEngine.sortSchemesByDeadline(listOf(openEnded, later, sooner))
        assertEquals(listOf("soon", "later", "open"), sorted.map { it.id })

        val matched = EligibilityEngine.evaluateSingle(
            sooner,
            EligibilityInput("Tamil Nadu", "Krishnagiri", 2.5, "Owned", "Paddy"),
            AppLocale.ENGLISH
        )
        assertEquals(EligibilityMatchStatus.POTENTIAL_MATCH, matched.status)

        val unknown = EligibilityEngine.evaluateSingle(
            sooner,
            EligibilityInput("Tamil Nadu", "Krishnagiri", null, "Owned", "Paddy"),
            AppLocale.ENGLISH
        )
        assertEquals(EligibilityMatchStatus.NEEDS_REVIEW, unknown.status)

        val failed = EligibilityEngine.evaluateSingle(
            sooner,
            EligibilityInput("Tamil Nadu", "Krishnagiri", 12.0, "Owned", "Paddy"),
            AppLocale.ENGLISH
        )
        assertEquals(EligibilityMatchStatus.NOT_MATCHED, failed.status)
    }

    @Test
    fun priceRankEngine_haversineNullSafeRadiusAndStaleOrdering() {
        assertNull(PriceRankEngine.haversineKm(null, 78.3, 12.5, 78.4))
        val zeroDist = PriceRankEngine.haversineKm(12.5446, 78.3614, 12.5446, 78.3614)
        assertEquals(0.0, zeroDist ?: -1.0, 0.01)

        val nearShop = AgriShop("s1", "Near Shop", "Krishnagiri", "Bargur", 12.55, 78.36, true, "9-7", "Seeds")
        val farShop = AgriShop("s2", "Far Shop", "Salem", "Omalur", 11.74, 78.04, true, "9-7", "Seeds")

        val fresh = ShopPriceEntry("p1", nearShop, "sku_1", 49000L, true, 2, "2 days ago")
        val staleCheaper = ShopPriceEntry("p2", nearShop, "sku_1", 45000L, true, 12, "12 days ago")
        val farFresh = ShopPriceEntry("p3", farShop, "sku_1", 46000L, true, 1, "Yesterday")

        val rankedWithin20Km = PriceRankEngine.rankShops(
            entries = listOf(staleCheaper, farFresh, fresh),
            userLat = 12.5446,
            userLon = 78.3614,
            radiusKm = 20.0,
            sortByDistance = false
        )
        assertEquals(2, rankedWithin20Km.size)
        // Fresh quote MUST rank ahead of stale cheaper quote
        assertEquals("p1", rankedWithin20Km.first().entry.id)
        assertFalse(rankedWithin20Km.first().isStale)
        assertTrue(rankedWithin20Km.last().isStale)
    }

    @Test
    fun paiseFinanceEngine_exactArithmeticAndInrFormatting() {
        val tx = listOf(
            FinanceTransactionItem("1", TransactionKind.INCOME, "Harvest", "Paddy", PaiseFinanceEngine.rupeesToPaise(1000.0), "2026-12-10", ""),
            FinanceTransactionItem("2", TransactionKind.EXPENSE, "Seeds", "Paddy", PaiseFinanceEngine.rupeesToPaise(250.50), "2026-12-10", "")
        )
        val summary = PaiseFinanceEngine.summarizeTransactions(tx)
        assertEquals(74950L, summary.netProfitPaise)
        assertEquals("₹749.50", PaiseFinanceEngine.formatInr(summary.netProfitPaise))
        assertEquals("₹1,25,000", PaiseFinanceEngine.formatInr(12500000L))

        val proceeds = PaiseFinanceEngine.calculateNetSellingProceedsPaise(
            sellPricePaisePerUnit = 2000L, // ₹20
            quantity = 10.0,
            transportPaise = 5000L, // ₹50
            commissionPaise = 1000L // ₹10
        )
        assertEquals(14000L, proceeds) // ₹140.00 exact
        assertEquals("₹140", PaiseFinanceEngine.formatInr(proceeds))
    }

    @Test
    fun offerStateMachine_atomicStockDeductionAndDoubleAcceptConflict() {
        val listing = MarketplaceListing(
            id = "lst_1",
            sellerUid = "seller_1",
            sellerName = "Murugan",
            sellerVerified = true,
            type = ListingType.PRODUCE,
            title = "Tomatoes",
            cropOrBreed = "Tomato",
            quantity = 100.0,
            unit = "kg",
            pricePaise = 3000L,
            district = "Krishnagiri",
            village = "Bargur",
            distanceKm = 4.0,
            detailPrimary = "Grade A",
            detailSecondary = "Fresh",
            safetyNote = "Inspect before paying"
        )
        val offer = BuyerOffer(
            id = "off_1",
            listingId = "lst_1",
            listingTitle = "Tomatoes",
            buyerUid = "buyer_1",
            buyerName = "Ravi",
            sellerUid = "seller_1",
            quantity = 100.0,
            unit = "kg",
            pricePaise = 2900L,
            pickupIncluded = true
        )

        val nonSellerAttempt = OfferStateMachine.acceptOffer(offer, listing, "buyer_1", "11 Dec 2026")
        assertTrue(nonSellerAttempt is OfferStateMachine.TransitionResult.Conflict)

        val firstAccept = OfferStateMachine.acceptOffer(offer, listing, "seller_1", "11 Dec 2026")
        assertTrue(firstAccept is OfferStateMachine.TransitionResult.Accepted)
        val accepted = firstAccept as OfferStateMachine.TransitionResult.Accepted
        assertEquals(OfferStatus.ACCEPTED, accepted.updatedOffer.status)
        assertEquals(0.0, accepted.updatedListing.quantity, 0.001)
        assertEquals(ListingStatus.SOLD, accepted.updatedListing.status)
        assertEquals(290000L, accepted.trade.agreedTotalPaise)

        val doubleAccept = OfferStateMachine.acceptOffer(accepted.updatedOffer, accepted.updatedListing, "seller_1", "11 Dec 2026")
        assertTrue(doubleAccept is OfferStateMachine.TransitionResult.Conflict)
    }
}
