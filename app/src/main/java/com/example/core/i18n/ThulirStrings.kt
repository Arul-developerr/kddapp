package com.example.core.i18n

enum class AppLocale(val code: String) {
    TAMIL("ta"),
    ENGLISH("en");

    companion object {
        fun fromCode(raw: String): AppLocale =
            entries.firstOrNull { it.code.equals(raw, ignoreCase = true) } ?: ENGLISH
    }
}

data class BiText(val en: String, val ta: String) {
    fun get(locale: AppLocale): String = if (locale == AppLocale.TAMIL) ta else en
}

object ThulirText {
    fun pick(locale: AppLocale, en: String, ta: String): String =
        if (locale == AppLocale.TAMIL) ta else en

    val demoDisclaimer = BiText(
        en = "Illustrative sample dataset · Confirm current details with official portals",
        ta = "மாதிரி தரவு · அதிகாரப்பூர்வ தளங்களில் தற்போதைய விவரங்களை உறுதிசெய்யவும்"
    )
    val noGovAffiliation = BiText(
        en = "Thulir is an independent farmer platform and is not affiliated with any government agency.",
        ta = "துளிர் ஒரு சுயாதீன விவசாயி தளம்; எந்த அரசுத் துறையுடனும் இணைக்கப்படவில்லை."
    )
    val noPaymentDisclaimer = BiText(
        en = "Payments and logistics happen directly between parties outside Thulir. Inspect before paying.",
        ta = "பணப் பரிவர்த்தனை மற்றும் போக்குவரத்து நேரடியாக நடைபெறும். பணம் செலுத்தும் முன் சரிபார்க்கவும்."
    )
    val offlineSaved = BiText(
        en = "Saved locally for offline access",
        ta = "இணையம் இல்லாமல் பயன்படுத்த சேமிக்கப்பட்டது"
    )
    val greetingPrefix = BiText(en = "Vanakkam", ta = "வணக்கம்")
}
