package com.example.navigation

import kotlinx.serialization.Serializable

@Serializable
data class ScreenRoute(
    val screenId: Int,
    val argId: String = ""
) {
    val testTag: String
        get() = "screen_${screenId.toString().padStart(3, '0')}"
}

object ScreenIds {
    // Module 1: Onboarding & Authentication (001-009)
    const val SPLASH = 1
    const val LANGUAGE_SELECTION = 2
    const val WELCOME = 3
    const val PHONE_LOGIN = 4
    const val OTP_VERIFICATION = 5
    const val ROLE_SELECTION = 6
    const val LOCATION_SETUP = 7
    const val FARM_PROFILE_SETUP = 8
    const val CROP_SELECTION = 9

    // Module 2: Home & Discovery (010-014)
    const val HOME_DASHBOARD = 10
    const val GLOBAL_SEARCH = 11
    const val NOTIFICATIONS = 12
    const val ALL_SERVICES = 13
    const val DAILY_BRIEFING = 14

    // Module 3: Government Schemes (015-022)
    const val SCHEME_DISCOVERY = 15
    const val SCHEME_FILTERS = 16
    const val SCHEME_DETAILS = 17
    const val ELIGIBILITY_QUESTIONNAIRE = 18
    const val ELIGIBILITY_RESULTS = 19
    const val DOCUMENT_CHECKLIST = 20
    const val SAVED_SCHEMES = 21
    const val PERSONAL_APPLICATION_TRACKER = 22

    // Module 4: Marketplace (023-037)
    const val MARKETPLACE_HOME = 23
    const val PRODUCE_LISTINGS = 24
    const val SEED_LISTINGS = 25
    const val CATTLE_LISTINGS = 26
    const val EQUIPMENT_LISTINGS = 27
    const val PRODUCE_DETAILS = 28
    const val SEED_DETAILS = 29
    const val CATTLE_DETAILS = 30
    const val EQUIPMENT_DETAILS = 31
    const val CREATE_LISTING = 32
    const val LISTING_PREVIEW = 33
    const val MY_LISTINGS = 34
    const val BUYER_OFFERS = 35
    const val SAVED_LISTINGS = 36
    const val SELLER_PROFILE = 37

    // Module 5: Price Comparison (038-043)
    const val PRICE_COMPARISON_HOME = 38
    const val PRODUCT_SEARCH_RESULTS = 39
    const val SHOP_COMPARISON = 40
    const val PRODUCT_PRICE_HISTORY = 41
    const val SHOP_DETAILS = 42
    const val TRUE_COST_CALCULATOR = 43

    // Module 6: Community & Messaging (044-052)
    const val COMMUNITY_FEED = 44
    const val CROP_GROUPS = 45
    const val GROUP_DETAILS = 46
    const val CREATE_POST = 47
    const val QUESTION_DETAILS = 48
    const val MENTOR_DISCOVERY = 49
    const val MENTOR_PROFILE = 50
    const val MESSAGES = 51
    const val PRIVATE_CHAT = 52

    // Module 7: My Farm (053-059)
    const val FARM_OVERVIEW = 53
    const val ADD_FARM = 54
    const val FARM_DETAILS = 55
    const val CROP_CALENDAR = 56
    const val ACTIVITY_PLANNER = 57
    const val ADD_FARM_ACTIVITY = 58
    const val HARVEST_PLANNING = 59

    // Module 8: Weather & Advisory (060-065)
    const val WEATHER_DASHBOARD = 60
    const val DETAILED_FORECAST = 61
    const val WEATHER_ALERTS = 62
    const val CROP_GUIDE = 63
    const val SOIL_HEALTH_GUIDE = 64
    const val PEST_ALERTS = 65

    // Module 9: Mandi & Finance (066-074)
    const val MANDI_DASHBOARD = 66
    const val CROP_PRICE_TRENDS = 67
    const val MARKET_COMPARISON = 68
    const val SMART_SELLING_CALCULATOR = 69
    const val FINANCE_DASHBOARD = 70
    const val ADD_EXPENSE = 71
    const val ADD_INCOME = 72
    const val PROFIT_REPORT = 73
    const val LOAN_INSURANCE_GUIDE = 74

    // Module 10: Farm Services (075-080)
    const val SERVICES_DIRECTORY = 75
    const val EQUIPMENT_RENTAL = 76
    const val LABOUR_FINDER = 77
    const val TRANSPORT_SHARING = 78
    const val GROUP_BUYING = 79
    const val AGRI_OFFICER_DIRECTORY = 80

    // Module 11: Thulir AI & Voice (081-084)
    const val AI_ASSISTANT = 81
    const val VOICE_INTERACTION = 82
    const val CONVERSATION_HISTORY = 83
    const val SAVED_ANSWERS = 84

    // Module 12: Profile & Settings (085-092)
    const val PROFILE = 85
    const val EDIT_PROFILE = 86
    const val VERIFICATION = 87
    const val LANGUAGE_SETTINGS = 88
    const val NOTIFICATION_SETTINGS = 89
    const val OFFLINE_DOWNLOADS = 90
    const val PRIVACY_SECURITY = 91
    const val HELP_CENTRE = 92

    // Module 13: Shop Owner & Buyer Business (093-097)
    const val ROLE_DASHBOARD = 93
    const val MANAGE_SHOP = 94
    const val UPDATE_PRICES = 95
    const val MANAGE_OFFERS = 96
    const val BUSINESS_VERIFICATION = 97

    // Module 14: Protected Admin Workspace (098-103)
    const val ADMIN_DASHBOARD = 98
    const val ADMIN_USER_VERIFICATION = 99
    const val ADMIN_SCHEME_MANAGEMENT = 100
    const val ADMIN_LISTING_MODERATION = 101
    const val ADMIN_REPORTED_CONTENT = 102
    const val ADMIN_ANALYTICS = 103
}
