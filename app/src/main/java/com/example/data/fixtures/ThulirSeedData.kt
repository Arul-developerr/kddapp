package com.example.data.fixtures

import com.example.core.i18n.BiText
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
import com.example.domain.model.FarmActivityItem
import com.example.domain.model.FarmServiceRequest
import com.example.domain.model.FarmWorkspace
import com.example.domain.model.FinanceTransactionItem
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
import com.example.domain.model.SchemeRule
import com.example.domain.model.ServiceRequestType
import com.example.domain.model.ShopPriceEntry
import com.example.domain.model.SoilTestRecord
import com.example.domain.model.TransactionKind
import com.example.domain.model.VerificationTicket

object ThulirSeedData {

    val tamilNaduDistricts = listOf(
        "Krishnagiri", "Dharmapuri", "Salem", "Erode", "Coimbatore",
        "Thanjavur", "Madurai", "Trichy", "Vellore", "Villupuram", "Tirunelveli"
    )

    val cropOptions = listOf(
        "Paddy" to BiText("Rice", "நெல்"),
        "Tomato" to BiText("Vegetable", "தக்காளி"),
        "Banana" to BiText("Fruit", "வாழை"),
        "Coconut" to BiText("Plantation", "தென்னை"),
        "Groundnut" to BiText("Oilseed", "நிலக்கடலை"),
        "Sugarcane" to BiText("Field crop", "கரும்பு")
    )

    val schemes: List<SchemeItem> = listOf(
        SchemeItem(
            id = "sch_micro_irrigation",
            title = BiText("Micro-irrigation subsidy", "நுண்ணீர் பாசன மானியம்"),
            summary = BiText(
                "Drip and sprinkler irrigation support for Tamil Nadu farmers. Verify current subsidy percentages on the official portal.",
                "தமிழ்நாடு விவசாயிகளுக்கான சொட்டு மற்றும் தெளிப்பு நீர் பாசன உதவி. அதிகாரப்பூர்வ தளத்தில் மானிய விவரங்களை உறுதிப்படுத்தவும்."
            ),
            authority = "TN Horticulture & Agriculture Dept",
            level = SchemeLevel.STATE,
            benefitType = BenefitType.SUBSIDY,
            deadlineIso = "2026-12-28",
            deadlineDisplay = BiText("Review deadline · 28 Dec 2026 (sample)", "கடைசி தேதி · 28 டிச 2026 (மாதிரி)"),
            sourceUrl = "https://tnhorticulture.tn.gov.in/",
            sourceCheckedAt = "11 Dec 2026 (demo)",
            rulesVersion = "v1.0-demo",
            rules = listOf(
                SchemeRule("state", "Farm located in Tamil Nadu", "பண்ணை தமிழ்நாட்டில் அமைந்திருக்க வேண்டும்", mandatory = true, requiredState = "Tamil Nadu"),
                SchemeRule("land", "Small & marginal priority (up to 5.0 acres)", "சிறு மற்றும் குறு விவசாயி முன்னுரிமை (5 ஏக்கர் வரை)", mandatory = false, maxAcres = 5.0),
                SchemeRule("tenure", "Land ownership or valid registered lease", "நில உரிமை அல்லது பதிவு செய்யப்பட்ட குத்தகை", mandatory = true, requiredTenure = "Owned")
            ),
            documentKeys = listOf(
                BiText("Land ownership record (Chitta / Adangal)", "நில உரிமை ஆவணம் (சிட்டா / அடங்கல்)"),
                BiText("Farmer identification", "விவசாயி அடையாள அட்டை"),
                BiText("Bank passbook copy (readiness only)", "வங்கி கணக்குப் புத்தகம் (தயார்நிலை மட்டும்)"),
                BiText("Crop and water source details", "பயிர் மற்றும் நீர் ஆதார விவரங்கள்")
            )
        ),
        SchemeItem(
            id = "sch_paddy_support",
            title = BiText("Paddy cultivation support", "நெல் சாகுபடி உதவித் திட்டம்"),
            summary = BiText(
                "Seasonal seed and cultivation assistance for registered paddy growers in Tamil Nadu.",
                "தமிழ்நாட்டில் பதிவு செய்யப்பட்ட நெல் விவசாயிகளுக்கான பருவகால விதை மற்றும் சாகுபடி உதவி."
            ),
            authority = "Tamil Nadu Agriculture Department",
            level = SchemeLevel.STATE,
            benefitType = BenefitType.SUBSIDY,
            deadlineIso = "2026-12-22",
            deadlineDisplay = BiText("Review deadline · 22 Dec 2026 (sample)", "கடைசி தேதி · 22 டிச 2026 (மாதிரி)"),
            sourceUrl = "https://www.tnagrisnet.tn.gov.in/",
            sourceCheckedAt = "11 Dec 2026 (demo)",
            rulesVersion = "v1.0-demo",
            rules = listOf(
                SchemeRule("state", "Farm located in Tamil Nadu", "பண்ணை தமிழ்நாட்டில் இருக்க வேண்டும்", mandatory = true, requiredState = "Tamil Nadu"),
                SchemeRule("crop", "Cultivating Paddy in current season", "நடப்பு பருவத்தில் நெல் சாகுபடி", mandatory = true, allowedCrops = listOf("Paddy"))
            ),
            documentKeys = listOf(
                BiText("Land ownership / lease document", "நில உரிமை / குத்தகை ஆவணம்"),
                BiText("Farmer registration (Uzhavan)", "உழவன் பதிவு விவரம்"),
                BiText("Sowing confirmation details", "விதைப்பு உறுதி விவரங்கள்")
            )
        ),
        SchemeItem(
            id = "sch_pmfby",
            title = BiText("Crop insurance (PMFBY)", "பயிர் காப்பீடு (PMFBY)"),
            summary = BiText(
                "Seasonal crop insurance against weather and natural calamities. Check district notification dates.",
                "வானிலை மற்றும் இயற்கை பேரிடர்களுக்கான பயிர் காப்பீடு. மாவட்ட அறிவிப்பு தேதிகளை சரிபார்க்கவும்."
            ),
            authority = "Ministry of Agriculture (Central)",
            level = SchemeLevel.CENTRAL,
            benefitType = BenefitType.INSURANCE,
            deadlineIso = "2027-01-15",
            deadlineDisplay = BiText("Check season cutoff · Jan 2027 (sample)", "பருவ கடைசி தேதி · ஜன 2027 (மாதிரி)"),
            sourceUrl = "https://pmfby.gov.in/",
            sourceCheckedAt = "11 Dec 2026 (demo)",
            rulesVersion = "v1.0-demo",
            rules = listOf(
                SchemeRule("crop", "Notified crop for district season", "மாவட்ட பருவத்திற்கு அறிவிக்கப்பட்ட பயிர்", mandatory = false, allowedCrops = listOf("Paddy", "Groundnut", "Banana", "Tomato")),
                SchemeRule("land", "Valid cultivable land area", "சாகுபடி நில அளவு விவரம்", mandatory = true, maxAcres = 50.0)
            ),
            documentKeys = listOf(
                BiText("Adangal / sowing certificate", "அடங்கல் / விதைப்பு சான்று"),
                BiText("Bank account details for claim", "காப்பீட்டு வங்கி கணக்கு விவரம்"),
                BiText("Farmer ID record", "விவசாயி அடையாள ஆவணம்")
            )
        ),
        SchemeItem(
            id = "sch_pm_kisan",
            title = BiText("PM-KISAN", "பிஎம்-கிசான் (PM-KISAN)"),
            summary = BiText(
                "Central income support scheme for eligible landholding farmer families. Verify e-KYC and registration status on official portal.",
                "தகுதியுள்ள நில உரிமை விவசாய குடும்பங்களுக்கான மத்திய வருமான உதவித் திட்டம்."
            ),
            authority = "Ministry of Agriculture (Central)",
            level = SchemeLevel.CENTRAL,
            benefitType = BenefitType.SUBSIDY,
            deadlineIso = null,
            deadlineDisplay = BiText("Ongoing · Verify registration on portal", "தொடர் திட்டம் · இணையதளத்தில் சரிபார்க்கவும்"),
            sourceUrl = "https://pmkisan.gov.in/",
            sourceCheckedAt = "11 Dec 2026 (demo)",
            rulesVersion = "v1.0-demo",
            rules = listOf(
                SchemeRule("tenure", "Landholding farmer family", "நில உரிமை கொண்ட விவசாயி குடும்பம்", mandatory = true, requiredTenure = "Owned"),
                SchemeRule("land", "Positive landholding record", "நில ஆவண பதிவு", mandatory = true, maxAcres = 100.0)
            ),
            documentKeys = listOf(
                BiText("Landholding record (Patta/Chitta)", "நில உரிமை ஆவணம் (பட்டா/சிட்டா)"),
                BiText("e-KYC readiness check", "e-KYC தயார்நிலை"),
                BiText("Active bank account readiness", "செயலில் உள்ள வங்கி கணக்கு")
            )
        ),
        SchemeItem(
            id = "sch_kcc",
            title = BiText("Kisan Credit Card (KCC)", "கிசான் கடன் அட்டை (KCC)"),
            summary = BiText(
                "Short-term crop credit facility via participating banks. Ask your branch about eligibility and current interest terms.",
                "வங்கிகள் மூலம் குறுகிய கால பயிர்க் கடன் வசதி. தற்போதைய வட்டி மற்றும் தகுதியை வங்கியில் விசாரிக்கவும்."
            ),
            authority = "Participating Rural & Public Banks",
            level = SchemeLevel.CENTRAL,
            benefitType = BenefitType.CREDIT,
            deadlineIso = null,
            deadlineDisplay = BiText("Open · Bank assessment required", "திறந்த நிலை · வங்கி மதிப்பீடு அவசியம்"),
            sourceUrl = "https://www.rbi.org.in/",
            sourceCheckedAt = "11 Dec 2026 (demo)",
            rulesVersion = "v1.0-demo",
            rules = listOf(
                SchemeRule("land", "Active cultivation area", "செயலில் உள்ள சாகுபடி நிலம்", mandatory = true, maxAcres = 100.0),
                SchemeRule("bank", "Subject to bank credit verification", "வங்கி கடன் மதிப்பீட்டிற்கு உட்பட்டது", mandatory = false)
            ),
            documentKeys = listOf(
                BiText("Land cultivation proof", "சாகுபடி சான்று"),
                BiText("Identity & address readiness", "அடையாள மற்றும் முகவரி சான்று"),
                BiText("Passport photograph", "பாஸ்போர்ட் அளவு புகைப்படம்")
            )
        )
    )

    val initialApplications = listOf(
        PersonalApplication("app_1", "sch_micro_irrigation", "Micro-irrigation subsidy", "Documents prepared", "12 Dec 2026", "Chitta ready; checking water source certificate."),
        PersonalApplication("app_2", "sch_paddy_support", "Paddy cultivation support", "Shortlisted", "11 Dec 2026", "Verify local AAO window.")
    )

    val listings: List<MarketplaceListing> = listOf(
        MarketplaceListing(
            id = "lst_tomato_1",
            sellerUid = "seller_muthu",
            sellerName = "Muthu",
            sellerVerified = false,
            type = ListingType.PRODUCE,
            title = "Fresh Farm Tomatoes",
            cropOrBreed = "Tomato",
            quantity = 80.0,
            unit = "kg",
            pricePaise = 3200,
            district = "Krishnagiri",
            village = "Bargur",
            distanceKm = 4.0,
            detailPrimary = "Harvest date · 10 Dec · Grade A (seller reported)",
            detailSecondary = "Pickup at Bargur farm gate",
            safetyNote = "Inspect produce quality and weight in person before paying."
        ),
        MarketplaceListing(
            id = "lst_paddy_1",
            sellerUid = "demo_farmer_1",
            sellerName = "Arulselvan",
            sellerVerified = false,
            type = ListingType.PRODUCE,
            title = "Samba Paddy Harvest",
            cropOrBreed = "Paddy",
            quantity = 12.0,
            unit = "quintal",
            pricePaise = 225000,
            district = "Krishnagiri",
            village = "Hosur",
            distanceKm = 18.0,
            detailPrimary = "Moisture sun-dried · Seller reported",
            detailSecondary = "12 quintals available in 75 kg bags",
            safetyNote = "Verify moisture and weighment before finalizing trade."
        ),
        MarketplaceListing(
            id = "lst_banana_1",
            sellerUid = "seller_selvi",
            sellerName = "Selvi",
            sellerVerified = true,
            type = ListingType.PRODUCE,
            title = "Poovan Bananas",
            cropOrBreed = "Banana",
            quantity = 120.0,
            unit = "kg",
            pricePaise = 2800,
            district = "Krishnagiri",
            village = "Denkanikottai",
            distanceKm = 14.0,
            detailPrimary = "Fresh cut bunches · Seller reported",
            detailSecondary = "Ready for early morning pickup",
            safetyNote = "Inspect bunches on site; no advance payment required."
        ),
        MarketplaceListing(
            id = "lst_seed_co51",
            sellerUid = "shop_green_agro",
            sellerName = "Green Agro Seeds",
            sellerVerified = true,
            type = ListingType.SEED,
            title = "Paddy CO 51 Seed",
            cropOrBreed = "Paddy CO 51",
            quantity = 25.0,
            unit = "kg",
            pricePaise = 8500,
            district = "Krishnagiri",
            village = "Bargur",
            distanceKm = 6.0,
            detailPrimary = "Approx. 110 days duration · Seller reported",
            detailSecondary = "25 kg sealed pack · Confirm batch tag at shop",
            safetyNote = "Check official seed certification tag and germination date locally. Yield is not guaranteed."
        ),
        MarketplaceListing(
            id = "lst_seed_tmv7",
            sellerUid = "shop_bargur",
            sellerName = "Bargur Agro Centre",
            sellerVerified = false,
            type = ListingType.SEED,
            title = "Groundnut TMV 7 Seed",
            cropOrBreed = "Groundnut TMV 7",
            quantity = 20.0,
            unit = "kg",
            pricePaise = 11800,
            district = "Krishnagiri",
            village = "Bargur",
            distanceKm = 2.0,
            detailPrimary = "Approx. 100 days duration · Seller reported",
            detailSecondary = "Confirm stock availability before travel",
            safetyNote = "Verify local soil suitability and seed lot tag."
        ),
        MarketplaceListing(
            id = "lst_cattle_jersey",
            sellerUid = "seller_kumar",
            sellerName = "Kumar",
            sellerVerified = false,
            type = ListingType.CATTLE,
            title = "Jersey Cross Cow",
            cropOrBreed = "Jersey Cross",
            quantity = 1.0,
            unit = "head",
            pricePaise = 5400000,
            district = "Krishnagiri",
            village = "Krishnagiri",
            distanceKm = 9.0,
            detailPrimary = "4 years · 8 L/day milk yield (seller reported)",
            detailSecondary = "Health record: Not provided · Negotiable",
            safetyNote = "Arrange an independent veterinary inspection and observe milking before purchase."
        ),
        MarketplaceListing(
            id = "lst_cattle_gir",
            sellerUid = "seller_mani",
            sellerName = "Mani",
            sellerVerified = false,
            type = ListingType.CATTLE,
            title = "Gir Cow",
            cropOrBreed = "Gir",
            quantity = 1.0,
            unit = "head",
            pricePaise = 7200000,
            district = "Krishnagiri",
            village = "Hosur",
            distanceKm = 24.0,
            detailPrimary = "5 years · Second lactation (seller reported)",
            detailSecondary = "Vaccination status: Confirm with seller",
            safetyNote = "Health claims are seller-provided, not veterinary certification."
        ),
        MarketplaceListing(
            id = "lst_equip_tractor",
            sellerUid = "seller_ravi",
            sellerName = "Ravi",
            sellerVerified = true,
            type = ListingType.EQUIPMENT,
            title = "45 HP Tractor with Rotavator",
            cropOrBreed = "Tractor",
            quantity = 1.0,
            unit = "hour",
            pricePaise = 85000,
            district = "Krishnagiri",
            village = "Bargur",
            distanceKm = 4.0,
            detailPrimary = "₹850 / hour · Operator included (seller reported)",
            detailSecondary = "Weekdays available · Confirm fuel & travel charges",
            safetyNote = "Confirm exact hourly rate, travel distance charge, and availability date in chat."
        ),
        MarketplaceListing(
            id = "lst_equip_tiller",
            sellerUid = "seller_ravi",
            sellerName = "Ravi",
            sellerVerified = true,
            type = ListingType.EQUIPMENT,
            title = "Power Tiller (12 HP)",
            cropOrBreed = "Power Tiller",
            quantity = 1.0,
            unit = "day",
            pricePaise = 120000,
            district = "Krishnagiri",
            village = "Kaveripattinam",
            distanceKm = 7.0,
            detailPrimary = "₹1,200 / day · Suitable for inter-cultivation",
            detailSecondary = "Confirm date 2 days ahead",
            safetyNote = "No advance payment inside app; confirm terms directly."
        )
    )

    val initialOffers = listOf(
        BuyerOffer("off_1", "lst_paddy_1", "Samba Paddy Harvest", "buyer_1", "Local Retailer (Bargur)", "demo_farmer_1", 6.0, "quintal", 228000, true),
        BuyerOffer("off_2", "lst_paddy_1", "Samba Paddy Harvest", "buyer_2", "Hosur Wholesaler", "demo_farmer_1", 12.0, "quintal", 232000, false),
        BuyerOffer("off_3", "lst_tomato_1", "Fresh Farm Tomatoes", "demo_farmer_1", "Arulselvan", "seller_muthu", 40.0, "kg", 3100, true)
    )

    val productSkus = listOf(
        ProductSku("sku_neem_1l", "Organic Neem Oil", "Crop Care", 1.0, "1 L", "Demo Neem"),
        ProductSku("sku_neem_500ml", "Organic Neem Oil", "Crop Care", 0.5, "500 ml", "Demo Neem"),
        ProductSku("sku_co51_25kg", "Paddy Seed CO 51", "Seeds", 25.0, "25 kg bag", "TN Certified"),
        ProductSku("sku_urea_45kg", "Urea (46% N)", "Fertilizer", 45.0, "45 kg bag", "Standard")
    )

    val shops = listOf(
        AgriShop("shop_1", "Green Agro Centre", "Krishnagiri", "Bargur", 12.5620, 78.3850, true, "8:30 AM – 7:00 PM (confirm)", "Seeds · Fertilizer · Crop inputs"),
        AgriShop("shop_2", "Bargur Agro Supplies", "Krishnagiri", "Bargur", 12.5480, 78.3680, false, "9:00 AM – 6:30 PM (confirm)", "Seeds · Micro-nutrients"),
        AgriShop("shop_3", "Krishnagiri Farm Depot", "Krishnagiri", "Krishnagiri", 12.5186, 78.2137, true, "8:00 AM – 7:30 PM (confirm)", "Fertilizers · Sprayers · Seeds")
    )

    val shopPrices = listOf(
        ShopPriceEntry("pr_1", shops[0], "sku_neem_1l", 41000, true, 0, "Updated today (demo)"),
        ShopPriceEntry("pr_2", shops[1], "sku_neem_1l", 42500, true, 1, "Updated yesterday (demo)"),
        ShopPriceEntry("pr_3", shops[2], "sku_neem_1l", 39500, true, 12, "12 days ago · Stale"),
        ShopPriceEntry("pr_4", shops[0], "sku_neem_500ml", 22500, true, 0, "Updated today (demo)"),
        ShopPriceEntry("pr_5", shops[1], "sku_neem_500ml", 23000, true, 2, "2 days ago (demo)"),
        ShopPriceEntry("pr_6", shops[0], "sku_co51_25kg", 212500, true, 1, "Updated yesterday (demo)"),
        ShopPriceEntry("pr_7", shops[2], "sku_co51_25kg", 218000, true, 0, "Updated today (demo)"),
        ShopPriceEntry("pr_8", shops[0], "sku_urea_45kg", 26650, true, 1, "Updated yesterday (demo)"),
        ShopPriceEntry("pr_9", shops[2], "sku_urea_45kg", 26650, false, 3, "Out of stock · confirm")
    )

    val priceHistoryNeem1L: List<Pair<String, Long?>> = listOf(
        "12 Nov" to 45500L,
        "19 Nov" to 44000L,
        "26 Nov" to null, // honest missing data gap
        "03 Dec" to 42000L,
        "10 Dec" to 41000L
    )

    val cropGroups = listOf(
        CropGroup("grp_paddy", "Paddy", "1.2k demo members", "Krishnagiri", "Discuss Samba/Kuruvai nursery prep and verify practices with your local AAO.", true),
        CropGroup("grp_tomato", "Tomato", "860 demo members", "Krishnagiri", "Share local harvest timing, staking tips, and market transport options.", true),
        CropGroup("grp_banana", "Banana", "530 demo members", "Hosur", "Compare sucker sourcing and windbreak practices.", false),
        CropGroup("grp_coconut", "Coconut", "420 demo members", "Dharmapuri", "Irrigation scheduling and intercropping discussions.", false),
        CropGroup("grp_groundnut", "Groundnut", "320 demo members", "Bargur", "Rainfed sowing windows and pod drying tips.", false),
        CropGroup("grp_sugarcane", "Sugarcane", "290 demo members", "Salem", "Ratoon management and drip fertigation experiences.", false)
    )

    val communityPosts = listOf(
        CommunityPost(
            id = "post_1",
            groupId = "grp_paddy",
            groupName = "Paddy",
            authorUid = "usr_ravi",
            authorName = "Ravi",
            authorRole = "Farmer",
            title = "How do I plan my paddy nursery?",
            body = "I am starting Samba paddy on 1.5 acres in Bargur. What should I check with my local agricultural officer before sowing?",
            timeAgo = "2 hours ago",
            answers = listOf(
                PostAnswer("ans_1", "mnt_meena", "Meena", "Mentor", "Start by confirming certified CO 51 or local recommended variety availability and ideal sowing dates with your Bargur extension officer.", 14),
                PostAnswer("ans_2", "seller_muthu", "Muthu", "Farmer", "Keep your nursery seed and labour expenses recorded from day one so you know your true cost per acre.", 8)
            )
        ),
        CommunityPost(
            id = "post_2",
            groupId = "grp_tomato",
            groupName = "Tomato",
            authorUid = "mnt_meena",
            authorName = "Meena",
            authorRole = "Mentor",
            title = "Weekly field observation checklist for tomato",
            body = "Morning leaf inspection helps catch wilting early. Always confirm treatment with a qualified agri officer before spraying.",
            timeAgo = "Yesterday",
            answers = listOf(
                PostAnswer("ans_3", "usr_selvi", "Selvi", "Mentor", "Great reminder. Checking moisture at root depth before drip cycles also saves water.", 11)
            )
        ),
        CommunityPost(
            id = "post_3",
            groupId = "grp_banana",
            groupName = "Banana",
            authorUid = "usr_selvi",
            authorName = "Selvi",
            authorRole = "Mentor",
            title = "Comparing local seed & sucker nurseries",
            body = "Always ask for healthy, disease-free planting material and confirm rates across 2-3 nearby centres.",
            timeAgo = "2 days ago",
            answers = emptyList()
        )
    )

    val mentors = listOf(
        MentorProfile("mnt_meena", "Meena", "Paddy", listOf("Paddy", "Groundnut"), "Krishnagiri", 12, true, "Tamil · English"),
        MentorProfile("usr_selvi", "Selvi", "Banana", listOf("Banana", "Coconut"), "Hosur", 8, true, "Tamil"),
        MentorProfile("usr_ravi", "Ravi", "Tomato", listOf("Tomato", "Sugarcane"), "Bargur", 10, false, "Tamil · English")
    )

    val chatThreads = listOf(
        ChatThread(
            id = "chat_meena",
            peerUid = "mnt_meena",
            peerName = "Meena",
            peerRole = "Mentor",
            lastMessage = "Let's start with your field size and local sowing window.",
            lastTime = "10:42",
            unreadCount = 1,
            messages = listOf(
                ChatMessage("m1", false, "Vanakkam! How can I help with your paddy plan?", "10:38"),
                ChatMessage("m2", true, "I am planning Samba paddy on 2.5 acres in Bargur.", "10:40"),
                ChatMessage("m3", false, "Let's start with your field size and local sowing window.", "10:42")
            )
        ),
        ChatThread(
            id = "chat_green_agro",
            peerUid = "shop_green_agro",
            peerName = "Green Agro Centre",
            peerRole = "Shop",
            lastMessage = "Please confirm the pack size before visiting.",
            lastTime = "Yesterday",
            unreadCount = 0,
            messages = listOf(
                ChatMessage("m4", true, "Is 1 L Organic Neem Oil in stock today?", "Yesterday"),
                ChatMessage("m5", false, "Yes, ₹410 per 1 L pack (sample). Please confirm pack size before visiting.", "Yesterday")
            )
        )
    )

    val farms = listOf(
        FarmWorkspace(
            id = "farm_1",
            name = "Green Valley Farm",
            acres = 2.5,
            tenure = "Owned",
            irrigation = "Borewell / drip",
            district = "Krishnagiri",
            primaryCrop = "Paddy",
            seasonName = "Samba (sample)",
            sowingDateIso = "2026-12-01"
        )
    )

    val farmActivities = listOf(
        FarmActivityItem("act_1", "farm_1", "Green Valley Farm", "Field inspection (Field A)", "2026-12-11", false, "Check water level and bunds."),
        FarmActivityItem("act_2", "farm_1", "Green Valley Farm", "Confirm CO 51 seed lot", "2026-12-13", false, "Call Green Agro Centre before visiting."),
        FarmActivityItem("act_3", "farm_1", "Green Valley Farm", "Record nursery expenses", "2026-12-16", false, "Update Thulir finance ledger."),
        FarmActivityItem("act_4", "farm_1", "Green Valley Farm", "Review scheme documents", "2026-12-19", true, "Patta & Chitta verified.")
    )

    val soilRecords = listOf(
        SoilTestRecord("soil_1", "2026-11-20", 6.8, 0.6, "Medium (280 kg/ha)", "Medium (16 kg/ha)", "High (290 kg/ha)")
    )

    val pestObservations = listOf(
        PestObservation("pest_1", "Paddy", "Krishnagiri", "Leaf folding noticed along east bund · Unverified community report", false, "10 Dec 2026"),
        PestObservation("pest_2", "Tomato", "Hosur", "Whitefly activity reported · Unverified community report", false, "09 Dec 2026")
    )

    val mandiRates = listOf(
        MandiRate("mnd_1", "Paddy", "Krishnagiri Mandi", "Krishnagiri", 225000, 2.1, 8, "11 Dec 2026 (sample)"),
        MandiRate("mnd_2", "Paddy", "Hosur Market Yard", "Krishnagiri", 228500, 1.5, 35, "11 Dec 2026 (sample)"),
        MandiRate("mnd_3", "Tomato", "Krishnagiri Mandi", "Krishnagiri", 320000, -3.0, 8, "11 Dec 2026 (sample)"),
        MandiRate("mnd_4", "Groundnut", "Dharmapuri Mandi", "Dharmapuri", 610000, 1.4, 42, "11 Dec 2026 (sample)"),
        MandiRate("mnd_5", "Banana", "Hosur Market Yard", "Krishnagiri", 280000, 0.0, 35, "11 Dec 2026 (sample)")
    )

    val paddyTrendPoints: List<Pair<String, Long?>> = listOf(
        "12 Nov" to 210000L,
        "19 Nov" to 218000L,
        "26 Nov" to 232500L,
        "03 Dec" to null,
        "11 Dec" to 225000L
    )

    val financeTransactions = listOf(
        FinanceTransactionItem("tx_1", TransactionKind.INCOME, "Produce Sale", "Paddy", 2600000, "2026-12-02", "Samba early lot (sample)"),
        FinanceTransactionItem("tx_2", TransactionKind.INCOME, "Produce Sale", "Tomato", 1600000, "2026-12-08", "Local retailer sale (sample)"),
        FinanceTransactionItem("tx_3", TransactionKind.EXPENSE, "Seeds", "Paddy", 420000, "2026-11-18", "Certified CO 51 seed bags"),
        FinanceTransactionItem("tx_4", TransactionKind.EXPENSE, "Labour", "Paddy", 645000, "2026-11-26", "Transplanting crew"),
        FinanceTransactionItem("tx_5", TransactionKind.EXPENSE, "Inputs & Irrigation", "Tomato", 650000, "2026-12-01", "Mulching & organic inputs")
    )

    val serviceRequests = listOf(
        FarmServiceRequest("srv_1", ServiceRequestType.RENTAL, "45 HP Tractor with Rotavator", "₹850 / hour · 4 km · Request date", "Krishnagiri", "Open for enquiry"),
        FarmServiceRequest("srv_2", ServiceRequestType.RENTAL, "Power Tiller (12 HP)", "₹1,200 / day · 7 km · Confirm availability", "Krishnagiri", "Open for enquiry"),
        FarmServiceRequest("srv_3", ServiceRequestType.LABOUR, "Bargur Field Team (5 workers)", "Transplanting & weeding · Contact for rates", "Krishnagiri", "Request only"),
        FarmServiceRequest("srv_4", ServiceRequestType.LABOUR, "Hosur Harvest Team (8 workers)", "Paddy & vegetable harvesting · Confirm dates", "Krishnagiri", "Request only"),
        FarmServiceRequest("srv_5", ServiceRequestType.TRANSPORT, "Bargur → Krishnagiri Mandi", "2 shared load slots · 13 Dec 2026", "Krishnagiri", "2 slots open", 2),
        FarmServiceRequest("srv_6", ServiceRequestType.TRANSPORT, "Hosur → Market Yard", "1 shared load slot · 14 Dec 2026", "Krishnagiri", "1 slot open", 3),
        FarmServiceRequest("srv_7", ServiceRequestType.GROUP_BUYING, "Paddy CO 51 Bulk Seed Order", "8 farmers interested · No funds collected in app", "Krishnagiri", "Coordinating", 8),
        FarmServiceRequest("srv_8", ServiceRequestType.GROUP_BUYING, "Organic Neem Oil Group Order", "5 farmers interested · Confirm shop discount", "Krishnagiri", "Coordinating", 5)
    )

    val agriOfficers = listOf(
        AgriOfficer("off_tn_1", "Joint Director of Agriculture Office", "District Agriculture Office · Krishnagiri", "Krishnagiri", "https://www.tnagrisnet.tn.gov.in/", "11 Dec 2026 (demo)"),
        AgriOfficer("off_tn_2", "Assistant Director of Agriculture (Bargur)", "Block Extension Office · Bargur", "Krishnagiri", "https://www.tnagrisnet.tn.gov.in/", "11 Dec 2026 (demo)"),
        AgriOfficer("off_tn_3", "Krishi Vigyan Kendra (KVK) Krishnagiri", "Regional Farm Science & Soil Testing Centre", "Krishnagiri", "https://kvk.icar.gov.in/", "11 Dec 2026 (demo)")
    )

    val initialAiMessages = listOf(
        AiChatMessage(
            id = "ai_welcome",
            conversationId = "conv_1",
            isUser = false,
            text = "Vanakkam! Ask me about Tamil Nadu farming schemes, how to prepare your document checklist, comparing input costs, or seasonal paddy planning. Always confirm official rules and crop treatments with qualified local officers.",
            sources = listOf("tnagrisnet.tn.gov.in", "pmfby.gov.in"),
            safetyNote = "AI guidance only — never a substitute for an Agricultural Officer or veterinarian.",
            timestamp = "Today"
        )
    )

    val savedAiAnswers = listOf(
        SavedAiAnswer("sav_ai_1", "Questions to ask my agriculture officer", "Ask about certified seed lot numbers, district-notified PMFBY cutoff dates, and soil test lab sample instructions.", listOf("tnagrisnet.tn.gov.in"), "Saved today"),
        SavedAiAnswer("sav_ai_2", "How to compare seed prices fairly", "Normalize prices to the same pack weight (e.g. per kg) and add round-trip travel cost before choosing a shop.", listOf("Thulir Price Guide"), "Saved yesterday")
    )

    val notifications = listOf(
        AppNotification("not_1", BiText("Scheme reminder", "திட்ட நினைவூட்டல்"), BiText("Review your saved Micro-irrigation document checklist.", "சேமித்த நுண்ணீர் பாசன ஆவணப் பட்டியலைச் சரிபார்க்கவும்."), "Today", 20),
        AppNotification("not_2", BiText("Price updated", "விலை புதுப்பிக்கப்பட்டது"), BiText("Organic Neem Oil 1 L sample rates updated across 3 shops.", "வேப்பெண்ணெய் 1 லிட்டர் மாதிரி விலைகள் புதுப்பிக்கப்பட்டன."), "2 hours ago", 40),
        AppNotification("not_3", BiText("New mentor answer", "வழிகாட்டி பதில்"), BiText("Meena replied to your paddy nursery question.", "உங்கள் நெல் நாற்றங்கால் கேள்விக்கு மீனா பதிலளித்தார்."), "Yesterday", 48),
        AppNotification("not_4", BiText("Offline ready", "ஆஃப்லைன் தயார்"), BiText("Your saved schemes and crop guides are cached locally.", "உங்கள் சேமித்த திட்டங்கள் உள்ளூரில் சேமிக்கப்பட்டுள்ளன."), "Yesterday", 90)
    )

    val verificationTickets = listOf(
        VerificationTicket("ver_1", "mnt_meena", "Meena · Mentor", "Mentor", "12 yrs paddy cultivation reference (pending review)"),
        VerificationTicket("ver_2", "shop_1", "Green Agro Centre", "Shop", "Shop registration reference (pending review)"),
        VerificationTicket("ver_3", "seller_muthu", "Muthu · Farmer", "Farmer", "Village land record checklist confirmed")
    )

    val moderationReports = listOf(
        ModerationReportItem("rep_034", "Listing", "lst_tomato_1", "Report #034 · Suspicious advance payment request"),
        ModerationReportItem("rep_035", "Shop Price", "pr_3", "Report #035 · Outdated neem oil shop price"),
        ModerationReportItem("rep_036", "Community", "post_2", "Report #036 · Off-topic promotional comment")
    )
}
