# 103 Screen Functional Specifications

Every screen has independent acceptance, a stable route ID and approved PNG. Routes listed by numeric screen ID; modal sheets are sub-states, not extra page count. Detail routes require validated document IDs. Use nav stack with contextual Back, not numeric previous page. All routes share loading/empty/error/retry, offline stale states where applicable, accessible semantics, Tamil and English, and role/ownership validation.



## 001 — Splash screen (Onboarding & Authentication)

**Route:** screen/001  |  **Reference:** `screens/001-splash-screen.png`  |  **Layout:** splash

**Goal:** Rooted in agriculture. Growing with technology.

**Required content:** துளிர் — THULIR; A better season starts here. — Learn · Buy · Grow · Sell

**Primary CTA:** Get started  |  **Data:** Local session, locale

**Interactions and navigation:** Resolve startup session; route first launch to 2, incomplete profile to 6–9, signed-in to 10; retry offline boot

**Acceptance:** Never strand on splash; persisted session and locale respected



## 002 — Language selection (Onboarding & Authentication)

**Route:** screen/002  |  **Reference:** `screens/002-language-selection.png`  |  **Layout:** choice

**Goal:** Choose the language you feel at home in.

**Required content:** தமிழ் — Tamil; English — English

**Primary CTA:** Continue  |  **Data:** preferences.locale

**Interactions and navigation:** Select Tamil/English; persist local choice; continue 3

**Acceptance:** Selected option announced; locale survives restart



## 003 — Welcome screen (Onboarding & Authentication)

**Route:** screen/003  |  **Reference:** `screens/003-welcome-screen.png`  |  **Layout:** welcome

**Goal:** Every seed holds a future.

**Required content:** Find support — Discover schemes tailored to your farm; Grow together — Learn from local farmers; Trade with confidence — Find buyers and compare prices

**Primary CTA:** Start your journey  |  **Data:** Static local content

**Interactions and navigation:** Explain core features; CTA 4; retain language switch

**Acceptance:** Illustrations decorative; CTA opens login



## 004 — Phone number login (Onboarding & Authentication)

**Route:** screen/004  |  **Reference:** `screens/004-phone-number-login.png`  |  **Layout:** form

**Goal:** Sign in with your mobile number.

**Required content:** Mobile number — +91 98765 43210; Privacy — Your number will not be shared without consent.

**Primary CTA:** Send OTP  |  **Data:** Auth phone

**Interactions and navigation:** Validate Indian mobile or E.164, obtain consent, send OTP; go 5

**Acceptance:** Invalid number and rate limit handled; no real SMS in demo



## 005 — OTP verification (Onboarding & Authentication)

**Route:** screen/005  |  **Reference:** `screens/005-otp-verification.png`  |  **Layout:** otp

**Goal:** Enter the six-digit code sent to your phone.

**Required content:** Mobile number — +91 ••••• 43210; Resend code — Available in 00:24

**Primary CTA:** Verify number  |  **Data:** Auth verification session

**Interactions and navigation:** Verify six digits, resend after cooldown; success 6 or 10

**Acceptance:** Wrong/expired code recoverable; duplicate requests blocked



## 006 — Role selection (Onboarding & Authentication)

**Route:** screen/006  |  **Reference:** `screens/006-role-selection.png`  |  **Layout:** choice

**Goal:** How will you use Thulir?

**Required content:** Farmer — Grow, buy and sell; Mentor — Share farming knowledge; Buyer / trader — Source local produce; Shop owner — Update prices and stock

**Primary CTA:** Continue  |  **Data:** users/{uid}.role

**Interactions and navigation:** Choose farmer/mentor/buyer/shop; never admin; go 7

**Acceptance:** Role persisted; admin cannot self-assign



## 007 — Location setup (Onboarding & Authentication)

**Route:** screen/007  |  **Reference:** `screens/007-location-setup.png`  |  **Layout:** form

**Goal:** Find services close to your farm.

**Required content:** State — Tamil Nadu; District — Krishnagiri; Village — Bargur; Location permission — Use GPS or enter manually

**Primary CTA:** Save location  |  **Data:** users/{uid}.location

**Interactions and navigation:** Manual district/village or optional GPS; deny permission fallback; farmer 8, others 10/93

**Acceptance:** Location permission optional; coarse location saved



## 008 — Farm profile setup (Onboarding & Authentication)

**Route:** screen/008  |  **Reference:** `screens/008-farm-profile-setup.png`  |  **Layout:** form

**Goal:** Tell us about your land. You can edit this later.

**Required content:** Farm name — Green Valley Farm; Land size (acres) — 2.5; Land access — Owned; Irrigation — Borewell / drip

**Primary CTA:** Continue  |  **Data:** farms

**Interactions and navigation:** Validate name, acres, access, irrigation; create draft; go 9

**Acceptance:** Positive acreage; save exactly once



## 009 — Crop selection (Onboarding & Authentication)

**Route:** screen/009  |  **Reference:** `screens/009-crop-selection.png`  |  **Layout:** choice

**Goal:** Choose the crops you grow or want to learn about.

**Required content:** Paddy — Rice; Tomato — Vegetable; Banana — Fruit; Coconut — Plantation; Groundnut — Oilseed; Sugarcane — Field crop

**Primary CTA:** Finish setup  |  **Data:** farms.crops, users.interests

**Interactions and navigation:** Multi-select crops; finish onboarding -> 10

**Acceptance:** At least one or skip with transparent default; restore draft



## 010 — Home dashboard (Home & Discovery)

**Route:** screen/010  |  **Reference:** `screens/010-home-dashboard.png`  |  **Layout:** home

**Goal:** Vanakkam, Arulselvan.

**Required content:** 29°C — Partly cloudy · Bargur; Schemes — Find government support; Price compare — Save on farm inputs; Marketplace — Buy and sell; My Farm — Plan your season; Mandi prices — Compare selling rates; Farm services — Find local support

**Primary CTA:** Explore all services  |  **Data:** briefs, farms, notifications, weather

**Interactions and navigation:** Service tiles -> 15/38/23/53/66/75; top search 11, alerts 12; CTA 13

**Acceptance:** Dashboard personalizes; partial data failure does not block tiles



## 011 — Global search (Home & Discovery)

**Route:** screen/011  |  **Reference:** `screens/011-global-search.png`  |  **Layout:** search

**Goal:** Find anything on Thulir.

**Required content:** Paddy seed — Recent search; Crop insurance — Popular; Drip irrigation — Schemes; Tomato price — Mandi; Tractor rental — Farm services

**Primary CTA:** Search  |  **Data:** Search public catalog

**Interactions and navigation:** Text/voice query, debounce, recent/history; results deep-link to relevant detail

**Acceptance:** No results and clear query work; search honors access



## 012 — Notifications (Home & Discovery)

**Route:** screen/012  |  **Reference:** `screens/012-notifications.png`  |  **Layout:** feed

**Goal:** Updates that matter to your farm.

**Required content:** Scheme reminder — Review your saved application checklist · Today; Price updated — Paddy seed prices changed · 2 hours ago; New answer — A mentor replied to your question · Yesterday; Offline sync — Your draft is saved locally

**Primary CTA:** Mark all as read  |  **Data:** notifications

**Interactions and navigation:** Open notification target; mark read/all, update unread badge

**Acceptance:** Opening unavailable target shows safe fallback



## 013 — All services (Home & Discovery)

**Route:** screen/013  |  **Reference:** `screens/013-all-services.png`  |  **Layout:** grid

**Goal:** Everything you need, in one place.

**Required content:** Government schemes — landmark; Price comparison — scale; Market — store; My Farm — sprout; Weather — cloud; Mandi — chart; Finance — wallet; Community — people; Farm services — tractor; Thulir AI — sparkle

**Primary CTA:** Back to home  |  **Data:** Module route registry

**Interactions and navigation:** Open each service; weather 60, finance 70, AI 81, community 44; home 10

**Acceptance:** Every tile routes correctly



## 014 — Daily briefing (Home & Discovery)

**Route:** screen/014  |  **Reference:** `screens/014-daily-briefing.png`  |  **Layout:** brief

**Goal:** A little planning goes a long way.

**Required content:** Weather outlook — Check the forecast before planning field work; My Farm — Paddy field inspection; Government schemes — 2 saved schemes to review; Market watch — Check local tomato offers

**Primary CTA:** Open my farm  |  **Data:** Daily brief aggregation

**Interactions and navigation:** Open relevant sources and planned activities; CTA 53

**Acceptance:** Stale/weather flags and empty briefing state



## 015 — Scheme discovery (Government Schemes)

**Route:** screen/015  |  **Reference:** `screens/015-scheme-discovery.png`  |  **Layout:** schemes

**Goal:** Tamil Nadu & central support for your farm.

**Required content:** Paddy cultivation support — State · Review deadline; Crop insurance (PMFBY) — Central · Check season; Micro-irrigation subsidy — State · Check requirements; PM-KISAN — Central · Verify registration; Kisan Credit Card — Credit support · Check bank terms

**Primary CTA:** Check my eligibility  |  **Data:** schemes, savedSchemes

**Interactions and navigation:** Sort closest valid deadline; category chips, save/detail 17, filters 16, eligibility 18

**Acceptance:** No fabricated deadlines; filters affect list



## 016 — Scheme filters (Government Schemes)

**Route:** screen/016  |  **Reference:** `screens/016-scheme-filters.png`  |  **Layout:** filters

**Goal:** Narrow the list to what matters.

**Required content:** Scheme level — All · Tamil Nadu · Central; Benefit type — Subsidy · Insurance · Credit; Crop — Paddy · All crops; Land size — All · Small & marginal; Sort by — Closest deadline first

**Primary CTA:** Show matching schemes  |  **Data:** Scheme filter state

**Interactions and navigation:** Apply filters and sort; clear; return 15 retaining selection

**Acceptance:** Empty result and reset supported



## 017 — Scheme details (Government Schemes)

**Route:** screen/017  |  **Reference:** `screens/017-scheme-details.png`  |  **Layout:** detail

**Goal:** Micro-irrigation support

**Required content:** Government support — Drip and sprinkler irrigation; Who may qualify — Land and crop requirements vary by scheme; Documents — Land records, ID, farm details; Source — Verify current terms on the official department portal

**Primary CTA:** Check eligibility  |  **Data:** schemes/{id}

**Interactions and navigation:** Show benefits, rules, docs, source/verified date; save; 18/20

**Acceptance:** Missing or expired source visibly marked; external official link



## 018 — Eligibility questionnaire (Government Schemes)

**Route:** screen/018  |  **Reference:** `screens/018-eligibility-questionnaire.png`  |  **Layout:** form

**Goal:** Answer a few questions to find relevant schemes.

**Required content:** State — Tamil Nadu; District — Krishnagiri; Land size (acres) — 2.5; Ownership — Owned; Crop — Paddy

**Primary CTA:** Find matches  |  **Data:** farms, eligibility inputs

**Interactions and navigation:** Pre-fill optional profile; edit land/crop/category/tenure; evaluate ->19

**Acceptance:** Unknown values not treated as matches



## 019 — Eligibility results (Government Schemes)

**Route:** screen/019  |  **Reference:** `screens/019-eligibility-results.png`  |  **Layout:** results

**Goal:** Your profile matches these sample rules.

**Required content:** Micro-irrigation support — Potential match · Land size matches; Paddy cultivation support — Potential match · Crop matches; Crop insurance — Needs review · Verify season and district; KCC — Needs review · Bank assessment required

**Primary CTA:** View document checklist  |  **Data:** Eligibility evaluation

**Interactions and navigation:** Group potential/partial/not matched with reasons; open 17/20

**Acceptance:** Never promise approval; versioned rules



## 020 — Document checklist (Government Schemes)

**Route:** screen/020  |  **Reference:** `screens/020-document-checklist.png`  |  **Layout:** check

**Goal:** Prepare your documents before applying.

**Required content:** Land ownership record — Ready; Farmer identification — Ready; Bank passbook — Needed; Crop and land details — Needed

**Primary CTA:** Save checklist  |  **Data:** users/{uid}/checklists

**Interactions and navigation:** Toggle readiness only; save offline and sync; 22

**Acceptance:** No sensitive document upload; checklist persists



## 021 — Saved schemes (Government Schemes)

**Route:** screen/021  |  **Reference:** `screens/021-saved-schemes.png`  |  **Layout:** list

**Goal:** Keep your opportunities close.

**Required content:** Micro-irrigation support — 2 of 4 documents ready; Crop insurance — Season information needed; PM-KISAN — Review official registration status

**Primary CTA:** Discover more schemes  |  **Data:** users/{uid}/savedSchemes

**Interactions and navigation:** Open 17; unsave with undo; browse 15

**Acceptance:** Empty state links 15; per-user access



## 022 — Personal application tracker (Government Schemes)

**Route:** screen/022  |  **Reference:** `screens/022-personal-application-tracker.png`  |  **Layout:** timeline

**Goal:** Track your own application progress.

**Required content:** Shortlisted — 11 Dec · Completed; Documents prepared — 12 Dec · In progress; Submitted to department — Not yet recorded; Official decision — Not yet recorded

**Primary CTA:** Update my progress  |  **Data:** users/{uid}/applications

**Interactions and navigation:** Personal progress update; manual date/status, open checklist 20

**Acceptance:** Never imply agency status; timestamps retained



## 023 — Marketplace home (Marketplace)

**Route:** screen/023  |  **Reference:** `screens/023-marketplace-home.png`  |  **Layout:** market

**Goal:** From your field to a fair deal.

**Required content:** Produce — Fresh local harvest; Seeds — Quality varieties; Cattle — Healthy livestock; Equipment — Rent or buy machinery; Tomatoes — ₹32 / kg · Bargur; Paddy — ₹2,250 / quintal · Krishnagiri

**Primary CTA:** Create a listing  |  **Data:** listings

**Interactions and navigation:** Category tiles ->24–27; saved 36; own 34; create 32

**Acceptance:** Category and listings filter; no unverified contact leak



## 024 — Produce listings (Marketplace)

**Route:** screen/024  |  **Reference:** `screens/024-produce-listings.png`  |  **Layout:** catalog

**Goal:** Fresh from local farms.

**Required content:** Tomatoes — ₹32 / kg · 80 kg · Bargur; Paddy — ₹2,250 / quintal · 12 q · Hosur; Bananas — ₹28 / kg · 120 kg · Denkanikottai; Groundnuts — ₹61 / kg · 50 kg · Krishnagiri

**Primary CTA:** Filter produce  |  **Data:** listings[type=produce]

**Interactions and navigation:** Search crop/quantity/location/price; filter; open 28

**Acceptance:** Pagination and stale availability



## 025 — Seed listings (Marketplace)

**Route:** screen/025  |  **Reference:** `screens/025-seed-listings.png`  |  **Layout:** catalog

**Goal:** Find the right variety for your field.

**Required content:** Paddy CO 51 — ₹85 / kg · 110 days; Groundnut TMV 7 — ₹118 / kg · 100 days; Tomato hybrid — ₹340 / packet · 10 g; Maize seed — ₹220 / kg · 4 kg pack

**Primary CTA:** Compare seed varieties  |  **Data:** listings[type=seed]

**Interactions and navigation:** Filter crop/variety/duration; detail 29; compare local selections

**Acceptance:** Comparable unit/labeled variety; no yield guarantee



## 026 — Cattle listings (Marketplace)

**Route:** screen/026  |  **Reference:** `screens/026-cattle-listings.png`  |  **Layout:** catalog

**Goal:** Discover livestock from local sellers.

**Required content:** Jersey cross cow — ₹54,000 · 4 years · 8 L/day reported; Gir cow — ₹72,000 · 5 years; Heifer — ₹35,000 · 18 months; Calf — ₹18,000 · 8 months

**Primary CTA:** Filter livestock  |  **Data:** listings[type=cattle]

**Interactions and navigation:** Filter breed/age/price; open 30

**Acceptance:** Health claim identified as seller-provided



## 027 — Equipment listings (Marketplace)

**Route:** screen/027  |  **Reference:** `screens/027-equipment-listings.png`  |  **Layout:** catalog

**Goal:** Find the machine you need.

**Required content:** 45 HP tractor — ₹850 / hour · 4 km; Power tiller — ₹1,200 / day · 7 km; Sprayer — ₹350 / day · 3 km; Harvest machine — Contact for quote · 12 km

**Primary CTA:** Filter equipment  |  **Data:** listings[type=equipment]

**Interactions and navigation:** Filter type/rate/availability; open 31

**Acceptance:** Rate basis shown; unavailable state



## 028 — Produce details (Marketplace)

**Route:** screen/028  |  **Reference:** `screens/028-produce-details.png`  |  **Layout:** product

**Goal:** Fresh farm tomatoes

**Required content:** ₹32 / kg — 80 kg available; Harvest date — 10 Dec · Grade A (seller reported); Location — Bargur · 4 km; Seller — Muthu · Verification pending; Safety — Inspect produce before paying.

**Primary CTA:** Contact seller  |  **Data:** listings/{id}, offers

**Interactions and navigation:** View quantity/unit/quality; request contact or chat 52; make offer 35

**Acceptance:** Unavailable listing disallows new offer



## 029 — Seed details (Marketplace)

**Route:** screen/029  |  **Reference:** `screens/029-seed-details.png`  |  **Layout:** product

**Goal:** Paddy CO 51

**Required content:** ₹85 / kg — 25 kg pack · Seller reported; Variety duration — Approx. 110 days; Seller — Green Agro Seeds; Stock — Confirm availability; Safety — Check certification and suitability locally.

**Primary CTA:** Ask seed supplier  |  **Data:** listings/{id}

**Interactions and navigation:** View variety, provenance, unit; contact 52/37

**Acceptance:** Seller-claimed germination/yield not guaranteed



## 030 — Cattle details (Marketplace)

**Route:** screen/030  |  **Reference:** `screens/030-cattle-details.png`  |  **Layout:** product

**Goal:** Jersey cross cow

**Required content:** ₹54,000 — Negotiable · Seller reported; Age / milk yield — 4 years · 8 L/day reported; Health record — Not provided; Location — Krishnagiri; Safety — Arrange veterinary inspection before purchase.

**Primary CTA:** Chat with seller  |  **Data:** listings/{id}

**Interactions and navigation:** Show images/breed age milk/health claims; chat 52

**Acceptance:** No sensitive owner details without consent



## 031 — Equipment details (Marketplace)

**Route:** screen/031  |  **Reference:** `screens/031-equipment-details.png`  |  **Layout:** product

**Goal:** 45 HP tractor

**Required content:** ₹850 / hour — Operator included (seller reported); Availability — Weekdays · Confirm date; Location — Bargur · 4 km; Owner — Ravi; Safety — Confirm rates, operator and travel charges.

**Primary CTA:** Request availability  |  **Data:** listings/{id}

**Interactions and navigation:** Equipment specs/rate availability; request through chat 52 or 76

**Acceptance:** Validate date and rate unit



## 032 — Create listing (Marketplace)

**Route:** screen/032  |  **Reference:** `screens/032-create-listing.png`  |  **Layout:** form

**Goal:** Tell buyers what you are offering.

**Required content:** Category — Produce; Crop name — Tomato; Quantity (kg) — 80; Price (₹ / kg) — 32; Pickup location — Bargur; Photos — Add up to 5 clear photos

**Primary CTA:** Preview listing  |  **Data:** listingDrafts, uploads

**Interactions and navigation:** Type-specific form, image picker, price/quantity/unit; local save; preview 33

**Acceptance:** Offline draft survives restart; invalid media rejected



## 033 — Listing preview (Marketplace)

**Route:** screen/033  |  **Reference:** `screens/033-listing-preview.png`  |  **Layout:** product

**Goal:** Check before you publish.

**Required content:** Fresh tomatoes — ₹32 / kg · 80 kg; Pickup — Bargur; Photos — 1 photo attached; Contact preference — In-app chat only; Visibility — Nearby buyers

**Primary CTA:** Publish listing  |  **Data:** listingDrafts

**Interactions and navigation:** Review exact payload; edit 32; publish via backend ->34

**Acceptance:** Idempotent publish; no duplicate listing



## 034 — My listings (Marketplace)

**Route:** screen/034  |  **Reference:** `screens/034-my-listings.png`  |  **Layout:** list

**Goal:** Manage what you have posted.

**Required content:** Tomatoes — Published · 3 enquiries; Paddy — Draft · Not published; Banana — Sold · Archived

**Primary CTA:** Create another listing  |  **Data:** listings owner query

**Interactions and navigation:** Edit 32, pause/mark sold, delete confirmation; view offers 35

**Acceptance:** Only owner changes; status visible



## 035 — Buyer offers (Marketplace)

**Route:** screen/035  |  **Reference:** `screens/035-buyer-offers.png`  |  **Layout:** offers

**Goal:** Compare offers before accepting.

**Required content:** Local retailer — ₹33 / kg · 80 kg · Pickup offered; Hosur wholesaler — ₹35 / kg · 80 kg · Delivery required; Neighbourhood buyer — ₹31 / kg · 40 kg · Pickup

**Primary CTA:** Compare net revenue  |  **Data:** offers, trades

**Interactions and navigation:** Accept/reject/counter with transaction-safe transitions; 69 compare

**Acceptance:** Only authorized party can act; no payment claim



## 036 — Saved listings (Marketplace)

**Route:** screen/036  |  **Reference:** `screens/036-saved-listings.png`  |  **Layout:** list

**Goal:** Your shortlist for later.

**Required content:** Paddy CO 51 — ₹85 / kg · Seed supplier; 45 HP tractor — ₹850 / hour · Equipment; Jersey cross cow — ₹54,000 · Livestock

**Primary CTA:** Browse marketplace  |  **Data:** users/{uid}/savedListings

**Interactions and navigation:** Open detail by type; unsave, browse 23

**Acceptance:** Removed/unavailable item handled



## 037 — Seller profile (Marketplace)

**Route:** screen/037  |  **Reference:** `screens/037-seller-profile.png`  |  **Layout:** profile

**Goal:** Muthu · Bargur farmer

**Required content:** Verification — Pending review; Member since — November 2026; Listings — 3 active · 2 archived; Contact — Consent required; Report profile — Report suspicious activity

**Primary CTA:** Message seller  |  **Data:** publicProfiles,reviews

**Interactions and navigation:** Show badge, consented contact, verified review; chat 52, report/block

**Acceptance:** Private profile fields absent



## 038 — Price comparison home (Price Comparison)

**Route:** screen/038  |  **Reference:** `screens/038-price-comparison-home.png`  |  **Layout:** hero

**Goal:** Same product. Better value.

**Required content:** Paddy seed CO 51 — Compare per kg; Organic neem oil — Compare 1 L packs; Urea (46% N) — Compare 45 kg packs; Recently viewed — Seed pack prices · 3 shops

**Primary CTA:** Search products  |  **Data:** products, shops

**Interactions and navigation:** Search normalized catalog; popular queries ->39

**Acceptance:** Manual location fallback; clear search



## 039 — Product search results (Price Comparison)

**Route:** screen/039  |  **Reference:** `screens/039-product-search-results.png`  |  **Layout:** search

**Goal:** Find exact products and pack sizes.

**Required content:** Neem oil 1 L — 3 shops · From ₹410; Neem oil 500 ml — 2 shops · From ₹225; Paddy CO 51 25 kg — 3 shops · From ₹2,125; Paddy CO 51 5 kg — 2 shops · From ₹450

**Primary CTA:** Compare selected product  |  **Data:** products

**Interactions and navigation:** Select product/SKU and pack unit; open 40

**Acceptance:** Comparable units and no mixed pack sizes



## 040 — Shop comparison (Price Comparison)

**Route:** screen/040  |  **Reference:** `screens/040-shop-comparison.png`  |  **Layout:** compare

**Goal:** Neem oil · 1 L (illustrative)

**Required content:** Green Agro — ₹410 · 6 km · Updated today; Bargur Agro Centre — ₹425 · 2 km · Updated yesterday; Farm Supplies — ₹395 · 15 km · Price outdated

**Primary CTA:** Calculate true cost  |  **Data:** prices, shops

**Interactions and navigation:** Rank price/distance, filter radius, stale label; 41/42/43

**Acceptance:** Unknown distance not zero; price timestamp



## 041 — Product price history (Price Comparison)

**Route:** screen/041  |  **Reference:** `screens/041-product-price-history.png`  |  **Layout:** chart

**Goal:** Neem oil · 1 L

**Required content:** ₹410 — Latest sample price; ₹455 — 30-day high; ₹395 — 30-day low; Updates — Seller-reported · confirm before buying

**Primary CTA:** Compare nearby shops  |  **Data:** priceHistory

**Interactions and navigation:** Select date range, chart/table, compare 40

**Acceptance:** Missing data gaps, no invented trend



## 042 — Shop details (Price Comparison)

**Route:** screen/042  |  **Reference:** `screens/042-shop-details.png`  |  **Layout:** profile

**Goal:** Green Agro Centre

**Required content:** Location — Bargur · 6 km; Verification — Pending; Opening hours — Confirm with owner; Price updated — Today (demo); Products — Seeds · Fertilizer · Crop inputs

**Primary CTA:** Ask about stock  |  **Data:** shops, prices

**Interactions and navigation:** Display verified shop, stock timestamp; contact via 52/consented call

**Acceptance:** Permission and stale stock handled



## 043 — True cost calculator (Price Comparison)

**Route:** screen/043  |  **Reference:** `screens/043-true-cost-calculator.png`  |  **Layout:** calc

**Goal:** A lower shelf price is not always cheaper.

**Required content:** Product price — 410; Quantity — 2; Travel cost — 60; Other charges — 0

**Primary CTA:** Calculate total  |  **Data:** Calculator local

**Interactions and navigation:** Validate qty, price, travel, other cost; total and breakdown

**Acceptance:** Exact integer paise; zero/negative invalid where applicable



## 044 — Community feed (Community)

**Route:** screen/044  |  **Reference:** `screens/044-community-feed.png`  |  **Layout:** community

**Goal:** Good knowledge grows when shared.

**Required content:** Ravi · Paddy group — When should I start planning my nursery?; Meena · Tomato group — Sharing my field observation from this week.; Selvi · Banana group — Any recommendations for local seed suppliers?

**Primary CTA:** Ask a question  |  **Data:** posts, groups

**Interactions and navigation:** Feed sorted paginated; open 48, groups 45, create 47, report

**Acceptance:** Moderation and empty state



## 045 — Crop groups (Community)

**Route:** screen/045  |  **Reference:** `screens/045-crop-groups.png`  |  **Layout:** grid

**Goal:** Find farmers growing the same crop.

**Required content:** Paddy — 1.2k demo members; Tomato — 860 demo members; Banana — 530 demo members; Coconut — 420 demo members; Groundnut — 320 demo members; Sugarcane — 290 demo members

**Primary CTA:** Join a group  |  **Data:** groups,memberships

**Interactions and navigation:** Browse and join/leave; open 46

**Acceptance:** Join idempotent; membership persists



## 046 — Group details (Community)

**Route:** screen/046  |  **Reference:** `screens/046-group-details.png`  |  **Layout:** community

**Goal:** Paddy growers · Krishnagiri

**Required content:** Pinned guide — Discuss local practices and ask mentors; Ravi — How do you record nursery costs?; Muthu — Sharing photos of our field preparation; Meena — Looking for seed variety experiences

**Primary CTA:** Create post  |  **Data:** posts by group

**Interactions and navigation:** Filter posts; 47/48; leave group

**Acceptance:** Only membership-permitted write



## 047 — Create post (Community)

**Route:** screen/047  |  **Reference:** `screens/047-create-post.png`  |  **Layout:** form

**Goal:** Share a question or farming experience.

**Required content:** Crop group — Paddy; Post title — Nursery planning question; Description — Write your question or experience…; Photo — Optional; Privacy — Group members can see this post

**Primary CTA:** Post question  |  **Data:** postDrafts, posts

**Interactions and navigation:** Enter title/body/group/image; publish ->48

**Acceptance:** Retry preserves draft; sanitization



## 048 — Question details (Community)

**Route:** screen/048  |  **Reference:** `screens/048-question-details.png`  |  **Layout:** thread

**Goal:** How do I plan my paddy nursery?

**Required content:** Ravi · 2 hours ago — I am starting paddy this season. What should I ask my local agricultural officer?; Meena · Mentor — Start by confirming local variety and recommended sowing dates with your officer.; Muthu — Check seed certification and keep your cost records.

**Primary CTA:** Write an answer  |  **Data:** posts/{id}/answers

**Interactions and navigation:** Read and add answer; helpful toggle; report

**Acceptance:** One helpful vote per user; blocked user hidden



## 049 — Mentor discovery (Community)

**Route:** screen/049  |  **Reference:** `screens/049-mentor-discovery.png`  |  **Layout:** list

**Goal:** Find someone who knows your crop.

**Required content:** Meena · Paddy — 12 years experience · Krishnagiri; Selvi · Banana — 8 years experience · Hosur; Ravi · Tomato — 10 years experience · Bargur

**Primary CTA:** Filter mentors  |  **Data:** publicProfiles mentors

**Interactions and navigation:** Filter crop/language/district; 50

**Acceptance:** Verified badge authoritative



## 050 — Mentor profile (Community)

**Route:** screen/050  |  **Reference:** `screens/050-mentor-profile.png`  |  **Layout:** profile

**Goal:** Meena · Paddy mentor

**Required content:** Experience — 12 years (self-reported); Location — Krishnagiri; Crops — Paddy · Groundnut; Verification — Pending; Languages — Tamil · English

**Primary CTA:** Request guidance  |  **Data:** publicProfiles, reviews

**Interactions and navigation:** Mentor expertise, consented guidance request ->52

**Acceptance:** No implied professional credential except verified



## 051 — Messages (Community)

**Route:** screen/051  |  **Reference:** `screens/051-messages.png`  |  **Layout:** list

**Goal:** Your conversations.

**Required content:** Meena — I'll share the checklist · 10:42; Green Agro — Please confirm the pack size · Yesterday; Muthu — Is the harvest ready? · Yesterday

**Primary CTA:** Start conversation  |  **Data:** chats

**Interactions and navigation:** List participant-only conversations; open 52

**Acceptance:** Unread count, last message; blocked hidden



## 052 — Private chat (Community)

**Route:** screen/052  |  **Reference:** `screens/052-private-chat.png`  |  **Layout:** chat

**Goal:** Meena · Mentor

**Required content:** Them — Vanakkam! How can I help?; You — I am planning paddy this season.; Them — Let's start with your field size and local sowing window.; You — Thank you, I will check with the officer.

**Primary CTA:** Send message  |  **Data:** chats/{id}/messages

**Interactions and navigation:** Text/image, optimistic pending, retry, block/report

**Acceptance:** Participant access only; server timestamp and idempotency



## 053 — Farm overview (My Farm)

**Route:** screen/053  |  **Reference:** `screens/053-farm-overview.png`  |  **Layout:** farmdash

**Goal:** Green Valley Farm

**Required content:** 2.5 acres — Paddy · Season in progress; Field A — 1.5 acres · Nursery planning; Field B — 1 acre · Preparing land; Next activity — Confirm seed variety; Expenses — ₹8,450 recorded

**Primary CTA:** View crop calendar  |  **Data:** farms,seasons,activities

**Interactions and navigation:** Select farm; add 54, detail 55, calendar 56/planner 57

**Acceptance:** No farm welcome state; real season progress



## 054 — Add farm (My Farm)

**Route:** screen/054  |  **Reference:** `screens/054-add-farm.png`  |  **Layout:** form

**Goal:** Create a new farm workspace.

**Required content:** Farm name — Green Valley Farm; Area (acres) — 2.5; District — Krishnagiri; Crop — Paddy; Sowing date — Select date

**Primary CTA:** Add farm  |  **Data:** farms

**Interactions and navigation:** Validate and save additional farm ->53

**Acceptance:** Owner only; local draft



## 055 — Farm details (My Farm)

**Route:** screen/055  |  **Reference:** `screens/055-farm-details.png`  |  **Layout:** detail

**Goal:** Green Valley Farm

**Required content:** 2.5 acres — Paddy · Owned; Irrigation — Borewell / drip; Season — Samba (sample); Field A — 1.5 acres; Field B — 1 acre

**Primary CTA:** Edit farm details  |  **Data:** farms,seasons

**Interactions and navigation:** View/edit farm through 54 edit mode; open 56/59

**Acceptance:** Correct farm selected, ownership checked



## 056 — Crop calendar (My Farm)

**Route:** screen/056  |  **Reference:** `screens/056-crop-calendar.png`  |  **Layout:** timeline

**Goal:** Paddy cultivation plan

**Required content:** Land preparation — Week 1 · Completed; Nursery planning — Week 2 · In progress; Transplanting — Week 3 · Planned; Field monitoring — Weeks 4–12 · Planned; Harvest — Confirm local crop maturity

**Primary CTA:** Add activity  |  **Data:** cropGuides,activities

**Interactions and navigation:** Timeline by season; add 58; link 57/63

**Acceptance:** Dates adapt to planting date; guidance caveat



## 057 — Activity planner (My Farm)

**Route:** screen/057  |  **Reference:** `screens/057-activity-planner.png`  |  **Layout:** calendar

**Goal:** December 2026

**Required content:** 11 Dec — Field inspection; 13 Dec — Seed supplier call; 16 Dec — Record expenses; 19 Dec — Review scheme documents

**Primary CTA:** Add activity  |  **Data:** activities

**Interactions and navigation:** Calendar month, select day, view/edit activity 58

**Acceptance:** Time zone Asia/Kolkata; month boundary tests



## 058 — Add farm activity (My Farm)

**Route:** screen/058  |  **Reference:** `screens/058-add-farm-activity.png`  |  **Layout:** form

**Goal:** Keep a clear record of today's work.

**Required content:** Activity — Field inspection; Farm — Green Valley Farm; Date — 11 Dec 2026; Notes — Record observations; Reminder — Optional

**Primary CTA:** Save activity  |  **Data:** activities

**Interactions and navigation:** Title/type/date/status; save/edit/cancel ->57

**Acceptance:** Valid date; reminders consented



## 059 — Harvest planning (My Farm)

**Route:** screen/059  |  **Reference:** `screens/059-harvest-planning.png`  |  **Layout:** form

**Goal:** Plan your harvest and sales.

**Required content:** Crop — Paddy; Estimated quantity (quintals) — 20; Target harvest date — Select date; Buyer preference — Compare mandi and direct buyers; Storage — Confirm available space

**Primary CTA:** Compare selling options  |  **Data:** harvestPlan

**Interactions and navigation:** Estimate quantity, date, transport costs; 69

**Acceptance:** Clearly estimated; preserve units



## 060 — Weather dashboard (Weather & Advisory)

**Route:** screen/060  |  **Reference:** `screens/060-weather-dashboard.png`  |  **Layout:** weather

**Goal:** Bargur · Sample forecast

**Required content:** 29°C — Partly cloudy; Rain chance — 40% · Illustrative; Humidity — 68%; Wind — 11 km/h; Farm note — Confirm live local conditions before field work.

**Primary CTA:** View detailed forecast  |  **Data:** weatherSnapshots

**Interactions and navigation:** Current local forecast/cache; refresh; 61/62

**Acceptance:** Unavailable/stale timestamp; not safety guarantee



## 061 — Detailed forecast (Weather & Advisory)

**Route:** screen/061  |  **Reference:** `screens/061-detailed-forecast.png`  |  **Layout:** weather

**Goal:** 7-day outlook · Demo

**Required content:** Today — 29° / 22° · Cloudy; Sat — 28° / 21° · Rain; Sun — 30° / 22° · Sunny; Mon — 29° / 22° · Cloudy; Tue — 28° / 21° · Showers; Wed — 30° / 22° · Sunny; Thu — 31° / 23° · Sunny

**Primary CTA:** View alerts  |  **Data:** weatherSnapshots

**Interactions and navigation:** Hourly/daily forecast, rain probability, source; 62

**Acceptance:** Timezone/unit correct; no fabricated forecast



## 062 — Weather alerts (Weather & Advisory)

**Route:** screen/062  |  **Reference:** `screens/062-weather-alerts.png`  |  **Layout:** feed

**Goal:** Stay informed about local conditions.

**Required content:** Rain watch — Sample forecast indicates possible showers; Wind outlook — Check local wind before spraying; Heat outlook — Plan work with access to shade and water

**Primary CTA:** Manage alerts  |  **Data:** weatherAlerts, preferences

**Interactions and navigation:** Show severity/source/time; alert settings 89

**Acceptance:** Expired alerts removed or labeled



## 063 — Crop guide (Weather & Advisory)

**Route:** screen/063  |  **Reference:** `screens/063-crop-guide.png`  |  **Layout:** timeline

**Goal:** Paddy · Seasonal planning

**Required content:** Prepare land — Consult local soil and water guidance; Choose variety — Check season and certified seed; Establish crop — Follow local agricultural guidance; Monitor crop — Record observations and seek expert help; Harvest — Confirm maturity and market options

**Primary CTA:** Save guide offline  |  **Data:** cropGuides

**Interactions and navigation:** Timeline and region/crop; download offline 90

**Acceptance:** Source/date; downloaded copy available offline



## 064 — Soil health guide (Weather & Advisory)

**Route:** screen/064  |  **Reference:** `screens/064-soil-health-guide.png`  |  **Layout:** form

**Goal:** Record soil test values for expert discussion.

**Required content:** Soil pH — 6.8; Organic carbon (%) — 0.6; Nitrogen — Enter report value; Phosphorus — Enter report value; Potassium — Enter report value

**Primary CTA:** Save soil record  |  **Data:** soilRecords

**Interactions and navigation:** Validate pH/units and test date; save; show curated guide

**Acceptance:** No unsupported fertilizer dose; seek expert if uncertain



## 065 — Pest alerts (Weather & Advisory)

**Route:** screen/065  |  **Reference:** `screens/065-pest-alerts.png`  |  **Layout:** feed

**Goal:** Community reports need local confirmation.

**Required content:** Paddy · Krishnagiri — Leaf damage reported · Unverified; Tomato · Hosur — Pest observation · Unverified; What to do — Ask an agricultural officer before treatment

**Primary CTA:** Report observation  |  **Data:** pestObservations

**Interactions and navigation:** Display verified/reported status; submit observation via sheet

**Acceptance:** Report distinct from confirmed outbreak; moderation



## 066 — Mandi dashboard (Mandi & Finance)

**Route:** screen/066  |  **Reference:** `screens/066-mandi-dashboard.png`  |  **Layout:** mandi

**Goal:** Local market watch · Sample rates

**Required content:** Paddy — ₹2,250 / q · +2.1%; Tomato — ₹3,200 / q · −3.0%; Groundnut — ₹6,100 / q · +1.4%; Banana — ₹2,800 / q · No change

**Primary CTA:** View market comparison  |  **Data:** mandiPrices

**Interactions and navigation:** Filter crop/market/date; trends 67, compare 68

**Acceptance:** Price per standardized unit and source/date



## 067 — Crop price trends (Mandi & Finance)

**Route:** screen/067  |  **Reference:** `screens/067-crop-price-trends.png`  |  **Layout:** chart

**Goal:** Paddy · 30-day trend

**Required content:** ₹2,250 / q — Latest sample rate; ₹2,325 — High; ₹2,100 — Low; Source — Illustrative · not live market data

**Primary CTA:** Compare markets  |  **Data:** mandiPrices

**Interactions and navigation:** Chart and accessible table over dates; market comparison 68

**Acceptance:** Handle missing points no interpolation as real



## 068 — Market comparison (Mandi & Finance)

**Route:** screen/068  |  **Reference:** `screens/068-market-comparison.png`  |  **Layout:** compare

**Goal:** Paddy · sample nearby rates

**Required content:** Krishnagiri mandi — ₹2,250 / q · 8 km; Hosur market — ₹2,285 / q · 35 km; Bargur buyer — ₹2,230 / q · Pickup available

**Primary CTA:** Calculate net selling revenue  |  **Data:** mandiPrices, transport estimate

**Interactions and navigation:** Sort markets by price/distance; 69

**Acceptance:** Comparable quantity units; stale warning



## 069 — Smart selling calculator (Mandi & Finance)

**Route:** screen/069  |  **Reference:** `screens/069-smart-selling-calculator.png`  |  **Layout:** sell

**Goal:** Compare the money you actually receive.

**Required content:** Harvest quantity — 20 q; Mandi A — ₹2,250/q · ₹1,800 travel · ₹900 fee; Mandi B — ₹2,285/q · ₹3,000 travel · ₹914 fee; Direct buyer — ₹2,230/q · ₹500 travel · No fee

**Primary CTA:** Compare offers  |  **Data:** offers, calculator local

**Interactions and navigation:** Compare net proceeds = qty*price - selling costs; back 35/59/68

**Acceptance:** Integer paise, explicit assumptions; not profit



## 070 — Finance dashboard (Mandi & Finance)

**Route:** screen/070  |  **Reference:** `screens/070-finance-dashboard.png`  |  **Layout:** finance

**Goal:** Your season in numbers.

**Required content:** ₹24,850 — Net recorded income; ₹42,000 — Sales income; ₹17,150 — Expenses; Seeds — ₹4,200; Labour — ₹6,450; Other — ₹6,500

**Primary CTA:** Add transaction  |  **Data:** transactions

**Interactions and navigation:** Income, expense, net period; add chooser 71/72, report 73

**Acceptance:** Private data; period totals accurate



## 071 — Add expense (Mandi & Finance)

**Route:** screen/071  |  **Reference:** `screens/071-add-expense.png`  |  **Layout:** form

**Goal:** Record a farm expense.

**Required content:** Category — Seed; Amount (₹) — 1200; Crop — Paddy; Date — 11 Dec 2026; Note — Seed purchase

**Primary CTA:** Save expense  |  **Data:** transactions[type=expense]

**Interactions and navigation:** Validate amount/category/farm/date; save 70

**Acceptance:** Positive paise; edit/delete with confirm



## 072 — Add income (Mandi & Finance)

**Route:** screen/072  |  **Reference:** `screens/072-add-income.png`  |  **Layout:** form

**Goal:** Record your farm income.

**Required content:** Crop — Tomato; Amount (₹) — 2560; Quantity (kg) — 80; Date — 11 Dec 2026; Buyer — Local retailer

**Primary CTA:** Save income  |  **Data:** transactions[type=income]

**Interactions and navigation:** Validate amount/crop/farm/date; save 70

**Acceptance:** Separate trade record; no double counting



## 073 — Profit report (Mandi & Finance)

**Route:** screen/073  |  **Reference:** `screens/073-profit-report.png`  |  **Layout:** finance

**Goal:** Season summary · Sample records

**Required content:** ₹24,850 — Net recorded income; ₹42,000 — Income; ₹17,150 — Expenses; Paddy — ₹13,200 net; Tomato — ₹11,650 net

**Primary CTA:** Export summary  |  **Data:** transactions

**Interactions and navigation:** Period/crop filter, charts accessible table, export CSV/share local

**Acceptance:** Correct income minus expense; no cloud leakage



## 074 — Loan and insurance guide (Mandi & Finance)

**Route:** screen/074  |  **Reference:** `screens/074-loan-and-insurance-guide.png`  |  **Layout:** list

**Goal:** Understand your support options.

**Required content:** Kisan Credit Card — Ask bank about eligibility and current terms; Crop insurance — Check current crop and location coverage; Documents — Prepare records and identity proof; Safety — Verify official terms before applying

**Primary CTA:** Browse schemes  |  **Data:** schemes

**Interactions and navigation:** Curated loan/insurance guides; official source; 15

**Acceptance:** No lending approval or guaranteed terms



## 075 — Services directory (Farm Services)

**Route:** screen/075  |  **Reference:** `screens/075-services-directory.png`  |  **Layout:** grid

**Goal:** Find help close to your farm.

**Required content:** Equipment rental — Machinery near you; Labour finder — Local work teams; Transport sharing — Move your harvest; Group buying — Coordinate bulk orders; Soil testing — Find test centres; Agriculture officers — Official guidance

**Primary CTA:** Search services  |  **Data:** services

**Interactions and navigation:** Directory categories ->76–80; search/filter

**Acceptance:** Each tile opens correct module



## 076 — Equipment rental (Farm Services)

**Route:** screen/076  |  **Reference:** `screens/076-equipment-rental.png`  |  **Layout:** catalog

**Goal:** Book machinery for your work.

**Required content:** 45 HP tractor — ₹850 / hour · 4 km; Power tiller — ₹1,200 / day · 7 km; Sprayer — ₹350 / day · 3 km; Harvester — Request quote · 12 km

**Primary CTA:** Request rental  |  **Data:** serviceRequests, listings

**Interactions and navigation:** Search rental availability; request sheet date/time ->52

**Acceptance:** No confirmed booking until provider acknowledges



## 077 — Labour finder (Farm Services)

**Route:** screen/077  |  **Reference:** `screens/077-labour-finder.png`  |  **Layout:** list

**Goal:** Find local farm work teams.

**Required content:** Bargur field team — 5 workers · Contact for rates; Hosur harvest team — 8 workers · Contact for dates; Krishnagiri crew — 3 workers · Contact for rates

**Primary CTA:** Post labour requirement  |  **Data:** serviceRequests

**Interactions and navigation:** Filter labour/locality; post requirement sheet; chat provider

**Acceptance:** No personal phone exposed; moderation



## 078 — Transport sharing (Farm Services)

**Route:** screen/078  |  **Reference:** `screens/078-transport-sharing.png`  |  **Layout:** list

**Goal:** Share transport to local markets.

**Required content:** Bargur → Krishnagiri — 2 slots · 13 Dec; Hosur → market yard — 1 slot · 14 Dec; Bargur → Hosur — Request space · 15 Dec

**Primary CTA:** Post transport need  |  **Data:** serviceRequests

**Interactions and navigation:** Post origin/destination/date/capacity; join via request

**Acceptance:** No confirmed ride/payment; consented location



## 079 — Group buying (Farm Services)

**Route:** screen/079  |  **Reference:** `screens/079-group-buying.png`  |  **Layout:** list

**Goal:** Coordinate with nearby farmers.

**Required content:** Paddy seed order — 8 farmers interested · Confirm price; Farm input order — 5 farmers interested · Open request; Fodder purchase — 3 farmers interested · Open request

**Primary CTA:** Create group request  |  **Data:** serviceRequests, memberships

**Interactions and navigation:** Join/create bulk request; unit/quantity and status

**Acceptance:** No funds collected; duplicate join prevented



## 080 — Agricultural officer directory (Farm Services)

**Route:** screen/080  |  **Reference:** `screens/080-agricultural-officer-directory.png`  |  **Layout:** list

**Goal:** Connect with qualified local support.

**Required content:** District agriculture office — Krishnagiri · Verify official contacts; Local extension officer — Bargur · Contact office; KVK directory — Find official regional centre

**Primary CTA:** View official directory  |  **Data:** officers

**Interactions and navigation:** Search district/office; verified directory link, consented call

**Acceptance:** Source/date and no fabricated contact



## 081 — AI assistant (Thulir AI)

**Route:** screen/081  |  **Reference:** `screens/081-ai-assistant.png`  |  **Layout:** assistant

**Goal:** Vanakkam! How can I help your farm?

**Required content:** Find a scheme — What support could match my farm?; Compare inputs — Find sample local input prices; Plan my tasks — What should I check this week?; Important — AI is a design concept. Confirm advice with qualified sources.

**Primary CTA:** Ask Thulir  |  **Data:** aiConversations

**Interactions and navigation:** Ask text; grounded response source citations, safety, save 84; voice 82/history 83

**Acceptance:** No Gemini secret in client; failure/retry/uncertainty



## 082 — Voice interaction (Thulir AI)

**Route:** screen/082  |  **Reference:** `screens/082-voice-interaction.png`  |  **Layout:** voice

**Goal:** Speak naturally in Tamil or English.

**Required content:** தமிழில் பேசுங்கள் — Tap the microphone to begin; Privacy — Voice recording requires your permission; Offline — Voice availability depends on device support

**Primary CTA:** Start listening  |  **Data:** Voice input

**Interactions and navigation:** Request mic permission, listen, edit transcript, submit to 81

**Acceptance:** Cancel/denied/unsupported Tamil STT fallback text



## 083 — Conversation history (Thulir AI)

**Route:** screen/083  |  **Reference:** `screens/083-conversation-history.png`  |  **Layout:** list

**Goal:** Return to earlier conversations.

**Required content:** Scheme document checklist — Today · 10:20; Paddy planning — Yesterday; Market price comparison — 9 Dec

**Primary CTA:** New conversation  |  **Data:** aiConversations

**Interactions and navigation:** Open history 81; new/delete confirmation

**Acceptance:** Owner only, retention settings



## 084 — Saved answers (Thulir AI)

**Route:** screen/084  |  **Reference:** `screens/084-saved-answers.png`  |  **Layout:** list

**Goal:** Useful information to revisit.

**Required content:** Questions for my agriculture officer — Saved today; How to compare seed prices — Saved yesterday; Scheme documents to prepare — Saved 8 Dec

**Primary CTA:** Ask another question  |  **Data:** users/{uid}/savedAnswers

**Interactions and navigation:** Open/remove saved response; return 81

**Acceptance:** Retain source/version and stale flag



## 085 — Profile (Profile & Settings)

**Route:** screen/085  |  **Reference:** `screens/085-profile.png`  |  **Layout:** profile

**Goal:** Arulselvan · Farmer

**Required content:** Farm — Green Valley Farm · 2.5 acres; Location — Bargur, Krishnagiri; Languages — Tamil / English; Verification — Not verified; Saved items — 7 items

**Primary CTA:** Edit profile  |  **Data:** users, publicProfiles

**Interactions and navigation:** Profile/status, links 86–92, role dashboard 93 if role allowed

**Acceptance:** Private/public split; sign out confirmation



## 086 — Edit profile (Profile & Settings)

**Route:** screen/086  |  **Reference:** `screens/086-edit-profile.png`  |  **Layout:** form

**Goal:** Keep your information up to date.

**Required content:** Name — Arulselvan; Mobile number — +91 ••••• 43210; District — Krishnagiri; Preferred language — Tamil; Account role — Farmer

**Primary CTA:** Save changes  |  **Data:** users,publicProfiles

**Interactions and navigation:** Edit names, locale, location, contact consent; save 85

**Acceptance:** Role/verified status cannot be client edited



## 087 — Verification (Profile & Settings)

**Route:** screen/087  |  **Reference:** `screens/087-verification.png`  |  **Layout:** timeline

**Goal:** Build trust with your community.

**Required content:** Phone verified — Completed (demo); Farm profile — Completed; Identity review — Not submitted; Admin decision — Pending submission

**Primary CTA:** Start verification  |  **Data:** verificationRequests

**Interactions and navigation:** Submit minimal evidence/official review request; status tracking

**Acceptance:** No Aadhaar/bank uploads in MVP; no self-approval



## 088 — Language settings (Profile & Settings)

**Route:** screen/088  |  **Reference:** `screens/088-language-settings.png`  |  **Layout:** choice

**Goal:** Use Thulir in your preferred language.

**Required content:** தமிழ் — Tamil; English — English; Read aloud — Enable text-to-speech when available

**Primary CTA:** Apply language  |  **Data:** preferences.locale

**Interactions and navigation:** Apply locale immediately; persist; return 85

**Acceptance:** Tamil/English layout and semantic labels



## 089 — Notification settings (Profile & Settings)

**Route:** screen/089  |  **Reference:** `screens/089-notification-settings.png`  |  **Layout:** switch

**Goal:** Choose which updates you receive.

**Required content:** Scheme deadlines — On; Weather alerts — On; Market price updates — Off; Community messages — On; Farm reminders — On

**Primary CTA:** Save preferences  |  **Data:** preferences.notifications

**Interactions and navigation:** Toggle categories, request OS permission; save

**Acceptance:** OS denial doesn't misrepresent enabled status



## 090 — Offline downloads (Profile & Settings)

**Route:** screen/090  |  **Reference:** `screens/090-offline-downloads.png`  |  **Layout:** list

**Goal:** Keep important information with you.

**Required content:** Saved schemes — 3 items · Available offline; Crop guides — 2 items · Available offline; Listing drafts — 1 draft · Waiting to sync; Low-data mode — Compressed images

**Primary CTA:** Manage downloads  |  **Data:** offlineDownloads

**Interactions and navigation:** Download/delete saved guides, schemes; size/status/last sync

**Acceptance:** Offline readable; retry/space errors



## 091 — Privacy and security (Profile & Settings)

**Route:** screen/091  |  **Reference:** `screens/091-privacy-and-security.png`  |  **Layout:** switch

**Goal:** You are in control of your information.

**Required content:** Show phone number — Off; Share precise location — Off; Allow voice input — Off; Login alerts — On; Account data — Request export or deletion

**Primary CTA:** Save privacy settings  |  **Data:** preferences.privacy, blocks

**Interactions and navigation:** Contact visibility, blocked users, AI history, deletion request

**Acceptance:** Privacy defaults off, deletion confirmation, reauth



## 092 — Help centre (Profile & Settings)

**Route:** screen/092  |  **Reference:** `screens/092-help-centre.png`  |  **Layout:** list

**Goal:** We're here to help.

**Required content:** Getting started — Learn how to use Thulir; Report a problem — Tell us what happened; Marketplace safety — Avoid advance-payment scams; Language support — Tamil and English

**Primary CTA:** Contact support  |  **Data:** helpArticles, supportRequests

**Interactions and navigation:** FAQs, scam safety, report/contact support sheet

**Acceptance:** No invented contact; fallback official source



## 093 — Role dashboard (Shop Owner & Buyer)

**Route:** screen/093  |  **Reference:** `screens/093-role-dashboard.png`  |  **Layout:** finance

**Goal:** Green Agro Centre · Business

**Required content:** 12 — Active product prices; 4 — New enquiries; 3 — Offers awaiting response; Price updates — 2 need review; Verification — Pending

**Primary CTA:** Update prices  |  **Data:** shops/offers, role dashboard

**Interactions and navigation:** Shop price dashboard ->94/95/97; buyer offers ->96; mentor 49/50

**Acceptance:** Appropriate role-specific content/no admin claiming



## 094 — Manage shop (Shop Owner & Buyer)

**Route:** screen/094  |  **Reference:** `screens/094-manage-shop.png`  |  **Layout:** form

**Goal:** Keep your shop details accurate.

**Required content:** Shop name — Green Agro Centre; District — Krishnagiri; Village — Bargur; Categories — Seeds and crop inputs; Contact sharing — In-app chat first

**Primary CTA:** Save shop details  |  **Data:** shops

**Interactions and navigation:** Create/edit shop, hours, coarse location/contact consent; save 93

**Acceptance:** Owner only; verification reset on material changes



## 095 — Update prices (Shop Owner & Buyer)

**Route:** screen/095  |  **Reference:** `screens/095-update-prices.png`  |  **Layout:** form

**Goal:** Publish a clear, comparable price.

**Required content:** Product — Neem oil; Brand — Demo brand; Pack size — 1 L; Price (₹) — 410; In stock — Confirm availability; Updated — 11 Dec 2026

**Primary CTA:** Save price  |  **Data:** prices, products

**Interactions and navigation:** Select exact SKU pack/unit, price stock, timestamp; submit 

**Acceptance:** Shop owner only; server timestamp; audit



## 096 — Manage offers (Shop Owner & Buyer)

**Route:** screen/096  |  **Reference:** `screens/096-manage-offers.png`  |  **Layout:** offers

**Goal:** Review your buyer enquiries.

**Required content:** Tomato harvest — 80 kg · ₹33 / kg · Awaiting reply; Paddy — 12 q · ₹2,230 / q · Draft; Banana — 120 kg · Request details

**Primary CTA:** Create offer  |  **Data:** offers

**Interactions and navigation:** Create/counter/withdraw buyer offer for selected listing; 35

**Acceptance:** State transition checked, no duplicate accept



## 097 — Business verification (Shop Owner & Buyer)

**Route:** screen/097  |  **Reference:** `screens/097-business-verification.png`  |  **Layout:** timeline

**Goal:** Make your business profile trustworthy.

**Required content:** Phone verification — Completed (demo); Business details — Completed; Supporting proof — Not submitted; Admin review — Not started

**Primary CTA:** Submit for review  |  **Data:** verificationRequests

**Interactions and navigation:** Submit shop proof details through restricted review; view status

**Acceptance:** No personal identity docs in prototype; admin approval only



## 098 — Admin dashboard (Admin)

**Route:** screen/098  |  **Reference:** `screens/098-admin-dashboard.png`  |  **Layout:** admin

**Goal:** Moderation and data quality

**Required content:** 24 — Pending verifications; 8 — Reported listings; 5 — Scheme reviews due; 12 — Outdated shop prices; Latest activity — New report · 10:42

**Primary CTA:** Review queue  |  **Data:** adminStats, moderation queues

**Interactions and navigation:** Restricted dashboard; user 99, schemes 100, listings 101, reports 102, analytics 103

**Acceptance:** Server admin claim required; aggregated metrics



## 099 — User verification (Admin)

**Route:** screen/099  |  **Reference:** `screens/099-user-verification.png`  |  **Layout:** queue

**Goal:** Review accounts requesting a badge.

**Required content:** Meena · Mentor — Pending · Experience proof needed; Green Agro · Shop — Pending · Business proof; Muthu · Farmer — Pending · Identity proof; Ravi · Equipment owner — Pending · Details incomplete

**Primary CTA:** Review selected user  |  **Data:** verificationRequests

**Interactions and navigation:** Review evidence, approve/reject reason via server

**Acceptance:** Audit actor/time; no self-approval



## 100 — Scheme management (Admin)

**Route:** screen/100  |  **Reference:** `screens/100-scheme-management.png`  |  **Layout:** queue

**Goal:** Maintain accurate scheme information.

**Required content:** Micro-irrigation support — Source review due; Crop insurance — Season dates need verification; PM-KISAN — Official link check; KCC — Terms review due

**Primary CTA:** Add scheme  |  **Data:** schemes

**Interactions and navigation:** Create/edit/publish/archive with source date, rules and deadline

**Acceptance:** Publication requires validation and verified source



## 101 — Listing moderation (Admin)

**Route:** screen/101  |  **Reference:** `screens/101-listing-moderation.png`  |  **Layout:** queue

**Goal:** Review marketplace listing quality.

**Required content:** Tomato listing — Duplicate image reported; Cattle listing — Health claim needs review; Seed listing — Certification details missing; Equipment listing — Price ambiguity

**Primary CTA:** Review listing  |  **Data:** listings

**Interactions and navigation:** Review flagged listing, retain/hide with reason, notify owner

**Acceptance:** Audit, reversible hide, prevent unauthorized edit



## 102 — Reported content (Admin)

**Route:** screen/102  |  **Reference:** `screens/102-reported-content.png`  |  **Layout:** queue

**Goal:** Investigate reports fairly.

**Required content:** Report #034 — Suspicious advance payment request; Report #035 — Incorrect shop price; Report #036 — Abusive comment; Report #037 — Potential duplicate listing

**Primary CTA:** Open report  |  **Data:** reports

**Interactions and navigation:** Open report, assess evidence, resolve/escalate; block/moderation action

**Acceptance:** Reporter identity protected; audit trail



## 103 — Analytics (Admin)

**Route:** screen/103  |  **Reference:** `screens/103-analytics.png`  |  **Layout:** chart

**Goal:** Prototype activity overview

**Required content:** 1,240 — Sample active users; 320 — Scheme views; 184 — Marketplace enquiries; 92 — Price comparisons; All metrics — Synthetic demo dataset

**Primary CTA:** Export report  |  **Data:** adminStats

**Interactions and navigation:** Date range, aggregate counts, export CSV

**Acceptance:** No raw private PII; access and export audited

