package com.example.feature.onboarding

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.credentials.CredentialManager
import com.example.R
import com.example.core.designsystem.CinematicScaffold
import com.example.core.designsystem.EditorialHero
import com.example.core.designsystem.GlassFieldCard
import com.example.core.designsystem.LimeButton
import com.example.core.designsystem.NotoTamilFontFamily
import com.example.core.designsystem.OtpSixCellInput
import com.example.core.designsystem.SecondaryForestButton
import com.example.core.designsystem.StatusPill
import com.example.core.designsystem.ThulirChoiceChip
import com.example.core.designsystem.ThulirColors
import com.example.core.designsystem.ThulirField
import com.example.core.designsystem.VignetteCardRow
import com.example.core.i18n.AppLocale
import com.example.core.i18n.ThulirText
import com.example.data.fixtures.ThulirSeedData
import com.example.data.remote.GoogleAuthHelper
import com.example.domain.model.UserRole
import com.example.navigation.ScreenIds
import com.example.presentation.ThulirAppState
import com.example.presentation.ThulirViewModel
import kotlinx.coroutines.delay

@Composable
fun OnboardingScreenHost(
    screenId: Int,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    when (screenId) {
        ScreenIds.SPLASH -> SplashScreen001(state, onNavigate)
        ScreenIds.LANGUAGE_SELECTION -> LanguageSelectionScreen002(state, viewModel, onNavigate, onBack)
        ScreenIds.WELCOME -> WelcomeScreen003(state, onNavigate, onBack)
        ScreenIds.PHONE_LOGIN -> PhoneLoginScreen004(state, viewModel, onNavigate, onBack)
        ScreenIds.OTP_VERIFICATION -> OtpVerificationScreen005(state, viewModel, onNavigate, onBack)
        ScreenIds.ROLE_SELECTION -> RoleSelectionScreen006(state, viewModel, onNavigate, onBack)
        ScreenIds.LOCATION_SETUP -> LocationSetupScreen007(state, viewModel, onNavigate, onBack)
        ScreenIds.FARM_PROFILE_SETUP -> FarmProfileSetupScreen008(state, viewModel, onNavigate, onBack)
        ScreenIds.CROP_SELECTION -> CropSelectionScreen009(state, viewModel, onNavigate, onBack)
    }
}

@Composable
private fun SplashScreen001(
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit
) {
    val locale = state.profile.locale
    LaunchedEffect(state.initialized, state.profile.onboardingComplete) {
        if (state.initialized && state.profile.onboardingComplete) {
            delay(450)
            onNavigate(ScreenIds.HOME_DASHBOARD, "")
        }
    }

    CinematicScaffold(
        screenTag = "screen_001",
        showTopBar = false,
        showDemoBanner = true,
        demoBannerText = ThulirText.noGovAffiliation.get(locale),
        bottomCta = {
            LimeButton(
                text = ThulirText.pick(locale, "Get started", "தொடங்கவும்"),
                onClick = {
                    val next = if (state.profile.onboardingComplete) ScreenIds.HOME_DASHBOARD else ScreenIds.LANGUAGE_SELECTION
                    onNavigate(next, "")
                },
                tag = "cta_001_get_started"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(88.dp)
                    .clip(CircleShape)
                    .background(Brush.radialGradient(listOf(ThulirColors.RaisedGreenStart, ThulirColors.ForestDeep)))
                    .border(1.5.dp, ThulirColors.AccentLime.copy(alpha = 0.6f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.Eco,
                    contentDescription = "Thulir sprout emblem",
                    tint = ThulirColors.LimeStart,
                    modifier = Modifier.size(44.dp)
                )
            }
            Spacer(Modifier.height(20.dp))
            Text(
                text = "துளிர்",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontFamily = NotoTamilFontFamily,
                    color = ThulirColors.AccentLime,
                    fontSize = 30.sp
                )
            )
            Text(
                text = "THULIR",
                style = MaterialTheme.typography.displayMedium.copy(
                    fontSize = 42.sp,
                    letterSpacing = 3.sp,
                    color = ThulirColors.IvoryText
                )
            )
            Spacer(Modifier.height(10.dp))
            Text(
                text = ThulirText.pick(
                    locale,
                    "Rooted in agriculture.\nGrowing with technology.",
                    "வேளாண்மையில் வேரூன்றி.\nதொழில்நுட்பத்துடன் வளர்ந்து."
                ),
                style = MaterialTheme.typography.bodyLarge,
                color = ThulirColors.SageSecondary,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(14.dp))
            StatusPill(
                text = ThulirText.pick(locale, "Learn · Buy · Grow · Sell", "கற்க · வாங்க · வளர்க்க · விற்க"),
                isGold = true
            )
        }
    }
}

@Composable
private fun LanguageSelectionScreen002(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    CinematicScaffold(
        screenTag = "screen_002",
        showBack = true,
        showActions = false,
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = ThulirText.pick(locale, "Continue", "தொடரவும்"),
                onClick = { onNavigate(ScreenIds.WELCOME, "") },
                tag = "cta_002_continue"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
        ) {
            EditorialHero(
                eyebrow = ThulirText.pick(locale, "Welcome to Thulir", "துளிருக்கு வரவேற்கிறோம்"),
                title = ThulirText.pick(locale, "Language selection", "மொழித் தேர்வு"),
                subtitle = ThulirText.pick(locale, "Choose the language you feel at home in.", "உங்களுக்கு வசதியான மொழியைத் தேர்வுசெய்யவும்."),
                progressFraction = 0.2f
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                VignetteCardRow(
                    title = "தமிழ்",
                    subtitle = "Tamil · தமிழ்நாடு விவசாயிகளுக்கு",
                    icon = Icons.Filled.CheckCircle,
                    selected = locale == AppLocale.TAMIL,
                    tag = "lang_option_ta",
                    onClick = { viewModel.setLocale(AppLocale.TAMIL) }
                )
                VignetteCardRow(
                    title = "English",
                    subtitle = "English · Bilingual labels supported",
                    icon = Icons.Filled.CheckCircle,
                    selected = locale == AppLocale.ENGLISH,
                    tag = "lang_option_en",
                    onClick = { viewModel.setLocale(AppLocale.ENGLISH) }
                )
                Spacer(Modifier.height(8.dp))
                Image(
                    painter = painterResource(id = R.drawable.img_vignette_farm_1797010623399),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(175.dp)
                        .clip(RoundedCornerShape(22.dp))
                )
            }
        }
    }
}

@Composable
private fun WelcomeScreen003(
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    CinematicScaffold(
        screenTag = "screen_003",
        showBack = true,
        showActions = false,
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = ThulirText.pick(locale, "Start your journey", "உங்கள் பயணத்தைத் தொடங்கவும்"),
                onClick = { onNavigate(ScreenIds.PHONE_LOGIN, "") },
                tag = "cta_003_start"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
        ) {
            EditorialHero(
                eyebrow = ThulirText.pick(locale, "Welcome to Thulir", "துளிர் அறிமுகம்"),
                title = ThulirText.pick(locale, "Every seed holds a future.", "ஒவ்வொரு விதையிலும் ஒரு எதிர்காலம்."),
                subtitle = ThulirText.pick(locale, "Independent farmer support for Tamil Nadu.", "தமிழ்நாடு விவசாயிகளுக்கான சுயாதீன தளம்."),
                progressFraction = 0.35f
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                VignetteCardRow(
                    title = ThulirText.pick(locale, "Find support", "அரசுத் திட்ட உதவி"),
                    subtitle = ThulirText.pick(locale, "Discover verified schemes & prepare checklists", "உங்கள் பண்ணைக்கான திட்டங்களைக் கண்டறியவும்"),
                    icon = Icons.Filled.AccountBalance,
                    imageRes = R.drawable.img_vignette_schemes_1797010623150,
                    onClick = {}
                )
                VignetteCardRow(
                    title = ThulirText.pick(locale, "Grow together", "ஒன்றாக வளருங்கள்"),
                    subtitle = ThulirText.pick(locale, "Learn from Tamil Nadu farmers and mentors", "அனுபவமிக்க விவசாயிகளிடம் கற்றுக்கொள்ளுங்கள்"),
                    icon = Icons.Filled.Groups,
                    imageRes = R.drawable.img_vignette_farm_1797010623399,
                    onClick = {}
                )
                VignetteCardRow(
                    title = ThulirText.pick(locale, "Trade with confidence", "நம்பிக்கையுடன் வர்த்தகம்"),
                    subtitle = ThulirText.pick(locale, "Compare nearby input prices and reach buyers", "அருகிலுள்ள கடை விலைகளை ஒப்பிட்டு விற்கவும்"),
                    icon = Icons.Filled.Storefront,
                    imageRes = R.drawable.img_vignette_market_1797010622815,
                    onClick = {}
                )
            }
        }
    }
}

@Composable
private fun PhoneLoginScreen004(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    var phone by remember { mutableStateOf(state.pendingPhoneNumber) }
    var phoneError by remember { mutableStateOf<String?>(null) }
    var googleLoading by remember { mutableStateOf(false) }
    var authError by remember { mutableStateOf<String?>(null) }

    CinematicScaffold(
        screenTag = "screen_004",
        showBack = true,
        showActions = false,
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = ThulirText.pick(locale, "Send OTP (Preview)", "OTP அனுப்பவும் (மாதிரி)"),
                onClick = {
                    val digits = phone.filter { it.isDigit() }
                    if (digits.length < 10) {
                        phoneError = ThulirText.pick(locale, "Enter a valid 10-digit Indian mobile number.", "சரியான 10 இலக்க கைபேசி எண்ணை உள்ளிடவும்.")
                    } else {
                        phoneError = null
                        viewModel.setPendingPhone(phone)
                        onNavigate(ScreenIds.OTP_VERIFICATION, "")
                    }
                },
                tag = "cta_004_send_otp"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
        ) {
            EditorialHero(
                eyebrow = ThulirText.pick(locale, "Sign in", "உள்நுழைவு"),
                title = ThulirText.pick(locale, "Phone number login", "கைபேசி எண் உள்நுழைவு"),
                subtitle = ThulirText.pick(locale, "Continue with preview OTP or Google Sign-In for cloud sync.", "மாதிரி OTP அல்லது கிளவுட் ஒத்திசைவுக்கு Google மூலம் தொடரவும்."),
                progressFraction = 0.5f
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                ThulirField(
                    label = ThulirText.pick(locale, "Mobile number", "கைபேசி எண்"),
                    value = phone,
                    onValueChange = { phone = it; phoneError = null },
                    placeholder = "+91 98765 43210",
                    error = phoneError,
                    keyboardType = KeyboardType.Phone,
                    tag = "input_phone_number"
                )
                GlassFieldCard {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(Icons.Filled.VerifiedUser, contentDescription = null, tint = ThulirColors.InkPrimary)
                        Column {
                            Text(
                                text = ThulirText.pick(locale, "Privacy protection", "தனியுரிமை பாதுகாப்பு"),
                                style = MaterialTheme.typography.titleMedium,
                                color = ThulirColors.InkPrimary
                            )
                            Text(
                                text = ThulirText.pick(locale, "Your number is never shared without your explicit consent.", "உங்கள் அனுமதியின்றி உங்கள் எண் பகிரப்படாது."),
                                style = MaterialTheme.typography.bodyMedium,
                                color = ThulirColors.InkMuted
                            )
                        }
                    }
                }
                SecondaryForestButton(
                    text = if (googleLoading) "Signing in..." else ThulirText.pick(locale, "Sign in with Google (Cloud Sync)", "Google மூலம் உள்நுழையவும் (கிளவுட்)"),
                    onClick = {
                        if (!googleLoading) {
                            googleLoading = true
                            authError = null
                            GoogleAuthHelper.onGoogleSignInClicked(
                                context = context,
                                credentialManager = credentialManager,
                                onAuthSuccess = {
                                    googleLoading = false
                                    viewModel.onGoogleSignInSuccess()
                                    onNavigate(ScreenIds.ROLE_SELECTION, "")
                                },
                                onAuthError = { msg ->
                                    googleLoading = false
                                    authError = msg
                                },
                                scope = scope,
                                onAuthCancelled = {
                                    googleLoading = false
                                }
                            )
                        }
                    },
                    tag = "google_sign_in_button"
                )
                if (authError != null) {
                    Text(
                        text = authError.orEmpty(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFFFB4AB)
                    )
                }
            }
        }
    }
}

@Composable
private fun OtpVerificationScreen005(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    var otp by remember { mutableStateOf("123456") }
    var otpError by remember { mutableStateOf<String?>(null) }
    var cooldown by remember { mutableIntStateOf(24) }

    LaunchedEffect(cooldown) {
        if (cooldown > 0) {
            delay(1000)
            cooldown -= 1
        }
    }

    CinematicScaffold(
        screenTag = "screen_005",
        showBack = true,
        showActions = false,
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = ThulirText.pick(locale, "Verify number", "எண்ணை உறுதிப்படுத்து"),
                onClick = {
                    if (otp.length != 6) {
                        otpError = ThulirText.pick(locale, "Enter all 6 digits to continue.", "தொடர 6 இலக்க குறியீட்டை உள்ளிடவும்.")
                    } else if (otp == "000000") {
                        otpError = ThulirText.pick(locale, "Code expired or incorrect. Try 123456 in preview mode.", "குறியீடு தவறானது. மாதிரி பயன்முறையில் 123456 பயன்படுத்தவும்.")
                    } else {
                        otpError = null
                        onNavigate(ScreenIds.ROLE_SELECTION, "")
                    }
                },
                tag = "cta_005_verify"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
        ) {
            EditorialHero(
                eyebrow = ThulirText.pick(locale, "Verification", "சரிபார்ப்பு"),
                title = ThulirText.pick(locale, "OTP verification", "OTP சரிபார்ப்பு"),
                subtitle = ThulirText.pick(locale, "Enter the six-digit code for ${state.profile.phoneMasked}", "${state.profile.phoneMasked} எண்ணுக்கான 6 இலக்க குறியீடு"),
                progressFraction = 0.62f
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                OtpSixCellInput(value = otp, onValueChange = { otp = it; otpError = null })
                if (otpError != null) {
                    Text(otpError.orEmpty(), color = Color(0xFFFFB4AB), style = MaterialTheme.typography.bodyMedium)
                }
                GlassFieldCard {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(Icons.Filled.NotificationsNone, contentDescription = null, tint = ThulirColors.InkPrimary)
                        Column {
                            Text(
                                text = ThulirText.pick(locale, "Preview only", "முன்னோட்டம் மட்டும்"),
                                style = MaterialTheme.typography.titleMedium,
                                color = ThulirColors.InkPrimary
                            )
                            Text(
                                text = ThulirText.pick(locale, "No SMS has been sent. Use 123456 to continue local demo.", "SMS அனுப்பப்படவில்லை. தொடர 123456 பயன்படுத்தவும்."),
                                style = MaterialTheme.typography.bodyMedium,
                                color = ThulirColors.InkMuted
                            )
                        }
                    }
                }
                SecondaryForestButton(
                    text = if (cooldown > 0) "Resend code in 00:${cooldown.toString().padStart(2, '0')}" else "Resend preview code",
                    onClick = {
                        if (cooldown == 0) {
                            cooldown = 30
                            otp = "123456"
                            viewModel.showMessage("Preview code refreshed: 123456")
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun RoleSelectionScreen006(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    CinematicScaffold(
        screenTag = "screen_006",
        showBack = true,
        showActions = false,
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = ThulirText.pick(locale, "Continue", "தொடரவும்"),
                onClick = { onNavigate(ScreenIds.LOCATION_SETUP, "") },
                tag = "cta_006_continue"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
        ) {
            EditorialHero(
                eyebrow = ThulirText.pick(locale, "Your role", "உங்கள் பங்கு"),
                title = ThulirText.pick(locale, "How will you use Thulir?", "துளிரை எவ்வாறு பயன்படுத்துவீர்கள்?"),
                subtitle = ThulirText.pick(locale, "Choose your primary account role. Admin access is never self-assigned.", "உங்கள் முதன்மை பங்கைத் தேர்வுசெய்யவும்."),
                progressFraction = 0.72f
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                val roles = listOf(
                    Triple(UserRole.FARMER, Icons.Filled.Eco, ThulirText.pick(locale, "Grow, buy and sell", "சாகுபடி, வாங்கல் மற்றும் விற்பனை")),
                    Triple(UserRole.MENTOR, Icons.Filled.School, ThulirText.pick(locale, "Share farming knowledge", "விவசாய அறிவைப் பகிரவும்")),
                    Triple(UserRole.BUYER, Icons.Filled.Person, ThulirText.pick(locale, "Source local produce", "உள்ளூர் விளைபொருட்களை வாங்கவும்")),
                    Triple(UserRole.SHOP, Icons.Filled.Storefront, ThulirText.pick(locale, "Update prices and stock", "கடை விலை மற்றும் இருப்பைப் புதுப்பிக்கவும்"))
                )
                roles.forEach { (role, icon, desc) ->
                    VignetteCardRow(
                        title = role.label(locale),
                        subtitle = desc,
                        icon = icon,
                        selected = state.profile.role == role,
                        tag = "role_option_${role.name.lowercase()}",
                        onClick = { viewModel.selectRole(role) }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun LocationSetupScreen007(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    val context = LocalContext.current
    var district by remember { mutableStateOf(state.profile.district) }
    var village by remember { mutableStateOf(state.profile.village) }
    var gpsStatus by remember { mutableStateOf(ThulirText.pick(locale, "Manual entry active (GPS optional)", "கைமுறை உள்ளீடு செயலில் (GPS விருப்பத்தேர்வு)")) }

    val locLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        gpsStatus = if (granted) {
            ThulirText.pick(locale, "Coarse GPS enabled · Bargur, Krishnagiri", "GPS இயக்கப்பட்டது · பர்கூர், கிருஷ்ணகிரி")
        } else {
            ThulirText.pick(locale, "Location permission denied · Manual district saved", "அனுமதி மறுக்கப்பட்டது · கைமுறை மாவட்டம் பயன்படுத்தப்படுகிறது")
        }
    }

    CinematicScaffold(
        screenTag = "screen_007",
        showBack = true,
        showActions = false,
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = ThulirText.pick(locale, "Save location", "இடத்தைச் சேமிக்கவும்"),
                onClick = {
                    viewModel.updateLocation(district, village)
                    val next = if (state.profile.role == UserRole.FARMER) ScreenIds.FARM_PROFILE_SETUP else {
                        viewModel.finishOnboarding()
                        if (state.profile.role == UserRole.SHOP) ScreenIds.ROLE_DASHBOARD else ScreenIds.HOME_DASHBOARD
                    }
                    onNavigate(next, "")
                },
                tag = "cta_007_save_location"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
        ) {
            EditorialHero(
                eyebrow = ThulirText.pick(locale, "Location", "இருப்பிடம்"),
                title = ThulirText.pick(locale, "Location setup", "இருப்பிட அமைப்பு"),
                subtitle = ThulirText.pick(locale, "Find services close to your farm. Only coarse locality is saved.", "உங்கள் பண்ணைக்கு அருகிலுள்ள சேவைகளைக் கண்டறியவும்."),
                progressFraction = 0.82f
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ThulirField(
                    label = ThulirText.pick(locale, "State", "மாநிலம்"),
                    value = "Tamil Nadu",
                    onValueChange = {}
                )
                Text(
                    text = ThulirText.pick(locale, "Select Tamil Nadu district", "மாவட்டத்தைத் தேர்வுசெய்யவும்"),
                    style = MaterialTheme.typography.labelMedium,
                    color = ThulirColors.SageSecondary
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ThulirSeedData.tamilNaduDistricts.take(6).forEach { dist ->
                        ThulirChoiceChip(
                            label = dist,
                            selected = district.equals(dist, ignoreCase = true),
                            onClick = { district = dist }
                        )
                    }
                }
                ThulirField(
                    label = ThulirText.pick(locale, "Village / Town", "கிராமம் / நகரம்"),
                    value = village,
                    onValueChange = { village = it },
                    placeholder = "Bargur",
                    tag = "input_village"
                )
                GlassFieldCard(onClick = {
                    val hasPerm = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED
                    if (hasPerm) {
                        gpsStatus = "Coarse GPS verified · $village, $district"
                    } else {
                        locLauncher.launch(Manifest.permission.ACCESS_COARSE_LOCATION)
                    }
                }) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(Icons.Filled.LocationOn, contentDescription = null, tint = ThulirColors.InkPrimary)
                        Column {
                            Text(
                                text = ThulirText.pick(locale, "Use GPS or enter manually", "GPS அல்லது கைமுறை உள்ளீடு"),
                                style = MaterialTheme.typography.titleMedium,
                                color = ThulirColors.InkPrimary
                            )
                            Text(gpsStatus, style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun FarmProfileSetupScreen008(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    var farmName by remember { mutableStateOf("Green Valley Farm") }
    var acresText by remember { mutableStateOf("2.5") }
    var tenure by remember { mutableStateOf("Owned") }
    var irrigation by remember { mutableStateOf("Borewell / drip") }
    var error by remember { mutableStateOf<String?>(null) }

    CinematicScaffold(
        screenTag = "screen_008",
        showBack = true,
        showActions = false,
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = ThulirText.pick(locale, "Continue", "தொடரவும்"),
                onClick = {
                    val acres = acresText.toDoubleOrNull()
                    if (farmName.isBlank() || acres == null || acres <= 0.0) {
                        error = ThulirText.pick(locale, "Enter a farm name and positive land size in acres.", "பண்ணை பெயர் மற்றும் சரியான ஏக்கர் அளவை உள்ளிடவும்.")
                    } else {
                        error = null
                        viewModel.savePrimaryFarm(farmName, acres, tenure, irrigation)
                        onNavigate(ScreenIds.CROP_SELECTION, "")
                    }
                },
                tag = "cta_008_continue"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
        ) {
            EditorialHero(
                eyebrow = ThulirText.pick(locale, "Your farm", "உங்கள் பண்ணை"),
                title = ThulirText.pick(locale, "Farm profile setup", "பண்ணை விவரம்"),
                subtitle = ThulirText.pick(locale, "Tell us about your land. You can edit this later.", "உங்கள் நில விவரங்களைப் பதிவு செய்யவும்."),
                progressFraction = 0.90f
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ThulirField(
                    label = ThulirText.pick(locale, "Farm name", "பண்ணை பெயர்"),
                    value = farmName,
                    onValueChange = { farmName = it },
                    tag = "input_farm_name"
                )
                ThulirField(
                    label = ThulirText.pick(locale, "Land size (acres)", "நில அளவு (ஏக்கர்)"),
                    value = acresText,
                    onValueChange = { acresText = it; error = null },
                    error = error,
                    keyboardType = KeyboardType.Decimal,
                    tag = "input_farm_acres"
                )
                Text(ThulirText.pick(locale, "Land access", "நில உரிமை"), style = MaterialTheme.typography.labelMedium, color = ThulirColors.SageSecondary)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Owned", "Leased", "Shared family").forEach { opt ->
                        ThulirChoiceChip(label = opt, selected = tenure == opt, onClick = { tenure = opt })
                    }
                }
                Text(ThulirText.pick(locale, "Irrigation", "நீர்ப்பாசனம்"), style = MaterialTheme.typography.labelMedium, color = ThulirColors.SageSecondary)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Borewell / drip", "Canal", "Rainfed", "Open well").forEach { opt ->
                        ThulirChoiceChip(label = opt, selected = irrigation == opt, onClick = { irrigation = opt })
                    }
                }
            }
        }
    }
}

@Composable
private fun CropSelectionScreen009(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    CinematicScaffold(
        screenTag = "screen_009",
        showBack = true,
        showActions = false,
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = ThulirText.pick(locale, "Finish setup", "அமைப்பை முடிக்கவும்"),
                onClick = {
                    viewModel.finishOnboarding()
                    onNavigate(ScreenIds.HOME_DASHBOARD, "")
                },
                tag = "cta_009_finish"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
        ) {
            EditorialHero(
                eyebrow = ThulirText.pick(locale, "Final step", "இறுதிப் படி"),
                title = ThulirText.pick(locale, "Crop selection", "பயிர் தேர்வு"),
                subtitle = ThulirText.pick(locale, "Choose the crops you grow or want to learn about.", "நீங்கள் சாகுபடி செய்யும் பயிர்களைத் தேர்வுசெய்யவும்."),
                progressFraction = 1.0f
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                ThulirSeedData.cropOptions.forEach { (crop, sub) ->
                    val selected = state.profile.crops.contains(crop)
                    VignetteCardRow(
                        title = crop,
                        subtitle = sub.get(locale),
                        icon = Icons.Filled.Eco,
                        selected = selected,
                        tag = "crop_option_${crop.lowercase()}",
                        onClick = { viewModel.toggleCropSelection(crop) }
                    )
                }
            }
        }
    }
}
