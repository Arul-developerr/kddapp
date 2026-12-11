package com.example.feature.farm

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
import androidx.compose.material.icons.filled.Agriculture
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Grass
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.example.core.designsystem.SmartBanner
import com.example.core.designsystem.StatusPill
import com.example.core.designsystem.ThulirChoiceChip
import com.example.core.designsystem.ThulirColors
import com.example.core.designsystem.ThulirField
import com.example.core.designsystem.VignetteCardRow
import com.example.core.i18n.ThulirText
import com.example.navigation.ScreenIds
import com.example.presentation.ThulirAppState
import com.example.presentation.ThulirViewModel

@Composable
fun FarmAdvisoryScreenHost(
    screenId: Int,
    argId: String,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    when (screenId) {
        ScreenIds.FARM_OVERVIEW -> FarmOverview053(state, onNavigate, onSelectTab, onBack)
        ScreenIds.ADD_FARM -> AddEditFarm054(state, viewModel, onBack)
        ScreenIds.FARM_DETAILS -> FarmDetails055(argId, state, onNavigate, onBack)
        ScreenIds.CROP_CALENDAR -> CropCalendar056(state, onNavigate, onBack)
        ScreenIds.ACTIVITY_PLANNER -> ActivityPlanner057(state, viewModel, onNavigate, onBack)
        ScreenIds.ADD_FARM_ACTIVITY -> AddFarmActivity058(argId, state, viewModel, onBack)
        ScreenIds.HARVEST_PLANNING -> HarvestPlanning059(state, onNavigate, onBack)
        ScreenIds.WEATHER_DASHBOARD -> WeatherDashboard060(state, onNavigate, onSelectTab, onBack)
        ScreenIds.DETAILED_FORECAST -> DetailedForecast061(state, onNavigate, onBack)
        ScreenIds.WEATHER_ALERTS -> WeatherAlerts062(state, onNavigate, onBack)
        ScreenIds.CROP_GUIDE -> CropGuide063(state, viewModel, onNavigate, onBack)
        ScreenIds.SOIL_HEALTH_GUIDE -> SoilHealthGuide064(state, viewModel, onNavigate, onBack)
        ScreenIds.PEST_ALERTS -> PestAlerts065(state, viewModel, onNavigate, onBack)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun FarmOverview053(
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    CinematicScaffold(
        screenTag = "screen_053",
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
                eyebrow = ThulirText.pick(locale, "MY FARM WORKSPACE", "என் பண்ணை"),
                title = ThulirText.pick(locale, "Plots, seasons & tasks", "நிலங்கள், பருவம் மற்றும் பணிகள்"),
                subtitle = "${state.farms.size} registered plots · Timezone: Asia/Kolkata (IST)"
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ThulirChoiceChip("Crop Calendar", false, { onNavigate(ScreenIds.CROP_CALENDAR, "") })
                ThulirChoiceChip("Activity Planner", false, { onNavigate(ScreenIds.ACTIVITY_PLANNER, "") })
                ThulirChoiceChip("Harvest Plan", false, { onNavigate(ScreenIds.HARVEST_PLANNING, "") })
                ThulirChoiceChip("Weather", false, { onNavigate(ScreenIds.WEATHER_DASHBOARD, "") })
                ThulirChoiceChip("Soil Health", false, { onNavigate(ScreenIds.SOIL_HEALTH_GUIDE, "") })
                ThulirChoiceChip("Pest Alerts", false, { onNavigate(ScreenIds.PEST_ALERTS, "") })
            }

            LimeButton(
                text = ThulirText.pick(locale, "Add New Farm Plot", "புதிய பண்ணை நிலம் சேர்க்கவும்"),
                onClick = { onNavigate(ScreenIds.ADD_FARM, "") },
                tag = "add_farm_plot_btn"
            )

            state.farms.forEach { farm ->
                VignetteCardRow(
                    title = farm.name,
                    subtitle = "${farm.acres} acres · ${farm.primaryCrop} (${farm.seasonName}) · ${farm.irrigation} · ${farm.tenure}",
                    badge = farm.district,
                    imageRes = R.drawable.img_vignette_farm_1797010623399,
                    tag = "farm_card_${farm.id}",
                    onClick = { onNavigate(ScreenIds.FARM_DETAILS, farm.id) }
                )
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AddEditFarm054(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onBack: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var acresText by remember { mutableStateOf("2.5") }
    var tenure by remember { mutableStateOf("Owned") }
    var irrigation by remember { mutableStateOf("Borewell") }
    var crop by remember { mutableStateOf("Paddy") }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    CinematicScaffold(
        screenTag = "screen_054",
        showBack = true,
        showActions = false,
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = "Save Farm Plot",
                onClick = {
                    val acres = acresText.toDoubleOrNull()
                    if (name.isBlank() || acres == null || acres <= 0.0) {
                        errorMsg = "Enter plot name and positive acreage."
                    } else {
                        viewModel.savePrimaryFarm(name, acres, tenure, irrigation, crop)
                        onBack()
                    }
                },
                tag = "save_farm_btn"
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
                eyebrow = "PLOT SETUP",
                title = "Add or update farm plot",
                subtitle = "Acreage and tenure are also used when checking scheme eligibility."
            )
            ThulirField("Farm / Plot Name", name, { name = it; errorMsg = null }, "e.g., East Canal Plot", errorMsg, tag = "farm_name_input")
            ThulirField("Area in acres", acresText, { acresText = it; errorMsg = null }, "2.5", keyboardType = KeyboardType.Decimal, tag = "farm_acres_input")
            ThulirField("Primary Crop", crop, { crop = it }, "Paddy, Tomato, Groundnut", tag = "farm_crop_input")

            Text("Land Tenure", style = MaterialTheme.typography.labelMedium, color = ThulirColors.SageSecondary)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Owned", "Leased", "Shared").forEach { opt ->
                    ThulirChoiceChip(opt, tenure == opt, { tenure = opt })
                }
            }
            Text("Irrigation Source", style = MaterialTheme.typography.labelMedium, color = ThulirColors.SageSecondary)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Borewell", "Drip", "Canal", "Rainfed").forEach { opt ->
                    ThulirChoiceChip(opt, irrigation == opt, { irrigation = opt })
                }
            }
        }
    }
}

@Composable
private fun FarmDetails055(
    farmId: String,
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val farm = state.farms.firstOrNull { it.id == farmId } ?: state.farms.first()
    val farmTasks = state.activities.filter { it.farmId == farm.id }

    CinematicScaffold(
        screenTag = "screen_055",
        showBack = true,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "${farm.district} · ${farm.seasonName}",
                title = farm.name,
                subtitle = "${farm.acres} acres · ${farm.primaryCrop} · Sown ${farm.sowingDateIso}"
            )

            GlassFieldCard {
                Text("Plot Summary", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                Spacer(Modifier.height(6.dp))
                Text("Tenure: ${farm.tenure}", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkPrimary)
                Text("Irrigation: ${farm.irrigation}", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                Text("Logged tasks: ${farmTasks.size}", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                LimeButton(
                    text = "Add Activity",
                    onClick = { onNavigate(ScreenIds.ADD_FARM_ACTIVITY, farm.id) },
                    modifier = Modifier.weight(1f),
                    tag = "farm_detail_add_task"
                )
                SecondaryForestButton(
                    text = "Crop Guide",
                    onClick = { onNavigate(ScreenIds.CROP_GUIDE, farm.primaryCrop) },
                    modifier = Modifier.weight(1f)
                )
            }

            farmTasks.forEach { task ->
                GlassFieldCard {
                    Text(task.title, style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                    Text("${task.dateLocal} · ${if (task.done) "Completed" else "Scheduled"}", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                }
            }
        }
    }
}

@Composable
private fun CropCalendar056(
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val farm = state.farms.first()
    val stages = listOf(
        Triple("Days 1–15", "Nursery & Land Preparation", "Ploughing, basal organic manure, bund trimming"),
        Triple("Days 16–35", "Transplanting & Establishment", "Maintain thin water film, gap filling within 7 days"),
        Triple("Days 36–65", "Vegetative & Tillering", "Weeding, yellow sticky trap monitoring, moisture checks"),
        Triple("Days 66–95", "Flowering & Panicle Initiation", "Avoid water stress; consult AAO before any input spray"),
        Triple("Days 96–120", "Maturity & Harvest Prep", "Drain water 10 days before harvest, arrange threshing")
    )

    CinematicScaffold(
        screenTag = "screen_056",
        showBack = true,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "SEASONAL CROP CALENDAR",
                title = "${farm.primaryCrop} · ${farm.seasonName}",
                subtitle = "General planning stages anchored to sowing date ${farm.sowingDateIso} (IST)."
            )

            stages.forEach { (window, title, notes) ->
                GlassFieldCard {
                    StatusPill(text = window)
                    Spacer(Modifier.height(6.dp))
                    Text(title, style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                    Text(notes, style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                }
            }

            LimeButton(
                text = "Open Activity Planner",
                onClick = { onNavigate(ScreenIds.ACTIVITY_PLANNER, "") },
                tag = "calendar_to_planner_btn"
            )
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun ActivityPlanner057(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    CinematicScaffold(
        screenTag = "screen_057",
        showBack = true,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") },
        bottomCta = {
            LimeButton(
                text = "Add Farm Activity",
                onClick = { onNavigate(ScreenIds.ADD_FARM_ACTIVITY, state.farms.first().id) },
                tag = "planner_add_activity_btn"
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
                eyebrow = "ASIA/KOLKATA SCHEDULE",
                title = "Farm Activity Planner",
                subtitle = "Tap any task checkbox to track field completion."
            )

            state.activities.forEach { act ->
                GlassFieldCard(onClick = { viewModel.toggleActivityDone(act.id) }) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = if (act.done) Icons.Filled.CheckBox else Icons.Filled.CheckBoxOutlineBlank,
                            contentDescription = if (act.done) "Done" else "Not done",
                            tint = ThulirColors.InkPrimary
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(act.title, style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                            Text("${act.farmName} · ${act.dateLocal}", style = MaterialTheme.typography.labelMedium, color = ThulirColors.InkMuted)
                            if (act.notes.isNotBlank()) {
                                Text(act.notes, style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                            }
                        }
                        if (act.reminderEnabled) StatusPill(text = "Reminder")
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun AddFarmActivity058(
    argFarmId: String,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onBack: () -> Unit
) {
    val farmId = argFarmId.ifBlank { state.farms.first().id }
    var title by remember { mutableStateOf("") }
    var dateLocal by remember { mutableStateOf("2026-12-14") }
    var notes by remember { mutableStateOf("") }
    var reminder by remember { mutableStateOf(true) }

    CinematicScaffold(
        screenTag = "screen_058",
        showBack = true,
        showActions = false,
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = "Save Activity",
                onClick = {
                    if (title.isNotBlank()) {
                        viewModel.addFarmActivity(farmId, title, dateLocal, notes, reminder)
                        onBack()
                    }
                },
                tag = "save_farm_activity_btn"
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
            EditorialHero(eyebrow = "NEW TASK", title = "Add Farm Activity", subtitle = "Dates are saved in local India time (Asia/Kolkata).")
            ThulirField("Activity title", title, { title = it }, "e.g., Drip lateral flush", tag = "activity_title_input")
            ThulirField("Date (YYYY-MM-DD)", dateLocal, { dateLocal = it }, "2026-12-14", tag = "activity_date_input")
            ThulirField("Field notes", notes, { notes = it }, "Optional crew or water notes", singleLine = false, tag = "activity_notes_input")
            ThulirChoiceChip("Enable in-app reminder badge", reminder, { reminder = !reminder })
        }
    }
}

@Composable
private fun HarvestPlanning059(
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val farm = state.farms.first()
    CinematicScaffold(
        screenTag = "screen_059",
        showBack = true,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "HARVEST READINESS",
                title = "Harvest Planning",
                subtitle = "${farm.name} · ${farm.primaryCrop} · Prepare moisture, storage, and transport early."
            )

            GlassFieldCard {
                Text("Pre-Harvest Checklist", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                Spacer(Modifier.height(6.dp))
                Text("• Check grain moisture & dry weather window before cutting.", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkPrimary)
                Text("• Compare nearby mandi modal prices vs. direct buyer offers.", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkPrimary)
                Text("• Arrange shared transport or harvester booking directly.", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkPrimary)
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                LimeButton(
                    text = "Check Mandi Rates",
                    onClick = { onNavigate(ScreenIds.MANDI_DASHBOARD, "") },
                    modifier = Modifier.weight(1f),
                    tag = "harvest_to_mandi_btn"
                )
                SecondaryForestButton(
                    text = "List Produce",
                    onClick = { onNavigate(ScreenIds.CREATE_LISTING, "") },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun WeatherDashboard060(
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    CinematicScaffold(
        screenTag = "screen_060",
        showBack = true,
        activeTab = DockTab.HOME,
        showDemoBanner = true,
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
                eyebrow = "SAMPLE WEATHER SNAPSHOT · ${state.profile.district}",
                title = "29°C · Partly Cloudy",
                subtitle = ThulirText.pick(
                    locale,
                    "Illustrative local weather preview (updated 11 Dec, 06:30 IST). Always confirm official IMD district bulletins.",
                    "மாதிரி வானிலை முன்னோட்டம். அதிகாரப்பூர்வ IMD அறிவிப்புகளை உறுதிசெய்க."
                )
            )

            GlassFieldCard {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column {
                        Text("Rain chance", style = MaterialTheme.typography.labelMedium, color = ThulirColors.InkMuted)
                        Text("35% evening", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                    }
                    Column {
                        Text("Humidity", style = MaterialTheme.typography.labelMedium, color = ThulirColors.InkMuted)
                        Text("68%", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                    }
                    Column {
                        Text("Wind", style = MaterialTheme.typography.labelMedium, color = ThulirColors.InkMuted)
                        Text("11 km/h NE", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                    }
                }
                Spacer(Modifier.height(10.dp))
                StatusPill(text = "General field guidance: Avoid open spraying during gusty winds", isWarning = true)
            }

            VignetteCardRow(
                title = "7-Day Detailed Forecast",
                subtitle = "Temperature range, rain probability & general irrigation guidance",
                icon = Icons.Filled.Cloud,
                tag = "weather_7day_card",
                onClick = { onNavigate(ScreenIds.DETAILED_FORECAST, "") }
            )
            VignetteCardRow(
                title = "Weather Alerts & Advisories",
                subtitle = "Severe wind, heavy rain & official IMD portal reference",
                badge = "1 Sample Watch",
                icon = Icons.Filled.WaterDrop,
                tag = "weather_alerts_card",
                onClick = { onNavigate(ScreenIds.WEATHER_ALERTS, "") }
            )
        }
    }
}

@Composable
private fun DetailedForecast061(
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val days = listOf(
        Triple("Today (Fri)", "29° / 21°C", "35% light showers · Plan weeding in morning"),
        Triple("Tomorrow (Sat)", "28° / 20°C", "55% scattered rain · Hold irrigation"),
        Triple("Sun", "27° / 20°C", "40% cloudy · Check field drainage"),
        Triple("Mon", "30° / 21°C", "15% clear · Suitable for sun-drying"),
        Triple("Tue", "31° / 22°C", "10% sunny · Routine morning watering"),
        Triple("Wed", "30° / 21°C", "20% breezy · Inspect tomato stakes"),
        Triple("Thu", "29° / 21°C", "30% isolated showers · Verify IMD bulletin")
    )

    CinematicScaffold(
        screenTag = "screen_061",
        showBack = true,
        showDemoBanner = true,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            EditorialHero(
                eyebrow = "7-DAY OUTLOOK (DEMO)",
                title = "${state.profile.district} Forecast",
                subtitle = "Illustrative forecast series · Verify official mausam.imd.gov.in updates."
            )
            days.forEach { (day, temp, note) ->
                GlassFieldCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(day, style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                        Text(temp, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = ThulirColors.InkPrimary)
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(note, style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun WeatherAlerts062(
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    CinematicScaffold(
        screenTag = "screen_062",
        showBack = true,
        showDemoBanner = true,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "SAFETY ALERTS",
                title = "Weather Advisories",
                subtitle = "Sample advisory format · Official warnings come from IMD & State Disaster Management."
            )
            GlassFieldCard {
                StatusPill(text = "DEMO ADVISORY · MODERATE RAIN WATCH", isWarning = true)
                Spacer(Modifier.height(8.dp))
                Text(
                    "Isolated moderate showers possible over ${state.profile.district} tomorrow evening.",
                    style = MaterialTheme.typography.titleMedium,
                    color = ThulirColors.InkPrimary
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    "Precautions: Clear field bund drains, protect harvested paddy stacks with tarpaulin, and avoid working in open fields during lightning.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = ThulirColors.InkMuted
                )
            }
        }
    }
}

@Composable
private fun CropGuide063(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    var selectedCrop by remember { mutableStateOf(state.profile.crops.firstOrNull() ?: "Paddy") }
    val crops = listOf("Paddy", "Tomato", "Groundnut", "Turmeric")

    CinematicScaffold(
        screenTag = "screen_063",
        showBack = true,
        showDemoBanner = true,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "CROP ADVISORY LIBRARY",
                title = "$selectedCrop Guide",
                subtitle = "General extension reference. Confirm local dosage and variety suitability with TNAU / AAO."
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                crops.forEach { c ->
                    ThulirChoiceChip(c, selectedCrop == c, { selectedCrop = c })
                }
            }

            GlassFieldCard {
                Text("1. Land & Seed Preparation", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                Text("Use certified disease-free seeds from recognized sources. Incorporate well-decomposed farmyard manure.", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                Spacer(Modifier.height(10.dp))
                Text("2. Water & Nutrient Care", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                Text("Follow soil-test-based nutrition rather than guesswork. Maintain clean drainage channels.", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                Spacer(Modifier.height(10.dp))
                Text("3. Integrated Pest Monitoring", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                Text("Scout weekly using pheromone/sticky traps. Consult your Block Agri Officer before chemical control.", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
            }

            LimeButton(
                text = "Save $selectedCrop Guide Offline",
                onClick = { viewModel.saveCropGuideOffline(selectedCrop) },
                tag = "save_crop_guide_offline_btn"
            )
        }
    }
}

@Composable
private fun SoilHealthGuide064(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    var phText by remember { mutableStateOf("6.9") }
    var ocText by remember { mutableStateOf("0.58") }
    var nVal by remember { mutableStateOf("Low") }
    var pVal by remember { mutableStateOf("Medium") }
    var kVal by remember { mutableStateOf("High") }

    CinematicScaffold(
        screenTag = "screen_064",
        showBack = true,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "SOIL HEALTH LOG",
                title = "Soil Health Records",
                subtitle = "Log lab Soil Health Card values safely. Discuss exact fertilizer doses with your local agri officer."
            )

            state.soilRecords.forEach { rec ->
                GlassFieldCard {
                    Text("Lab Test · ${rec.dateLocal}", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                    Text("pH: ${rec.ph} · Organic Carbon: ${rec.organicCarbonPct}%", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkPrimary)
                    Text("N: ${rec.nitrogen} · P: ${rec.phosphorus} · K: ${rec.potassium}", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                }
            }

            ThulirField("Soil pH", phText, { phText = it }, "6.8", keyboardType = KeyboardType.Decimal, tag = "soil_ph_input")
            ThulirField("Organic Carbon (%)", ocText, { ocText = it }, "0.55", keyboardType = KeyboardType.Decimal, tag = "soil_oc_input")

            LimeButton(
                text = "Save Soil Test Record",
                onClick = {
                    val ph = phText.toDoubleOrNull() ?: 7.0
                    val oc = ocText.toDoubleOrNull() ?: 0.5
                    viewModel.saveSoilRecord(ph, oc, nVal, pVal, kVal)
                },
                tag = "save_soil_record_btn"
            )
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun PestAlerts065(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    var showDialog by remember { mutableStateOf(false) }
    var cropInput by remember { mutableStateOf("Paddy") }
    var symptomInput by remember { mutableStateOf("") }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Report Unverified Field Observation") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Observations are labeled Unverified until checked by extension experts.")
                    ThulirField("Crop", cropInput, { cropInput = it }, "Paddy")
                    ThulirField("Observed symptom", symptomInput, { symptomInput = it }, "e.g., Leaf folder webbing on border rows")
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    if (symptomInput.isNotBlank()) {
                        viewModel.reportPestObservation(cropInput, symptomInput)
                        symptomInput = ""
                        showDialog = false
                    }
                }) { Text("Submit Observation") }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) { Text("Cancel") }
            }
        )
    }

    CinematicScaffold(
        screenTag = "screen_065",
        showBack = true,
        showDemoBanner = true,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") },
        bottomCta = {
            LimeButton(
                text = "Report Pest Observation",
                onClick = { showDialog = true },
                tag = "report_pest_btn"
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
                eyebrow = "REGIONAL PEST WATCH",
                title = "Pest & Disease Alerts",
                subtitle = "Unverified farmer sightings are clearly separated from verified extension advisories."
            )

            state.pestObservations.forEach { obs ->
                GlassFieldCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        StatusPill(
                            text = if (obs.verified) "Verified Extension Advisory" else "Unverified Farmer Sighting",
                            isGold = obs.verified,
                            isWarning = !obs.verified
                        )
                        Text(obs.observedAt, style = MaterialTheme.typography.labelMedium, color = ThulirColors.InkMuted)
                    }
                    Spacer(Modifier.height(6.dp))
                    Text("${obs.crop} · ${obs.region}", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                    Text(obs.symptom, style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}
