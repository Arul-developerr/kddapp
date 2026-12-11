# Firestore and local persistence
Proposed logical schema; types and constraints are normative for development, not a deployed database. Document IDs are opaque UUID or Firebase UID. Use server timestamps UTC, display Asia/Kolkata, ISO dates for local date-only fields, ISO currency INR, integer paise for all amounts, positive quantities with canonical units (kg, quintal, bag, litre, acre, hour). Store translations as {ta,en}, require at least source-language text and fallback label. Common fields createdAt, updatedAt, version:int, isDemo:boolean; never trust client-supplied ownership or role. Every write validates field whitelist, type/bounds, and access.
## Collections
| Path | Fields / relationships | Access |
|---|---|---|
| users/{uid} | displayName, phone (private), role enum farmer/mentor/buyer/shop, locale, districtCode, villageCode, interests[], coarseGeo, consent flags, onboardingStep, status | owner read/write safe fields; role transitions through server |
| publicProfiles/{uid} | displayName, role, district, expertise[], verifiedBadge, avatarAsset, contactVisible | authenticated read; owner safe edits, server badge only |
| users/{uid}/preferences/main | locale, notifications map, contactConsent, voiceConsent, offlineMode, historyOptIn | owner |
| farms/{farmId} | ownerUid, name, acres decimal, tenure, irrigation, cropIds[], districtCode, coarseGeo | owner |
| farms/{id}/seasons/{seasonId} | cropId, sowingDate, harvestEstimate, areaAcres, state | farm owner |
| farms/{id}/activities/{activityId} | seasonId, title, kind, dateLocal, done, notes, reminderAt | farm owner |
| schemes/{id} | localized name/summary/benefits, authority, categories[], states[], cropIds[], mandatoryRules[], optionalRules[], documentKeys[], deadlineAt nullable, sourceUrl, sourceCheckedAt, publishedAt, status draft/published/archived, rulesVersion | published authenticated read; verified admin server write |
| users/{uid}/savedSchemes/{schemeId} | savedAt, schemeVersion | owner |
| users/{uid}/checklists/{schemeId} | schemeVersion, readiness map of boolean, updatedAt | owner; no Aadhaar/bank bytes or numbers |
| users/{uid}/applications/{id} | schemeId, personalStatus, notes, dateLocal, checklistId | owner; not official agency status |
| products/{skuId} | cropId/category, normalizedName, brand, variety, packQuantity, packUnit, localized names | authenticated read; curated admin write |
| shops/{id} | ownerUid, name, geoHash, coarseGeo, district, hours, contactConsent, verificationStatus | public approved read; owner safe write, admin verifies |
| prices/{shopId_skuId} | shopId, skuId, amountPaise, stockStatus, packQuantity, updatedAt, source | authenticated read; verified shop owner submit via server |
| prices/{id}/history/{id} | pricePaise, stockStatus, recordedAt, source, previousVersion | authenticated read, server append only |
| listings/{id} | sellerUid, type produce/seed/cattle/equipment, title, cropId, quantity, unit, pricePaise, pricingBasis, coarseGeo, district, photoPaths[], typeDetails, status draft/active/paused/sold/hidden, contactConsent | active approved read; owner writes via validation; admin hides |
| offers/{id} | listingId, buyerUid, sellerUid, quantity/unit, pricePaise, status pending/countered/accepted/rejected/withdrawn/expired, parentOfferId, expiresAt | parties only; server transition |
| trades/{id} | listingId, acceptedOfferId, buyerUid, sellerUid, amountPaise, quantity, agreedAt, status agreed/cancelled/closed | parties; server create exactly once; no payment status |
| users/{uid}/savedListings/{id} | listingId, savedAt | owner |
| groups/{id} | name, cropId, language, status | authenticated read |
| groups/{id}/members/{uid} | member role, joinedAt | own membership/server moderation |
| posts/{id} | authorUid, groupId, title, body, mediaPaths[], status, createdAt | members/published read; owner edit; moderation |
| posts/{id}/answers/{id} | authorUid, text, helpfulCount, status | as parent; authenticated member create |
| posts/{id}/answers/{id}/votes/{uid} | createdAt | own vote; aggregate server |
| chats/{id} | participantUids[2], lastMessagePreview, lastAt, status | participants only; server creates |
| chats/{id}/messages/{id} | senderUid, text/mediaPath, clientMutationId, serverCreatedAt, deliveryState | participants; validate membership, block and type |
| users/{uid}/blocks/{blockedUid} | createdAt | owner; server checks both directions |
| reviews/{id} | authorUid, subjectUid, tradeId, rating 1–5, comment, status | approved read; only trade participant review once |
| weatherSnapshots/{id} | districtCode, provider, observedAt, validUntil, forecast[], sourceUrl | read; server ingest |
| weatherAlerts/{id} | region, severity, sourceUrl, effectiveAt, expiresAt, localized text | read; approved ingest |
| cropGuides/{id} | cropId, region, version, translated stages, sourceUrl, verifiedAt | published read; admin writes |
| soilRecords/{id} | ownerUid, farmId, sampleDate, pH, nutrient values+units, sourceLab optional | owner |
| pestObservations/{id} | ownerUid, cropId, region, symptom, mediaPaths, observedAt, reviewStatus | approved public coarse summary; private submission, reviewer |
| mandiPrices/{id} | cropId, marketId, districtCode, dateLocal, min/max/modalPaise, canonicalUnit, sourceUrl, fetchedAt | read; server ingest |
| transactions/{id} | ownerUid, farmId, seasonId, kind income/expense, category, amountPaise, dateLocal, note, optional tradeId | owner private; tradeId prevents duplicated imports |
| serviceRequests/{id} | ownerUid, type rental/labour/transport/group_buying, title, region, start/end, quantity/unit, status, terms | approved summary read; owner edit |
| serviceRequests/{id}/members/{uid} | requested quantity, status requested/accepted/withdrawn, joinedAt | parties only; server |
| officers/{id} | official name/office, district, public phone, sourceUrl, verifiedAt | authenticated read; curated admin |
| aiConversations/{id} | ownerUid, title, historyConsent, createdAt | owner only; server |
| aiConversations/{id}/messages/{id} | role user/assistant, text, sources[], safetyStatus, generatedAt | owner read, server write |
| users/{uid}/savedAnswers/{id} | conversationId, answerId, snapshot, sources[], savedAt | owner |
| users/{uid}/notifications/{id} | type, targetRoute, targetId, localized message, readAt, createdAt | owner read/mark read; server creates |
| users/{uid}/devices/{id} | fcmToken, platform, updatedAt, permission | owner/server; never expose tokens |
| verificationRequests/{id} | uid, roleRequested, minimal evidenceRef, status, reasonCode, reviewerUid, reviewedAt | requester read/submit; admin decision |
| reports/{id} | reporterUid, targetType, targetId, reason, description, status, reviewerUid, resolution | reporter reads own limited status; admin review |
| auditLogs/{id} | actorUid, action, targetType/id, reason, requestId, timestamp, redacted diff | restricted server append, admin read |
| adminStats/{period} | aggregate counts, generatedAt, definitions/version | authorized admin read; server generated |
| supportRequests/{id} | ownerUid, category, text, status, createdAt | owner and authorized support |
| helpArticles/{id} | localized content, published, reviewedAt | read; admin edit |
## Type-specific listing details
Produce: quality, harvestDate, expected quantity and unit. Seed: crop/variety, pack size, seller-claimed duration/yield, provenance. Cattle: breed, ageMonths, milkYieldLPerDay, seller-claimed health status (not health certification). Equipment: type, rateBasis hour/day, availability, usage notes. Validate exactly one allowed payload keyed by type.
## Indexes and query shapes
schemes(status,deadlineAt); schemes(status,authority,deadlineAt); listings(status,type,district,createdAt DESC); listings(sellerUid,status,updatedAt DESC); prices(skuId,amountPaise); shops(district,verificationStatus,geoHash); offers(buyerUid,status,updatedAt DESC) and sellerUid equivalent; posts(groupId,status,createdAt DESC); chats(participantUids ARRAY_CONTAINS,lastAt DESC); transactions(ownerUid,dateLocal DESC); transactions(ownerUid,farmId,dateLocal DESC); mandiPrices(cropId,marketId,dateLocal DESC); reports(status,createdAt); verificationRequests(status,createdAt). Define actual index JSON from tested queries; do not expose unbounded query; paginate 20–30 results, enforce geographic/outdated filtering server-side where necessary. Firestore rules are not filters: clients must query only permitted document sets.
## Offline Room
Entities: cached_scheme(id, payload, version, sourceCheckedAt, expiresAt); cached_guide; saved_listing_summary; listing_draft(localId, payload, photos, ownerUid, revision); activity_draft; outbox(mutationId unique, ownerUid, entity, payload, baseVersion, attempts, state, nextRetryAt); sync_meta(userId, collection, lastSyncAt). Use account-scoped partition, wipe private cache on sign-out, no OTP/keys stored. Firestore persistent caching must not compete with explicit outbox: one authoritative write pathway per entity. Version conflict returns latest + draft, user can resolve sensitive edits. Retry with exponential backoff, server idempotency key; no silent overwrites of offer/verification/admin states.
