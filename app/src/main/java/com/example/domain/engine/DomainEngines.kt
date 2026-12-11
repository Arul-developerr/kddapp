package com.example.domain.engine

import com.example.core.i18n.AppLocale
import com.example.domain.model.AgreedTradeRecord
import com.example.domain.model.AgriShop
import com.example.domain.model.BuyerOffer
import com.example.domain.model.EligibilityInput
import com.example.domain.model.EligibilityMatchStatus
import com.example.domain.model.EligibilityResult
import com.example.domain.model.FinanceTransactionItem
import com.example.domain.model.MarketplaceListing
import com.example.domain.model.OfferStatus
import com.example.domain.model.RuleEvaluation
import com.example.domain.model.SchemeItem
import com.example.domain.model.ShopPriceEntry
import com.example.domain.model.TransactionKind
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.roundToLong
import kotlin.math.sin
import kotlin.math.sqrt

object EligibilityEngine {
    fun evaluateAll(
        schemes: List<SchemeItem>,
        input: EligibilityInput,
        locale: AppLocale,
        checkedAt: String = "11 Dec 2026"
    ): List<EligibilityResult> {
        return schemes.map { scheme ->
            evaluateSingle(scheme, input, locale, checkedAt)
        }.sortedWith(
            compareBy<EligibilityResult> { it.status.ordinal }
                .thenBy { it.scheme.deadlineIso ?: "9999-12-31" }
        )
    }

    fun evaluateSingle(
        scheme: SchemeItem,
        input: EligibilityInput,
        locale: AppLocale,
        checkedAt: String = "11 Dec 2026"
    ): EligibilityResult {
        val evals = scheme.rules.map { rule ->
            val passed: Boolean? = when {
                rule.requiredState != null -> {
                    if (input.state.isBlank()) null
                    else input.state.equals(rule.requiredState, ignoreCase = true)
                }
                rule.maxAcres != null -> {
                    if (input.acres == null || input.acres <= 0.0) null
                    else input.acres <= rule.maxAcres
                }
                rule.allowedCrops.isNotEmpty() -> {
                    if (input.crop.isNullOrBlank()) null
                    else rule.allowedCrops.any { it.equals(input.crop, ignoreCase = true) }
                }
                rule.requiredTenure != null -> {
                    if (input.tenure.isNullOrBlank()) null
                    else input.tenure.equals(rule.requiredTenure, ignoreCase = true)
                }
                else -> null
            }
            RuleEvaluation(
                ruleDescription = if (locale == AppLocale.TAMIL) rule.descriptionTa else rule.descriptionEn,
                passed = passed,
                mandatory = rule.mandatory
            )
        }

        val mandatoryFailed = evals.any { it.mandatory && it.passed == false }
        val anyUnknown = evals.any { it.passed == null }
        val optionalFailed = evals.any { !it.mandatory && it.passed == false }

        val status = when {
            mandatoryFailed -> EligibilityMatchStatus.NOT_MATCHED
            anyUnknown || optionalFailed -> EligibilityMatchStatus.NEEDS_REVIEW
            else -> EligibilityMatchStatus.POTENTIAL_MATCH
        }
        return EligibilityResult(scheme, status, evals, checkedAt)
    }

    fun sortSchemesByDeadline(schemes: List<SchemeItem>): List<SchemeItem> =
        schemes.sortedWith(compareBy<SchemeItem> { it.deadlineIso ?: "9999-12-31" }.thenBy { it.id })
}

object PriceRankEngine {
    const val STALE_CUTOFF_DAYS = 7

    fun haversineKm(lat1: Double?, lon1: Double?, lat2: Double?, lon2: Double?): Double? {
        if (lat1 == null || lon1 == null || lat2 == null || lon2 == null) return null
        val r = 6371.0
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)
        val a = sin(dLat / 2) * sin(dLat / 2) +
            cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2)) *
            sin(dLon / 2) * sin(dLon / 2)
        val c = 2 * atan2(sqrt(a), sqrt(1 - a))
        return (r * c * 10.0).roundToLong() / 10.0
    }

    data class RankedShopPrice(
        val entry: ShopPriceEntry,
        val distanceKm: Double?,
        val isStale: Boolean
    )

    fun rankShops(
        entries: List<ShopPriceEntry>,
        userLat: Double?,
        userLon: Double?,
        radiusKm: Double?,
        sortByDistance: Boolean
    ): List<RankedShopPrice> {
        return entries.map { entry ->
            val dist = haversineKm(userLat, userLon, entry.shop.lat, entry.shop.lon)
            RankedShopPrice(
                entry = entry,
                distanceKm = dist,
                isStale = entry.daysSinceUpdate > STALE_CUTOFF_DAYS
            )
        }.filter { ranked ->
            radiusKm == null || ranked.distanceKm == null || ranked.distanceKm <= radiusKm
        }.sortedWith(
            if (sortByDistance) {
                compareBy<RankedShopPrice> { it.isStale }
                    .thenBy { it.distanceKm ?: Double.MAX_VALUE }
                    .thenBy { it.entry.pricePaise }
                    .thenBy { it.entry.id }
            } else {
                compareBy<RankedShopPrice> { it.isStale }
                    .thenBy { it.entry.pricePaise }
                    .thenBy { it.distanceKm ?: Double.MAX_VALUE }
                    .thenBy { it.entry.id }
            }
        )
    }
}

object PaiseFinanceEngine {
    fun rupeesToPaise(rupees: Double): Long {
        require(rupees >= 0.0) { "Amount cannot be negative" }
        return (rupees * 100.0).roundToLong()
    }

    fun calculateTrueCostPaise(
        unitPricePaise: Long,
        quantity: Double,
        travelPaise: Long,
        otherPaise: Long
    ): Long {
        require(unitPricePaise > 0L) { "Unit price must be positive" }
        require(quantity > 0.0) { "Quantity must be positive" }
        require(travelPaise >= 0L && otherPaise >= 0L) { "Costs cannot be negative" }
        val productSubtotal = (unitPricePaise * quantity).roundToLong()
        return productSubtotal + travelPaise + otherPaise
    }

    /**
     * Computes net selling proceeds (gross sales minus selling costs).
     * Explicitly distinct from farm profit.
     */
    fun calculateNetSellingProceedsPaise(
        sellPricePaisePerUnit: Long,
        quantity: Double,
        transportPaise: Long,
        commissionPaise: Long,
        otherPaise: Long = 0L
    ): Long {
        require(sellPricePaisePerUnit >= 0L && quantity >= 0.0)
        require(transportPaise >= 0L && commissionPaise >= 0L && otherPaise >= 0L)
        val gross = (sellPricePaisePerUnit * quantity).roundToLong()
        return gross - transportPaise - commissionPaise - otherPaise
    }

    data class ProfitSummary(
        val totalIncomePaise: Long,
        val totalExpensePaise: Long,
        val netProfitPaise: Long
    )

    fun summarizeTransactions(items: List<FinanceTransactionItem>): ProfitSummary {
        var income = 0L
        var expense = 0L
        items.forEach { tx ->
            if (tx.kind == TransactionKind.INCOME) income += tx.amountPaise
            else expense += tx.amountPaise
        }
        return ProfitSummary(income, expense, income - expense)
    }

    fun formatInr(paise: Long): String {
        val negative = paise < 0
        val absPaise = kotlin.math.abs(paise)
        val wholeRupees = absPaise / 100L
        val remPaise = absPaise % 100L
        val formattedInt = formatIndianNumber(wholeRupees)
        val prefix = if (negative) "-₹" else "₹"
        return if (remPaise == 0L) {
            "$prefix$formattedInt"
        } else {
            "$prefix$formattedInt.${remPaise.toString().padStart(2, '0')}"
        }
    }

    private fun formatIndianNumber(value: Long): String {
        val s = value.toString()
        if (s.length <= 3) return s
        val lastThree = s.takeLast(3)
        val rest = s.dropLast(3)
        val groupedRest = rest.reversed().chunked(2).joinToString(",").reversed()
        return "$groupedRest,$lastThree"
    }
}

object OfferStateMachine {
    sealed interface TransitionResult {
        data class Accepted(
            val updatedOffer: BuyerOffer,
            val updatedListing: MarketplaceListing,
            val trade: AgreedTradeRecord
        ) : TransitionResult

        data class Updated(val updatedOffer: BuyerOffer) : TransitionResult
        data class Conflict(val reason: String) : TransitionResult
    }

    fun acceptOffer(
        offer: BuyerOffer,
        listing: MarketplaceListing,
        actorUid: String,
        agreedAt: String
    ): TransitionResult {
        if (offer.sellerUid != actorUid) {
            return TransitionResult.Conflict("Only the listing seller can accept this offer.")
        }
        if (offer.status != OfferStatus.PENDING && offer.status != OfferStatus.COUNTERED) {
            return TransitionResult.Conflict("Offer is already ${offer.status.name.lowercase()}.")
        }
        if (offer.quantity > listing.quantity + 0.0001) {
            return TransitionResult.Conflict("Requested quantity exceeds remaining stock (${listing.quantity} ${listing.unit}).")
        }
        val remaining = (listing.quantity - offer.quantity).coerceAtLeast(0.0)
        val updatedListing = listing.copy(
            quantity = remaining,
            status = if (remaining <= 0.0001) com.example.domain.model.ListingStatus.SOLD else listing.status
        )
        val updatedOffer = offer.copy(status = OfferStatus.ACCEPTED, version = offer.version + 1)
        val trade = AgreedTradeRecord(
            id = "trade_${offer.id}",
            listingId = listing.id,
            offerId = offer.id,
            listingTitle = listing.title,
            quantity = offer.quantity,
            unit = offer.unit,
            agreedTotalPaise = (offer.pricePaise * offer.quantity).roundToLong(),
            agreedAt = agreedAt
        )
        return TransitionResult.Accepted(updatedOffer, updatedListing, trade)
    }

    fun rejectOffer(offer: BuyerOffer, actorUid: String): TransitionResult {
        if (offer.sellerUid != actorUid) return TransitionResult.Conflict("Only seller can reject.")
        if (offer.status != OfferStatus.PENDING && offer.status != OfferStatus.COUNTERED) {
            return TransitionResult.Conflict("Offer cannot be rejected in state ${offer.status}.")
        }
        return TransitionResult.Updated(offer.copy(status = OfferStatus.REJECTED, version = offer.version + 1))
    }

    fun counterOffer(offer: BuyerOffer, newPricePaise: Long, actorUid: String): TransitionResult {
        if (actorUid != offer.sellerUid && actorUid != offer.buyerUid) {
            return TransitionResult.Conflict("Only offer parties can counter.")
        }
        if (newPricePaise <= 0L) return TransitionResult.Conflict("Counter price must be positive.")
        if (offer.status != OfferStatus.PENDING && offer.status != OfferStatus.COUNTERED) {
            return TransitionResult.Conflict("Cannot counter closed offer.")
        }
        return TransitionResult.Updated(
            offer.copy(pricePaise = newPricePaise, status = OfferStatus.COUNTERED, version = offer.version + 1)
        )
    }
}
