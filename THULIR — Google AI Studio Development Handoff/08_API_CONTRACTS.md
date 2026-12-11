# Backend API contracts (proposed callable function interfaces)
Firebase callable functions use auth + App Check where supported, derive actor UID from token, not payload; requestId/mutationId unique per mutation. Return {ok,data,serverTime,requestId}; errors {code,messageKey,fieldErrors?,retryable}. Codes UNAUTHENTICATED, PERMISSION_DENIED, INVALID_ARGUMENT, NOT_FOUND, CONFLICT, RATE_LIMITED, UNAVAILABLE. Translate messageKey client-side. All money integer paise. Limit pagination max 30 and opaque cursor. No secret keys or contact PII in error.
| Operation | Request | Response / authorization |
|---|---|---|
| finishOnboarding | role, locale, district, optional village, farmDraft, cropIds, mutationId | profile, nextRoute; authenticated, no admin role |
| evaluateEligibility | profile fields, optional schemeIds | matches[{schemeId,status,reasons,rulesVersion}], checkedAt; authenticated; no approval |
| publishListing | draftId, type, fields, validated mediaPaths, mutationId | listingId, status; owner and moderation rules |
| updateListing | listingId, patch, expectedVersion, mutationId | version/status; owner |
| createOffer | listingId, quantity, unit, pricePaise, expiresAt, mutationId | offerId/status; buyer, not seller |
| transitionOffer | offerId, action, expectedVersion, optional counterTerms, mutationId | offer/trade IDs and status; party and atomic capacity |
| requestContact | targetUid, listingId optional, channel | consented contact or request pending; never expose by default |
| openChat | targetUid, contextId, mutationId | chatId; block checks, participants |
| sendMessage | chatId, text or mediaPath, mutationId | messageId, timestamp; participant, block/spam checks |
| updatePrice | shopId, skuId, pricePaise, stockStatus, expectedVersion, mutationId | priceId, updatedAt; verified owner; history append |
| nearbyShops | skuId, coarseGeo or district, radiusKm, sort, cursor | prices with distance nullable, stale, source, nextCursor |
| getWeather | districtCode | cached/updated forecast, provider, fetchedAt, validUntil |
| getMandiPrices | cropId, district/marketId, dateRange, cursor | normalized price series, source and timestamp |
| submitPestReport | cropId, region, observedAt, description, mediaPaths, mutationId | reportId/pending; authenticated |
| submitServiceRequest | type, fields, mutationId | requestId/status; owner |
| respondServiceRequest | requestId, action, quantity, mutationId | membership status; parties |
| askThulir | conversationId optional, question, locale, historyOptIn | answer, sources[], safetyStatus, generatedAt; auth/rate limit; server-only Gemini |
| submitVerification | requestedRole, minimal evidence reference, mutationId | requestId/status; own; reject sensitive ID uploads MVP |
| submitReport | targetType/id, reasonCode, text, mutationId | reportId/status; authenticated |
| adminReview | requestId, decision, reason, expectedVersion, mutationId | status, auditId; reviewer claim |
| adminPublishScheme | scheme draft, sourceUrl, sourceCheckedAt, expectedVersion, mutationId | schemeId/version; scheme-editor claim & validation |
| adminModerate | targetType/id, action, reason, expectedVersion, mutationId | status, auditId; moderation claim |
| deleteAccountRequest | reauth proof via recent token, confirm, mutationId | queued request/status; own account |
## Direct Firestore operations
Only explicitly permitted by rules: own safe preferences, bookmarks/checklists, private farm/finance data with owner immutable and validated fields; public published queries and paginated feeds where read rule permits; server-only mutations for privileged transitions, roles, badges, verification, audit, notifications, external provider ingestion. Never write arbitrary paths or user-supplied collection names.
## Offline/error
Outbox only for safe owner mutations and draft publishing; offers/verification/admin operations require online authoritative commit. Every server mutation idempotency key mapped to actor+operation+result, bounded retention. For conflict return latest permitted version and preserve local draft. External adapters use source health and cached freshness; absent config shows unconfigured state, not mock masquerading as live.
