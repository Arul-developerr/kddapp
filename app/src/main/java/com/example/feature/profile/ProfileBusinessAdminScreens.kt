package com.example.feature.profile

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.speech.tts.TextToSpeech
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.credentials.CredentialManager
import com.example.core.designsystem.CinematicScaffold
import com.example.core.designsystem.DockTab
import com.example.core.designsystem.EditorialHero
import com.example.core.designsystem.GlassFieldCard
import com.example.core.designsystem.LimeButton
import com.example.core.designsystem.SecondaryForestButton
import com.example.core.designsystem.SmartBanner
import com.example.core.designsystem.StatusPill
import com.example.core.designsystem.ThulirChoiceChip
import com.example.core.designsystem.ThulirColors
import com.example.core.designsystem.ThulirField
import com.example.core.designsystem.VignetteCardRow
import com.example.core.i18n.AppLocale
import com.example.core.i18n.ThulirText
import com.example.data.remote.GoogleAuthHelper
import com.example.domain.engine.PaiseFinanceEngine
import com.example.domain.model.ListingStatus
import com.example.domain.model.OfferStatus
import com.example.navigation.ScreenIds
import com.example.presentation.ThulirAppState
import com.example.presentation.ThulirViewModel
import java.util.Locale

@Composable
fun ProfileBusinessAdminScreenHost(
    screenId: Int,
    argId: String,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    when (screenId) {
        // Module 12: Profile & Settings (085-092)
        ScreenIds.PROFILE -> ProfileScreen085(state, viewModel, onNavigate, onSelectTab, onBack)
        ScreenIds.EDIT_PROFILE -> EditProfileScreen086(state, viewModel, onBack)
        ScreenIds.VERIFICATION -> VerificationScreen087(state, viewModel, onBack)
        ScreenIds.LANGUAGE_SETTINGS -> LanguageSettingsScreen088(state, viewModel, onBack)
        ScreenIds.NOTIFICATION_SETTINGS -> NotificationSettingsScreen089(state, viewModel, onBack)
        ScreenIds.OFFLINE_DOWNLOADS -> OfflineDownloadsScreen090(state, viewModel, onBack)
        ScreenIds.PRIVACY_SECURITY -> PrivacySecurityScreen091(state, viewModel, onNavigate, onBack)
        ScreenIds.HELP_CENTRE -> HelpCentreScreen092(state, onNavigate, onBack)

        // Module 13: Shop Owner & Buyer Business (093-097)
        ScreenIds.ROLE_DASHBOARD -> RoleDashboardScreen093(state, onNavigate, onSelectTab, onBack)
        ScreenIds.MANAGE_SHOP -> ManageShopScreen094(state, viewModel, onBack)
        ScreenIds.UPDATE_PRICES -> UpdatePricesScreen095(state, viewModel, onBack)
        ScreenIds.MANAGE_OFFERS -> ManageOffersScreen096(state, viewModel, onBack)
        ScreenIds.BUSINESS_VERIFICATION -> BusinessVerificationScreen097(state, viewModel, onBack)

        // Module 14: Protected Admin Workspace (098-103)
        ScreenIds.ADMIN_DASHBOARD,
        ScreenIds.ADMIN_USER_VERIFICATION,
        ScreenIds.ADMIN_SCHEME_MANAGEMENT,
        ScreenIds.ADMIN_LISTING_MODERATION,
        ScreenIds.ADMIN_REPORTED_CONTENT,
        ScreenIds.ADMIN_ANALYTICS -> AdminProtectedHost(screenId, state, viewModel, onNavigate, onBack)
    }
}

@Composable
private fun ProfileScreen085(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember { CredentialManager.create(context) }
    val p = state.profile

    CinematicScaffold(
        screenTag = "screen_085",
        showBack = true,
        activeTab = DockTab.HOME,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") },
        onSelectTab = onSelectTab
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = p.role.label(p.locale).uppercase(),
                title = p.displayName,
                subtitle = "${p.village}, ${p.district} · ${p.verificationStatus}"
            )

            SmartBanner {
                Text(
                    if (p.isGoogleSignedIn) "Google Cloud Sync Connected" else "Offline / Local Preview Mode",
                    style = MaterialTheme.typography.titleMedium,
                    color = ThulirColors.IvoryText
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    if (p.isGoogleSignedIn) "Your profile, checklists, farms, and ledger sync securely with Firestore."
                    else "Sign in with Google to enable durable cloud backup across devices.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = ThulirColors.SageSecondary
                )
                if (!p.isGoogleSignedIn) {
                    Spacer(Modifier.height(10.dp))
                    LimeButton(
                        text = "Sign in with Google",
                        onClick = {
                            GoogleAuthHelper.onGoogleSignInClicked(
                                context = context,
                                credentialManager = credentialManager,
                                onAuthSuccess = { viewModel.onGoogleSignInSuccess() },
                                onAuthError = { err -> viewModel.showMessage(err) },
                                scope = scope
                            )
                        },
                        tag = "profile_google_signin_btn"
                    )
                }
            }

            VignetteCardRow("Edit Profile", "Update name, district, village & contact consent", icon = Icons.Filled.Person, tag = "nav_edit_profile") {
                onNavigate(ScreenIds.EDIT_PROFILE, "")
            }
            VignetteCardRow("Role Verification", "Current status: ${p.verificationStatus}", icon = Icons.Filled.VerifiedUser, tag = "nav_verification") {
                onNavigate(ScreenIds.VERIFICATION, "")
            }
            VignetteCardRow("Language & Read-Aloud", "Current: ${if (p.locale == AppLocale.TAMIL) "தமிழ்" else "English"}", icon = Icons.Filled.Language, tag = "nav_language") {
                onNavigate(ScreenIds.LANGUAGE_SETTINGS, "")
            }
            VignetteCardRow("Notification Preferences", "Choose alerts & Android notification permission", icon = Icons.Filled.Notifications, tag = "nav_notif_settings") {
                onNavigate(ScreenIds.NOTIFICATION_SETTINGS, "")
            }
            VignetteCardRow("Offline Downloads & Low-Data", "${state.offlineDownloads.size} saved copies on device", icon = Icons.Filled.CloudDownload, tag = "nav_offline") {
                onNavigate(ScreenIds.OFFLINE_DOWNLOADS, "")
            }
            VignetteCardRow("Privacy & Security", "Blocked users, consent toggles, sign out & deletion", icon = Icons.Filled.Security, tag = "nav_privacy") {
                onNavigate(ScreenIds.PRIVACY_SECURITY, "")
            }
            VignetteCardRow("Shop Owner & Buyer Workspace", "Manage shop prices, buyer offers & business profile", icon = Icons.Filled.BusinessCenter, tag = "nav_business") {
                onNavigate(ScreenIds.ROLE_DASHBOARD, "")
            }
            VignetteCardRow("Help Centre", "FAQs, trust rules & support references", icon = Icons.Filled.Help, tag = "nav_help") {
                onNavigate(ScreenIds.HELP_CENTRE, "")
            }
            VignetteCardRow(
                title = "Admin Moderation Workspace",
                subtitle = if (p.isAdminClaim) "Verified admin claim active" else "Protected · Admin account required",
                badge = if (p.isAdminClaim) "Authorized" else "Restricted",
                icon = Icons.Filled.AdminPanelSettings,
                tag = "nav_admin"
            ) {
                onNavigate(ScreenIds.ADMIN_DASHBOARD, "")
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun EditProfileScreen086(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onBack: () -> Unit
) {
    var name by remember { mutableStateOf(state.profile.displayName) }
    var district by remember { mutableStateOf(state.profile.district) }
    var village by remember { mutableStateOf(state.profile.village) }
    var contactConsent by remember { mutableStateOf(state.profile.contactConsent) }

    CinematicScaffold(
        screenTag = "screen_086",
        showBack = true,
        showActions = false,
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = "Save Profile Changes",
                onClick = {
                    viewModel.updateProfileSafe(name, district, village, contactConsent)
                    onBack()
                },
                tag = "save_profile_btn"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "ACCOUNT DETAILS",
                title = "Edit Profile",
                subtitle = "Role and verification badge are protected server-side and read-only here."
            )
            GlassFieldCard {
                Text("Read-Only Account Security", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                Text("Role: ${state.profile.role.displayEn}", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                Text("Verification: ${state.profile.verificationStatus}", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
            }
            ThulirField("Display name", name, { name = it }, tag = "edit_name_input")
            ThulirField("District", district, { district = it }, tag = "edit_district_input")
            ThulirField("Village / Town", village, { village = it }, tag = "edit_village_input")
            GlassFieldCard {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Consented listing contact", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                        Text("Allow verified counterparties to request contact after in-app chat.", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                    }
                    Switch(checked = contactConsent, onCheckedChange = { contactConsent = it })
                }
            }
        }
    }
}

@Composable
private fun VerificationScreen087(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onBack: () -> Unit
) {
    var summary by remember { mutableStateOf("") }
    CinematicScaffold(
        screenTag = "screen_087",
        showBack = true,
        showActions = false,
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = "Submit for Admin Review",
                onClick = {
                    viewModel.submitVerificationRequest(state.profile.role.displayEn, summary)
                    onBack()
                },
                tag = "submit_verification_btn"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "TRUST & SAFETY",
                title = "Account Verification",
                subtitle = "Current status: ${state.profile.verificationStatus}. Never upload Aadhaar numbers or bank passbooks."
            )
            GlassFieldCard {
                StatusPill(text = "No Aadhaar / Bank Upload Required", isWarning = true)
                Spacer(Modifier.height(6.dp))
                Text(
                    "Provide your FPO membership, local mandi registration, or village cooperative reference for manual verification review.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = ThulirColors.InkPrimary
                )
            }
            ThulirField(
                label = "Reference details",
                value = summary,
                onValueChange = { summary = it },
                placeholder = "e.g., Krishnagiri Mango Growers FPO member #214",
                singleLine = false,
                tag = "verification_summary_input"
            )
        }
    }
}

@Composable
private fun LanguageSettingsScreen088(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var ttsReady by remember { mutableStateOf(false) }
    val tts = remember {
        var instance: TextToSpeech? = null
        instance = TextToSpeech(context) { status ->
            ttsReady = status == TextToSpeech.SUCCESS
        }
        instance
    }
    DisposableEffect(Unit) {
        onDispose { tts.shutdown() }
    }

    CinematicScaffold(
        screenTag = "screen_088",
        showBack = true,
        showActions = false,
        onBack = onBack
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "LANGUAGE & ACCESSIBILITY",
                title = ThulirText.pick(state.profile.locale, "Language & Read-Aloud", "மொழி மற்றும் வாசிப்பு"),
                subtitle = "Changes apply immediately across the app and persist locally."
            )

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                ThulirChoiceChip("தமிழ் (Tamil)", state.profile.locale == AppLocale.TAMIL, { viewModel.setLocale(AppLocale.TAMIL) })
                ThulirChoiceChip("English", state.profile.locale == AppLocale.ENGLISH, { viewModel.setLocale(AppLocale.ENGLISH) })
            }

            GlassFieldCard {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Read-Aloud (Text-to-Speech)", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                        Text("Uses on-device Android TTS engine for voice guidance.", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                    }
                    Switch(checked = state.profile.readAloudEnabled, onCheckedChange = { viewModel.toggleReadAloud(it) })
                }
                Spacer(Modifier.height(10.dp))
                SecondaryForestButton(
                    text = "Test Read-Aloud Sample",
                    onClick = {
                        if (ttsReady) {
                            val targetLocale = if (state.profile.locale == AppLocale.TAMIL) Locale("ta", "IN") else Locale("en", "IN")
                            tts.language = targetLocale
                            val sample = if (state.profile.locale == AppLocale.TAMIL) "வணக்கம். துளிர் விவசாயி தளம் உங்களை வரவேற்கிறது."
                            else "Vanakkam. Welcome to Thulir farmer platform."
                            tts.speak(sample, TextToSpeech.QUEUE_FLUSH, null, "thulir_tts_sample")
                            viewModel.showMessage("Playing TTS sample")
                        } else {
                            viewModel.showMessage("On-device TTS voice is initializing or unavailable.")
                        }
                    },
                    tag = "test_tts_btn"
                )
            }
        }
    }
}

@Composable
private fun NotificationSettingsScreen089(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var osPermGranted by remember {
        mutableStateOf(
            Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
                ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED
        )
    }
    val notifLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        osPermGranted = granted
        viewModel.showMessage(if (granted) "System notifications enabled" else "In-app inbox remains active without OS alert permission")
    }

    CinematicScaffold(
        screenTag = "screen_089",
        showBack = true,
        showActions = false,
        onBack = onBack
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "ALERTS & REMINDERS",
                title = "Notification Settings",
                subtitle = "Control which reminders appear in your inbox and system tray."
            )

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !osPermGranted) {
                SmartBanner {
                    Text("Android Notification Permission", style = MaterialTheme.typography.titleMedium, color = ThulirColors.IvoryText)
                    Text("Optional: allow system alerts for scheme deadlines and weather watches.", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.SageSecondary)
                    Spacer(Modifier.height(8.dp))
                    LimeButton(
                        text = "Allow Notifications",
                        onClick = { notifLauncher.launch(Manifest.permission.POST_NOTIFICATIONS) },
                        tag = "request_post_notifications_btn"
                    )
                }
            }

            state.notificationPrefs.forEach { (key, enabled) ->
                GlassFieldCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(key, style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                        Switch(checked = enabled, onCheckedChange = { viewModel.toggleNotificationPref(key, it) })
                    }
                }
            }
        }
    }
}

@Composable
private fun OfflineDownloadsScreen090(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onBack: () -> Unit
) {
    CinematicScaffold(
        screenTag = "screen_090",
        showBack = true,
        showActions = false,
        onBack = onBack
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "OFFLINE CACHE · ROOM",
                title = "Offline Downloads",
                subtitle = "Saved schemes and crop guides stay readable without mobile internet."
            )

            GlassFieldCard {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Low-Data Mode", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                        Text("Reduce background media loading on 2G/3G connections.", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                    }
                    Switch(checked = state.profile.lowDataMode, onCheckedChange = { viewModel.toggleLowDataMode(it) })
                }
            }

            if (state.offlineDownloads.isEmpty()) {
                GlassFieldCard {
                    Text("No saved offline items yet.", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                    Text("Bookmark any government scheme or crop guide to store an offline copy here.", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                }
            } else {
                state.offlineDownloads.forEach { item ->
                    GlassFieldCard {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                StatusPill(text = item.kind)
                                Spacer(Modifier.height(4.dp))
                                Text(item.title, style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                                Text("Checked: ${item.sourceCheckedAt}", style = MaterialTheme.typography.labelMedium, color = ThulirColors.InkMuted)
                            }
                            IconButton(onClick = { viewModel.removeOfflineDownload(item.itemId) }) {
                                Icon(Icons.Filled.Delete, contentDescription = "Remove offline copy", tint = ThulirColors.InkMuted)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PrivacySecurityScreen091(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember { CredentialManager.create(context) }

    var showPhone by remember { mutableStateOf(state.profile.contactConsent) }
    var preciseLoc by remember { mutableStateOf(state.profile.sharePreciseLocation) }
    var allowVoice by remember { mutableStateOf(state.profile.allowVoiceInput) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Request Account Deletion?") },
            text = { Text("This clears local Room data on this device and signs you out. Cloud account deletion requests are logged for compliance.") },
            confirmButton = {
                TextButton(onClick = {
                    showDeleteDialog = false
                    GoogleAuthHelper.signOut(credentialManager, scope) {
                        viewModel.onSignedOut()
                    }
                    onNavigate(ScreenIds.WELCOME, "")
                }) { Text("Confirm Deletion & Sign Out") }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) { Text("Cancel") }
            }
        )
    }

    CinematicScaffold(
        screenTag = "screen_091",
        showBack = true,
        showActions = false,
        onBack = onBack
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "PRIVACY & SECURITY",
                title = "Your Data Controls",
                subtitle = "No Aadhaar or bank details collected. Manage consent, blocked users, and sign-out here."
            )

            GlassFieldCard {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Consented phone reveal", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                    Switch(checked = showPhone, onCheckedChange = { showPhone = it })
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Coarse location for distance", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                    Switch(checked = preciseLoc, onCheckedChange = { preciseLoc = it })
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Allow voice microphone input", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                    Switch(checked = allowVoice, onCheckedChange = { allowVoice = it })
                }
                Spacer(Modifier.height(8.dp))
                LimeButton(
                    text = "Save Privacy Preferences",
                    onClick = { viewModel.updatePrivacySettings(showPhone, preciseLoc, allowVoice) },
                    tag = "save_privacy_btn"
                )
            }

            if (state.blockedUserUids.isNotEmpty()) {
                GlassFieldCard {
                    Text("Blocked Users (${state.blockedUserUids.size})", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                    Spacer(Modifier.height(6.dp))
                    state.blockedUserUids.forEach { uid ->
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text(uid, style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                            TextButton(onClick = { viewModel.unblockUser(uid) }) { Text("Unblock") }
                        }
                    }
                }
            }

            SecondaryForestButton(
                text = "Sign Out & Clear Private Cache",
                onClick = {
                    GoogleAuthHelper.signOut(credentialManager, scope) {
                        viewModel.onSignedOut()
                    }
                },
                tag = "privacy_sign_out_btn"
            )

            SecondaryForestButton(
                text = "Request Account & Data Deletion",
                onClick = { showDeleteDialog = true },
                tag = "request_account_delete_btn"
            )
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun HelpCentreScreen092(
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    CinematicScaffold(
        screenTag = "screen_092",
        showBack = true,
        showActions = false,
        onBack = onBack
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "SUPPORT & TRUST RULES",
                title = "Help Centre",
                subtitle = "How Thulir keeps farmer data honest and safe."
            )
            GlassFieldCard {
                Text("1. Independent Platform", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                Text(ThulirText.noGovAffiliation.get(state.profile.locale), style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                Spacer(Modifier.height(10.dp))
                Text("2. Direct Off-App Settlement", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                Text(ThulirText.noPaymentDisclaimer.get(state.profile.locale), style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                Spacer(Modifier.height(10.dp))
                Text("3. Zero Sensitive ID Uploads", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                Text("Document checklists store local checkboxes only — never upload Aadhaar or bank passbooks.", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
            }
            LimeButton(
                text = "Ask Thulir AI Assistant",
                onClick = { onNavigate(ScreenIds.AI_ASSISTANT, "") },
                tag = "help_to_ai_btn"
            )
        }
    }
}

// --- Module 13: Shop Owner & Buyer Business (093-097) ---

@Composable
private fun RoleDashboardScreen093(
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    val ownShop = state.shops.first()
    CinematicScaffold(
        screenTag = "screen_093",
        showBack = true,
        activeTab = DockTab.MARKET,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") },
        onSelectTab = onSelectTab
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "BUSINESS WORKSPACE",
                title = ownShop.name,
                subtitle = "${ownShop.village}, ${ownShop.district} · ${if (ownShop.verified) "Verified Shop" else "Unverified"}"
            )

            VignetteCardRow("Manage Shop Profile", "Edit shop details (resets verification on material change)", icon = Icons.Filled.Storefront, tag = "biz_manage_shop") {
                onNavigate(ScreenIds.MANAGE_SHOP, "")
            }
            VignetteCardRow("Update Input SKU Prices", "Publish timestamped shop quotes for nearby comparison", icon = Icons.Filled.BusinessCenter, tag = "biz_update_prices") {
                onNavigate(ScreenIds.UPDATE_PRICES, "")
            }
            VignetteCardRow("Manage Buyer Offers", "Accept, counter, or reject active produce offers", icon = Icons.Filled.VerifiedUser, tag = "biz_manage_offers") {
                onNavigate(ScreenIds.MANAGE_OFFERS, "")
            }
            VignetteCardRow("Business Verification", "Submit agri-dealer license reference for review", icon = Icons.Filled.Lock, tag = "biz_verification") {
                onNavigate(ScreenIds.BUSINESS_VERIFICATION, "")
            }
        }
    }
}

@Composable
private fun ManageShopScreen094(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onBack: () -> Unit
) {
    val shop = state.shops.first()
    var name by remember { mutableStateOf(shop.name) }
    var district by remember { mutableStateOf(shop.district) }
    var village by remember { mutableStateOf(shop.village) }
    var categories by remember { mutableStateOf(shop.categories) }

    CinematicScaffold(
        screenTag = "screen_094",
        showBack = true,
        showActions = false,
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = "Save Shop Details",
                onClick = {
                    viewModel.updateShopProfile(name, district, village, categories)
                    onBack()
                },
                tag = "save_shop_profile_btn"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "SHOP PROFILE",
                title = "Manage Shop",
                subtitle = "Material edits to shop name or location reset verification status until re-reviewed."
            )
            ThulirField("Shop name", name, { name = it }, tag = "shop_name_input")
            ThulirField("District", district, { district = it }, tag = "shop_district_input")
            ThulirField("Village / Town", village, { village = it }, tag = "shop_village_input")
            ThulirField("Input categories", categories, { categories = it }, tag = "shop_categories_input")
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun UpdatePricesScreen095(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onBack: () -> Unit
) {
    var selectedSkuId by remember { mutableStateOf(state.skus.first().skuId) }
    var priceRupees by remember { mutableStateOf("475") }
    var inStock by remember { mutableStateOf(true) }

    CinematicScaffold(
        screenTag = "screen_095",
        showBack = true,
        showActions = false,
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = "Publish Timestamped Price",
                onClick = {
                    val v = priceRupees.toDoubleOrNull() ?: 0.0
                    viewModel.updateShopSkuPrice(selectedSkuId, v, inStock)
                },
                tag = "publish_shop_price_btn"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "SHOP PRICE UPDATES",
                title = "Update Exact SKU Price",
                subtitle = "Quotes carry an automatic fresh timestamp and appear immediately in Price Comparison."
            )

            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                state.skus.forEach { sku ->
                    ThulirChoiceChip(sku.name, selectedSkuId == sku.skuId, { selectedSkuId = sku.skuId })
                }
            }

            ThulirField("Pack price (₹)", priceRupees, { priceRupees = it }, "475", keyboardType = KeyboardType.Decimal, tag = "shop_sku_price_input")
            ThulirChoiceChip(if (inStock) "In stock today" else "Out of stock", inStock, { inStock = !inStock })
        }
    }
}

@Composable
private fun ManageOffersScreen096(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onBack: () -> Unit
) {
    CinematicScaffold(
        screenTag = "screen_096",
        showBack = true,
        showActions = false,
        onBack = onBack
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "OFFER PIPELINE",
                title = "Manage Offers",
                subtitle = "Accepting an offer atomically deducts listing quantity and records an agreed trade (off-app settlement)."
            )

            state.offers.forEach { off ->
                GlassFieldCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(off.listingTitle, style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary, modifier = Modifier.weight(1f))
                        StatusPill(text = off.status.name, isGold = off.status == OfferStatus.ACCEPTED, isError = off.status == OfferStatus.REJECTED)
                    }
                    Text("${off.buyerName} · ${off.quantity} ${off.unit} @ ${PaiseFinanceEngine.formatInr(off.pricePaise)}", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                    if (off.status == OfferStatus.PENDING || off.status == OfferStatus.COUNTERED) {
                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            LimeButton(
                                text = "Accept",
                                onClick = { viewModel.acceptOffer(off.id) },
                                modifier = Modifier.weight(1f),
                                tag = "biz_accept_offer_${off.id}"
                            )
                            SecondaryForestButton(
                                text = "Reject",
                                onClick = { viewModel.rejectOffer(off.id) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BusinessVerificationScreen097(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onBack: () -> Unit
) {
    var licenseRef by remember { mutableStateOf("") }
    CinematicScaffold(
        screenTag = "screen_097",
        showBack = true,
        showActions = false,
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = "Submit Business Reference",
                onClick = {
                    viewModel.submitVerificationRequest("Agri Shop / Buyer", licenseRef)
                    onBack()
                },
                tag = "submit_biz_verification_btn"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "BUSINESS TRUST",
                title = "Business Verification",
                subtitle = "Provide fertilizer/seed dealer license reference number for admin verification."
            )
            ThulirField("Dealer license / GST reference", licenseRef, { licenseRef = it }, "e.g., TN-AGRI-SEED-2026-441", tag = "biz_license_input")
        }
    }
}

// --- Module 14: Strictly Guarded Admin Workspace (098-103) ---

@Composable
private fun AdminProtectedHost(
    screenId: Int,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    // Hard UI + ViewModel + Firestore rules guard: unauthorized users NEVER see admin tools
    if (!state.profile.isAdminClaim) {
        CinematicScaffold(
            screenTag = "screen_${screenId.toString().padStart(3, '0')}_denied",
            showBack = true,
            showActions = false,
            onBack = onBack
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                EditorialHero(
                    eyebrow = "PROTECTED ADMIN ROUTE",
                    title = "Access Denied",
                    subtitle = "This moderation workspace requires a verified administrator account."
                )
                GlassFieldCard {
                    StatusPill(text = "403 · Admin Claim Required", isError = true)
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Sign in with an authorized administrator Google account to review verifications, publish verified schemes, or moderate reports.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = ThulirColors.InkPrimary
                    )
                }
                LimeButton(
                    text = "Return to Home",
                    onClick = { onNavigate(ScreenIds.HOME_DASHBOARD, "") },
                    tag = "admin_denied_return_btn"
                )
            }
        }
        return
    }

    when (screenId) {
        ScreenIds.ADMIN_DASHBOARD -> AdminDashboard098(state, onNavigate, onBack)
        ScreenIds.ADMIN_USER_VERIFICATION -> AdminUserVerification099(state, viewModel, onBack)
        ScreenIds.ADMIN_SCHEME_MANAGEMENT -> AdminSchemeManagement100(state, viewModel, onBack)
        ScreenIds.ADMIN_LISTING_MODERATION -> AdminListingModeration101(state, viewModel, onBack)
        ScreenIds.ADMIN_REPORTED_CONTENT -> AdminReportedContent102(state, viewModel, onBack)
        ScreenIds.ADMIN_ANALYTICS -> AdminAnalytics103(state, onBack)
    }
}

@Composable
private fun AdminDashboard098(
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    CinematicScaffold(screenTag = "screen_098", showBack = true, showActions = false, onBack = onBack) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "ADMIN WORKSPACE · AUDITED",
                title = "Moderation Hub",
                subtitle = "Every moderation action is appended to the audit trail."
            )
            VignetteCardRow("Verification Queue", "${state.verificationTickets.count { it.status == "PENDING" }} pending requests", icon = Icons.Filled.VerifiedUser, tag = "admin_nav_verif") {
                onNavigate(ScreenIds.ADMIN_USER_VERIFICATION, "")
            }
            VignetteCardRow("Scheme Management", "Publish verified schemes with https:// source URLs", icon = Icons.Filled.AdminPanelSettings, tag = "admin_nav_schemes") {
                onNavigate(ScreenIds.ADMIN_SCHEME_MANAGEMENT, "")
            }
            VignetteCardRow("Listing Moderation", "${state.listings.size} listings · Hide or restore", icon = Icons.Filled.Storefront, tag = "admin_nav_listings") {
                onNavigate(ScreenIds.ADMIN_LISTING_MODERATION, "")
            }
            VignetteCardRow("Reported Content", "${state.reports.count { it.status == "OPEN" }} open reports", icon = Icons.Filled.Security, tag = "admin_nav_reports") {
                onNavigate(ScreenIds.ADMIN_REPORTED_CONTENT, "")
            }
            VignetteCardRow("Prototype Analytics & Audit", "Inspect audit log & export CSV summary", icon = Icons.Filled.BusinessCenter, tag = "admin_nav_analytics") {
                onNavigate(ScreenIds.ADMIN_ANALYTICS, "")
            }
        }
    }
}

@Composable
private fun AdminUserVerification099(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onBack: () -> Unit
) {
    CinematicScaffold(screenTag = "screen_099", showBack = true, showActions = false, onBack = onBack) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(eyebrow = "ADMIN QUEUE", title = "User Verification", subtitle = "Approve or reject role badge applications with audit reason.")
            state.verificationTickets.forEach { t ->
                GlassFieldCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("${t.name} (${t.roleLabel})", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                        StatusPill(text = t.status, isGold = t.status == "APPROVED", isError = t.status == "REJECTED")
                    }
                    Text(t.evidenceSummary, style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                    if (t.status == "PENDING") {
                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            LimeButton("Approve", { viewModel.adminDecideVerification(t.id, true, "Reference verified") }, Modifier.weight(1f), tag = "admin_approve_${t.id}")
                            SecondaryForestButton("Reject", { viewModel.adminDecideVerification(t.id, false, "Insufficient reference") }, Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminSchemeManagement100(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onBack: () -> Unit
) {
    var titleEn by remember { mutableStateOf("") }
    var titleTa by remember { mutableStateOf("") }
    var authority by remember { mutableStateOf("Tamil Nadu Agriculture Department") }
    var sourceUrl by remember { mutableStateOf("https://www.tnagrisnet.tn.gov.in") }

    CinematicScaffold(
        screenTag = "screen_100",
        showBack = true,
        showActions = false,
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = "Publish Verified Scheme",
                onClick = {
                    if (viewModel.adminPublishScheme(titleEn, titleTa, authority, sourceUrl)) {
                        titleEn = ""
                        titleTa = ""
                    }
                },
                tag = "admin_publish_scheme_btn"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(eyebrow = "SCHEME CMS", title = "Scheme Management", subtitle = "Official https:// source URL is mandatory before publishing.")
            ThulirField("English title", titleEn, { titleEn = it }, "e.g., TN Solar Pump Subsidy", tag = "admin_scheme_title_en")
            ThulirField("Tamil title", titleTa, { titleTa = it }, "தமிழ் தலைப்பு", tag = "admin_scheme_title_ta")
            ThulirField("Department authority", authority, { authority = it })
            ThulirField("Official https:// source URL", sourceUrl, { sourceUrl = it }, tag = "admin_scheme_url")
        }
    }
}

@Composable
private fun AdminListingModeration101(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onBack: () -> Unit
) {
    CinematicScaffold(screenTag = "screen_101", showBack = true, showActions = false, onBack = onBack) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(eyebrow = "MARKET SAFETY", title = "Listing Moderation", subtitle = "Hide policy-violating listings or restore reviewed items.")
            state.listings.forEach { lst ->
                GlassFieldCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(lst.title, style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary, modifier = Modifier.weight(1f))
                        StatusPill(text = lst.status.name, isError = lst.status == ListingStatus.HIDDEN)
                    }
                    Text("${lst.sellerName} · ${lst.district}", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                    Spacer(Modifier.height(8.dp))
                    val isHidden = lst.status == ListingStatus.HIDDEN
                    SecondaryForestButton(
                        text = if (isHidden) "Restore Listing" else "Hide Listing",
                        onClick = { viewModel.adminModerateListing(lst.id, !isHidden, "Admin review action") }
                    )
                }
            }
        }
    }
}

@Composable
private fun AdminReportedContent102(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onBack: () -> Unit
) {
    CinematicScaffold(screenTag = "screen_102", showBack = true, showActions = false, onBack = onBack) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(eyebrow = "SAFETY REPORTS", title = "Reported Content", subtitle = "Resolve or dismiss community and marketplace reports.")
            state.reports.forEach { rep ->
                GlassFieldCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(rep.targetType, style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                        StatusPill(text = rep.status, isWarning = rep.status == "OPEN")
                    }
                    Text(rep.summary, style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                    if (rep.status == "OPEN") {
                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            LimeButton("Resolve", { viewModel.adminResolveReport(rep.id, "RESOLVED") }, Modifier.weight(1f))
                            SecondaryForestButton("Dismiss", { viewModel.adminResolveReport(rep.id, "DISMISSED") }, Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminAnalytics103(
    state: ThulirAppState,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    CinematicScaffold(
        screenTag = "screen_103",
        showBack = true,
        showActions = false,
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = "Share Audit Log CSV",
                onClick = {
                    val csv = buildString {
                        appendLine("Metric,Value")
                        appendLine("Schemes,${state.schemes.size}")
                        appendLine("Listings,${state.listings.size}")
                        appendLine("OpenReports,${state.reports.count { it.status == "OPEN" }}")
                        appendLine("AuditEntries,${state.auditLogs.size}")
                    }
                    val intent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/csv"
                        putExtra(Intent.EXTRA_TEXT, csv)
                    }
                    context.startActivity(Intent.createChooser(intent, "Share Analytics CSV"))
                },
                tag = "admin_export_csv_btn"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(eyebrow = "PROTOTYPE METRICS", title = "Analytics & Audit Log", subtitle = "Counts reflect current local + synced dataset (labeled illustrative where seeded).")
            GlassFieldCard {
                Text("Schemes: ${state.schemes.size} · Listings: ${state.listings.size}", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                Text("Offers: ${state.offers.size} · Agreed Trades: ${state.agreedTrades.size}", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                Text("Open Reports: ${state.reports.count { it.status == "OPEN" }}", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
            }
            Text("Audit Trail", style = MaterialTheme.typography.titleMedium, color = ThulirColors.IvoryText)
            state.auditLogs.forEach { entry ->
                GlassFieldCard {
                    Text(entry, style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkPrimary)
                }
            }
        }
    }
}
