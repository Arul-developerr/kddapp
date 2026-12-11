package com.example.feature.schemes

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.designsystem.CinematicScaffold
import com.example.core.designsystem.DockTab
import com.example.core.designsystem.EditorialHero
import com.example.core.designsystem.GlassFieldCard
import com.example.core.designsystem.LimeButton
import com.example.core.designsystem.SecondaryForestButton
import com.example.core.designsystem.StatusPill
import com.example.core.designsystem.ThulirChoiceChip
import com.example.core.designsystem.ThulirColors
import com.example.core.designsystem.ThulirField
import com.example.core.designsystem.VignetteCardRow
import com.example.core.i18n.ThulirText
import com.example.domain.model.BenefitType
import com.example.domain.model.EligibilityInput
import com.example.domain.model.EligibilityMatchStatus
import com.example.domain.model.SchemeLevel
import com.example.navigation.ScreenIds
import com.example.presentation.SchemeFilterState
import com.example.presentation.ThulirAppState
import com.example.presentation.ThulirViewModel

@Composable
fun SchemesScreenHost(
    screenId: Int,
    argId: String,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    when (screenId) {
        ScreenIds.SCHEME_DISCOVERY -> SchemeDiscoveryScreen015(state, viewModel, onNavigate, onSelectTab, onBack)
        ScreenIds.SCHEME_FILTERS -> SchemeFiltersScreen016(state, viewModel, onBack)
        ScreenIds.SCHEME_DETAILS -> SchemeDetailsScreen017(argId, state, viewModel, onNavigate, onBack)
        ScreenIds.ELIGIBILITY_QUESTIONNAIRE -> EligibilityQuestionnaireScreen018(state, viewModel, onNavigate, onBack)
        ScreenIds.ELIGIBILITY_RESULTS -> EligibilityResultsScreen019(state, onNavigate, onBack)
        ScreenIds.DOCUMENT_CHECKLIST -> DocumentChecklistScreen020(argId, state, viewModel, onNavigate, onBack)
        ScreenIds.SAVED_SCHEMES -> SavedSchemesScreen021(state, viewModel, onNavigate, onSelectTab, onBack)
        ScreenIds.PERSONAL_APPLICATION_TRACKER -> PersonalApplicationTrackerScreen022(state, viewModel, onNavigate, onBack)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SchemeDiscoveryScreen015(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    val f = state.schemeFilter
    val filtered = remember(state.schemes, f) {
        state.schemes.filter { s ->
            (f.level == null || s.level == f.level) &&
                (f.benefitType == null || s.benefitType == f.benefitType) &&
                (f.cropQuery.isBlank() || s.title.en.contains(f.cropQuery, true) || s.rules.any { r -> r.allowedCrops.any { it.contains(f.cropQuery, true) } })
        }
    }

    CinematicScaffold(
        screenTag = "screen_015",
        activeTab = DockTab.SCHEMES,
        showDemoBanner = true,
        demoBannerText = ThulirText.noGovAffiliation.get(locale),
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") },
        onSelectTab = onSelectTab,
        bottomCta = {
            LimeButton(
                text = ThulirText.pick(locale, "Check my eligibility", "எனது தகுதியைச் சரிபார்க்கவும்"),
                onClick = { onNavigate(ScreenIds.ELIGIBILITY_QUESTIONNAIRE, "") },
                tag = "cta_015_check_eligibility"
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
                eyebrow = ThulirText.pick(locale, "Government schemes", "அரசுத் திட்டங்கள்"),
                title = ThulirText.pick(locale, "Scheme discovery", "திட்டங்களைக் கண்டறியவும்"),
                subtitle = ThulirText.pick(locale, "Tamil Nadu & central support sorted by nearest verified deadline.", "தமிழ்நாடு மற்றும் மத்திய அரசு ஆதரவு திட்டங்கள்.")
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    ThulirChoiceChip("Filters", f.level != null || f.benefitType != null, { onNavigate(ScreenIds.SCHEME_FILTERS, "") })
                    ThulirChoiceChip("Saved (${state.savedSchemeIds.size})", false, { onNavigate(ScreenIds.SAVED_SCHEMES, "") })
                    ThulirChoiceChip("My Tracker (${state.applications.size})", false, { onNavigate(ScreenIds.PERSONAL_APPLICATION_TRACKER, "") })
                }

                if (filtered.isEmpty()) {
                    GlassFieldCard {
                        Text("No schemes match current filters", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                        Spacer(Modifier.height(8.dp))
                        LimeButton("Reset filters", onClick = { viewModel.updateSchemeFilter(SchemeFilterState()) })
                    }
                } else {
                    filtered.forEach { scheme ->
                        val saved = state.savedSchemeIds.contains(scheme.id)
                        val readyCount = state.checklists[scheme.id]?.size ?: 0
                        GlassFieldCard(onClick = { onNavigate(ScreenIds.SCHEME_DETAILS, scheme.id) }) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    StatusPill(text = if (scheme.level == SchemeLevel.STATE) "Tamil Nadu" else "Central")
                                    if (scheme.isDemo) StatusPill(text = "Sample", isWarning = true)
                                }
                                IconButton(onClick = { viewModel.toggleSaveScheme(scheme.id) }) {
                                    Icon(
                                        imageVector = if (saved) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                                        contentDescription = "Save scheme",
                                        tint = ThulirColors.InkPrimary
                                    )
                                }
                            }
                            Text(scheme.title.get(locale), style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                            Text(scheme.authority, style = MaterialTheme.typography.labelMedium, color = ThulirColors.InkMuted)
                            Spacer(Modifier.height(4.dp))
                            Text(scheme.deadlineDisplay.get(locale), style = MaterialTheme.typography.bodyMedium, color = ThulirColors.WarningOnIvory)
                            Text(
                                text = "Checklist: $readyCount of ${scheme.documentKeys.size} ready · Checked ${scheme.sourceCheckedAt}",
                                style = MaterialTheme.typography.labelMedium,
                                color = ThulirColors.InkMuted
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SchemeFiltersScreen016(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    var level by remember { mutableStateOf(state.schemeFilter.level) }
    var benefit by remember { mutableStateOf(state.schemeFilter.benefitType) }
    var crop by remember { mutableStateOf(state.schemeFilter.cropQuery) }

    CinematicScaffold(
        screenTag = "screen_016",
        onBack = onBack,
        showActions = false,
        bottomCta = {
            LimeButton(
                text = ThulirText.pick(locale, "Show matching schemes", "பொருந்தும் திட்டங்களைக் காட்டு"),
                onClick = {
                    viewModel.updateSchemeFilter(SchemeFilterState(level, benefit, crop))
                    onBack()
                },
                tag = "cta_016_apply"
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
                eyebrow = "Filters",
                title = ThulirText.pick(locale, "Scheme filters", "திட்ட வடிகட்டிகள்"),
                subtitle = ThulirText.pick(locale, "Narrow the list to what matters.", "தேவையான திட்டங்களை மட்டும் வடிகட்டவும்.")
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text("Scheme level", style = MaterialTheme.typography.titleMedium, color = ThulirColors.IvoryText)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ThulirChoiceChip("All", level == null, { level = null })
                    ThulirChoiceChip("Tamil Nadu", level == SchemeLevel.STATE, { level = SchemeLevel.STATE })
                    ThulirChoiceChip("Central", level == SchemeLevel.CENTRAL, { level = SchemeLevel.CENTRAL })
                }
                Text("Benefit type", style = MaterialTheme.typography.titleMedium, color = ThulirColors.IvoryText)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    ThulirChoiceChip("All", benefit == null, { benefit = null })
                    ThulirChoiceChip("Subsidy", benefit == BenefitType.SUBSIDY, { benefit = BenefitType.SUBSIDY })
                    ThulirChoiceChip("Insurance", benefit == BenefitType.INSURANCE, { benefit = BenefitType.INSURANCE })
                    ThulirChoiceChip("Credit", benefit == BenefitType.CREDIT, { benefit = BenefitType.CREDIT })
                }
                ThulirField(
                    label = "Crop filter (optional)",
                    value = crop,
                    onValueChange = { crop = it },
                    placeholder = "Paddy, Tomato..."
                )
                SecondaryForestButton(
                    text = "Reset all filters",
                    onClick = {
                        level = null; benefit = null; crop = ""
                        viewModel.updateSchemeFilter(SchemeFilterState())
                    }
                )
            }
        }
    }
}

@Composable
private fun SchemeDetailsScreen017(
    schemeId: String,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    val context = LocalContext.current
    val scheme = state.schemes.firstOrNull { it.id == schemeId } ?: state.schemes.first()
    val saved = state.savedSchemeIds.contains(scheme.id)

    CinematicScaffold(
        screenTag = "screen_017",
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") },
        bottomCta = {
            LimeButton(
                text = ThulirText.pick(locale, "Check eligibility", "தகுதியைச் சரிபார்க்கவும்"),
                onClick = { onNavigate(ScreenIds.ELIGIBILITY_QUESTIONNAIRE, scheme.id) },
                tag = "cta_017_check"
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
                eyebrow = scheme.authority,
                title = scheme.title.get(locale),
                subtitle = scheme.deadlineDisplay.get(locale)
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                GlassFieldCard {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        StatusPill(text = if (scheme.isDemo) "Illustrative sample" else "Verified source", isWarning = scheme.isDemo)
                        StatusPill(text = "Rules ${scheme.rulesVersion}")
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(scheme.summary.get(locale), style = MaterialTheme.typography.bodyLarge, color = ThulirColors.InkPrimary)
                    Spacer(Modifier.height(8.dp))
                    Text("Source checked: ${scheme.sourceCheckedAt}", style = MaterialTheme.typography.labelMedium, color = ThulirColors.InkMuted)
                    Text("Official portal: ${scheme.sourceUrl}", style = MaterialTheme.typography.labelMedium, color = ThulirColors.InkPrimary)
                }

                GlassFieldCard {
                    Text("Eligibility criteria (sample rules)", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                    Spacer(Modifier.height(6.dp))
                    scheme.rules.forEach { rule ->
                        Text(
                            text = "• ${if (locale == com.example.core.i18n.AppLocale.TAMIL) rule.descriptionTa else rule.descriptionEn} (${if (rule.mandatory) "Mandatory" else "Optional"})",
                            style = MaterialTheme.typography.bodyMedium,
                            color = ThulirColors.InkMuted
                        )
                    }
                }

                VignetteCardRow(
                    title = ThulirText.pick(locale, "Document readiness checklist", "ஆவணத் தயார்நிலை பட்டியல்"),
                    subtitle = "${state.checklists[scheme.id]?.size ?: 0} of ${scheme.documentKeys.size} ready · Offline saved",
                    icon = Icons.Filled.CheckBox,
                    onClick = { onNavigate(ScreenIds.DOCUMENT_CHECKLIST, scheme.id) }
                )

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    SecondaryForestButton(
                        text = if (saved) "Saved" else "Save scheme",
                        onClick = { viewModel.toggleSaveScheme(scheme.id) },
                        modifier = Modifier.weight(1f)
                    )
                    SecondaryForestButton(
                        text = "Track personally",
                        onClick = {
                            viewModel.addPersonalApplication(scheme)
                            onNavigate(ScreenIds.PERSONAL_APPLICATION_TRACKER, "")
                        },
                        modifier = Modifier.weight(1f)
                    )
                }

                GlassFieldCard(onClick = {
                    runCatching {
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(scheme.sourceUrl)))
                    }
                }) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Filled.OpenInNew, contentDescription = null, tint = ThulirColors.InkPrimary)
                        Column {
                            Text("Verify on official department portal", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                            Text("Thulir does not submit government applications on your behalf.", style = MaterialTheme.typography.labelMedium, color = ThulirColors.InkMuted)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EligibilityQuestionnaireScreen018(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    var stateName by remember { mutableStateOf(state.eligibilityInput.state) }
    var district by remember { mutableStateOf(state.eligibilityInput.district) }
    var acresText by remember { mutableStateOf(state.eligibilityInput.acres?.toString() ?: "") }
    var tenure by remember { mutableStateOf(state.eligibilityInput.tenure ?: "Owned") }
    var crop by remember { mutableStateOf(state.eligibilityInput.crop ?: "Paddy") }

    CinematicScaffold(
        screenTag = "screen_018",
        onBack = onBack,
        showActions = false,
        bottomCta = {
            LimeButton(
                text = ThulirText.pick(locale, "Find matches", "பொருத்தங்களைக் காண்க"),
                onClick = {
                    viewModel.evaluateEligibility(
                        EligibilityInput(
                            state = stateName.trim(),
                            district = district.trim(),
                            acres = acresText.toDoubleOrNull(),
                            tenure = tenure.trim().ifBlank { null },
                            crop = crop.trim().ifBlank { null }
                        )
                    )
                    onNavigate(ScreenIds.ELIGIBILITY_RESULTS, "")
                },
                tag = "cta_018_find_matches"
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
                eyebrow = "Eligibility check",
                title = ThulirText.pick(locale, "Eligibility questionnaire", "தகுதி கேள்வித்தாள்"),
                subtitle = ThulirText.pick(locale, "Answer a few questions. Unknown values are never treated as matches.", "சில கேள்விகளுக்கு பதிலளிக்கவும்.")
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ThulirField("State", stateName, { stateName = it })
                ThulirField("District", district, { district = it })
                ThulirField("Land size (acres) — leave blank if unsure", acresText, { acresText = it }, keyboardType = KeyboardType.Decimal)
                ThulirField("Land ownership (Owned / Leased)", tenure, { tenure = it })
                ThulirField("Primary crop", crop, { crop = it })
            }
        }
    }
}

@Composable
private fun EligibilityResultsScreen019(
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    CinematicScaffold(
        screenTag = "screen_019",
        onBack = onBack,
        showDemoBanner = true,
        demoBannerText = "Informational match only · Official department determines final approval",
        bottomCta = {
            LimeButton(
                text = ThulirText.pick(locale, "View document checklist", "ஆவணப் பட்டியலைக் காண்க"),
                onClick = { onNavigate(ScreenIds.DOCUMENT_CHECKLIST, state.eligibilityResults.firstOrNull()?.scheme?.id ?: "sch_micro_irrigation") },
                tag = "cta_019_checklist"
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
                eyebrow = "Eligibility results",
                title = ThulirText.pick(locale, "Your profile matches these sample rules.", "மாதிரி விதிகளுடன் உங்கள் பொருத்தம்"),
                subtitle = "Checked ${state.eligibilityResults.firstOrNull()?.checkedAt ?: "Today"} · Never promises official approval."
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                state.eligibilityResults.forEach { res ->
                    val statusLabel = when (res.status) {
                        EligibilityMatchStatus.POTENTIAL_MATCH -> "Potential match"
                        EligibilityMatchStatus.NEEDS_REVIEW -> "Needs review"
                        EligibilityMatchStatus.NOT_MATCHED -> "Not matched"
                    }
                    GlassFieldCard(onClick = { onNavigate(ScreenIds.SCHEME_DETAILS, res.scheme.id) }) {
                        StatusPill(
                            text = statusLabel,
                            isWarning = res.status == EligibilityMatchStatus.NEEDS_REVIEW,
                            isError = res.status == EligibilityMatchStatus.NOT_MATCHED
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(res.scheme.title.get(locale), style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                        res.reasons.forEach { r ->
                            val icon = when (r.passed) {
                                true -> "✓"
                                false -> "✕"
                                null -> "?"
                            }
                            Text("$icon ${r.ruleDescription}", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DocumentChecklistScreen020(
    schemeId: String,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    val scheme = state.schemes.firstOrNull { it.id == schemeId } ?: state.schemes.first()
    val checkedIndices = state.checklists[scheme.id] ?: emptySet()

    CinematicScaffold(
        screenTag = "screen_020",
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = ThulirText.pick(locale, "Open personal tracker", "தனிப்பட்ட கண்காணிப்பைத் திற"),
                onClick = {
                    viewModel.addPersonalApplication(scheme)
                    onNavigate(ScreenIds.PERSONAL_APPLICATION_TRACKER, "")
                },
                tag = "cta_020_save_checklist"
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
                eyebrow = scheme.title.get(locale),
                title = ThulirText.pick(locale, "Document checklist", "ஆவணப் பட்டியல்"),
                subtitle = ThulirText.pick(locale, "Record readiness offline. Never upload Aadhaar or bank passbook photos here.", "ஆவணத் தயார்நிலையை மட்டும் குறிக்கவும்.")
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                scheme.documentKeys.forEachIndexed { idx, doc ->
                    val ready = checkedIndices.contains(idx)
                    GlassFieldCard(
                        selected = ready,
                        onClick = { viewModel.toggleChecklistDoc(scheme.id, idx, scheme.documentKeys.size) }
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Icon(
                                imageVector = if (ready) Icons.Filled.CheckBox else Icons.Filled.CheckBoxOutlineBlank,
                                contentDescription = if (ready) "Ready" else "Needed",
                                tint = ThulirColors.InkPrimary
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(doc.get(locale), style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                                Text(
                                    text = if (ready) ThulirText.pick(locale, "Ready", "தயார்") else ThulirText.pick(locale, "Needed", "தேவை"),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (ready) ThulirColors.InkPrimary else ThulirColors.WarningOnIvory
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SavedSchemesScreen021(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    val saved = state.schemes.filter { state.savedSchemeIds.contains(it.id) }

    CinematicScaffold(
        screenTag = "screen_021",
        activeTab = DockTab.SCHEMES,
        onBack = onBack,
        onSelectTab = onSelectTab,
        bottomCta = {
            LimeButton(
                text = ThulirText.pick(locale, "Discover more schemes", "மேலும் திட்டங்களைக் காண்க"),
                onClick = { onNavigate(ScreenIds.SCHEME_DISCOVERY, "") },
                tag = "cta_021_discover"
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
                eyebrow = "Saved",
                title = ThulirText.pick(locale, "Saved schemes", "சேமித்த திட்டங்கள்"),
                subtitle = ThulirText.pick(locale, "Keep your opportunities close — available offline.", "சேமித்த திட்டங்கள் இணையம் இன்றியும் கிடைக்கும்.")
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (saved.isEmpty()) {
                    GlassFieldCard {
                        Text("No saved schemes yet", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                        Text("Bookmark schemes from discovery to keep checklists offline.", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                    }
                } else {
                    saved.forEach { s ->
                        val ready = state.checklists[s.id]?.size ?: 0
                        VignetteCardRow(
                            title = s.title.get(locale),
                            subtitle = "$ready of ${s.documentKeys.size} documents ready · Tap to review",
                            badge = "Offline",
                            imageRes = R.drawable.img_vignette_schemes_1797010623150,
                            onClick = { onNavigate(ScreenIds.SCHEME_DETAILS, s.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PersonalApplicationTrackerScreen022(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    val stages = listOf("Shortlisted", "Documents prepared", "Submitted to department", "Official decision")

    CinematicScaffold(
        screenTag = "screen_022",
        onBack = onBack,
        showDemoBanner = true,
        demoBannerText = "Personal notes only · Does not reflect official government portal status"
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
        ) {
            EditorialHero(
                eyebrow = "Personal tracker",
                title = ThulirText.pick(locale, "Application tracker", "விண்ணப்ப கண்காணிப்பு"),
                subtitle = ThulirText.pick(locale, "Track your own steps manually. Not synced with government agencies.", "உங்கள் விண்ணப்ப முன்னேற்றத்தை நீங்களே பதிவு செய்யவும்.")
            )
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                state.applications.forEach { app ->
                    val currentIndex = stages.indexOf(app.stage).coerceAtLeast(0)
                    GlassFieldCard {
                        StatusPill(text = "Personal note · ${app.updatedDate}", isGold = true)
                        Spacer(Modifier.height(6.dp))
                        Text(app.schemeTitle, style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                        Text(app.notes, style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                        Spacer(Modifier.height(8.dp))
                        stages.forEachIndexed { idx, st ->
                            val marker = when {
                                idx < currentIndex -> "● $st (Completed)"
                                idx == currentIndex -> "◉ $st (Current)"
                                else -> "○ $st (Not yet recorded)"
                            }
                            Text(
                                text = marker,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = if (idx == currentIndex) FontWeight.Bold else FontWeight.Normal
                                ),
                                color = if (idx <= currentIndex) ThulirColors.InkPrimary else ThulirColors.InkMuted,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        viewModel.updateApplicationStage(app.id, st, app.notes)
                                    }
                                    .padding(vertical = 4.dp)
                            )
                        }
                        Spacer(Modifier.height(6.dp))
                        SecondaryForestButton(
                            text = "Open checklist",
                            onClick = { onNavigate(ScreenIds.DOCUMENT_CHECKLIST, app.schemeId) }
                        )
                    }
                }
            }
        }
    }
}
