package com.example.feature.mandifinance

import android.content.Intent
import android.net.Uri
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
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Agriculture
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material.icons.filled.SupportAgent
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
import com.example.core.designsystem.AccessibleTrendChart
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
import com.example.domain.engine.PaiseFinanceEngine
import com.example.domain.model.ServiceRequestType
import com.example.domain.model.TransactionKind
import com.example.navigation.ScreenIds
import com.example.presentation.ThulirAppState
import com.example.presentation.ThulirViewModel

@Composable
fun MandiFinanceServicesScreenHost(
    screenId: Int,
    argId: String,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    when (screenId) {
        ScreenIds.MANDI_DASHBOARD -> MandiDashboard066(state, onNavigate, onSelectTab, onBack)
        ScreenIds.CROP_PRICE_TRENDS -> CropPriceTrends067(argId, state, onNavigate, onBack)
        ScreenIds.MARKET_COMPARISON -> MarketComparison068(state, onNavigate, onBack)
        ScreenIds.SMART_SELLING_CALCULATOR -> SmartSellingCalculator069(argId, state, onBack)
        ScreenIds.FINANCE_DASHBOARD -> FinanceDashboard070(state, viewModel, onNavigate, onSelectTab, onBack)
        ScreenIds.ADD_EXPENSE -> AddFinanceEntryScreen(71, TransactionKind.EXPENSE, viewModel, onBack)
        ScreenIds.ADD_INCOME -> AddFinanceEntryScreen(72, TransactionKind.INCOME, viewModel, onBack)
        ScreenIds.PROFIT_REPORT -> ProfitReport073(state, onBack)
        ScreenIds.LOAN_INSURANCE_GUIDE -> LoanInsuranceGuide074(state, onNavigate, onBack)
        ScreenIds.SERVICES_DIRECTORY -> ServicesDirectory075(state, onNavigate, onSelectTab, onBack)
        ScreenIds.EQUIPMENT_RENTAL -> ServiceModuleScreen(76, ServiceRequestType.RENTAL, "Equipment Rental", "Request tractors, harvesters & sprayers directly", state, viewModel, onBack)
        ScreenIds.LABOUR_FINDER -> ServiceModuleScreen(77, ServiceRequestType.LABOUR, "Farm Labour Finder", "Coordinate seasonal farm crew shifts directly", state, viewModel, onBack)
        ScreenIds.TRANSPORT_SHARING -> ServiceModuleScreen(78, ServiceRequestType.TRANSPORT, "Transport Sharing", "Share mini-truck loads to nearby mandis", state, viewModel, onBack)
        ScreenIds.GROUP_BUYING -> ServiceModuleScreen(79, ServiceRequestType.GROUP_BUYING, "Group Buying Pools", "Join neighbours to negotiate bulk input orders directly", state, viewModel, onBack)
        ScreenIds.AGRI_OFFICER_DIRECTORY -> AgriOfficerDirectory080(state, onBack)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MandiDashboard066(
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    CinematicScaffold(
        screenTag = "screen_066",
        showBack = true,
        activeTab = DockTab.MARKET,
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
                eyebrow = "MANDI RATES (ILLUSTRATIVE DEMO)",
                title = ThulirText.pick(locale, "Wholesale market rates", "சந்தை விலை நிலவரம்"),
                subtitle = ThulirText.pick(
                    locale,
                    "Sample modal rates per quintal. Always confirm live auction prices at Agmarknet or the mandi gate.",
                    "மாதிரி குவிண்டால் விலைகள். நேரடி சந்தையில் உறுதிசெய்யவும்."
                )
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ThulirChoiceChip("Price Trends", false, { onNavigate(ScreenIds.CROP_PRICE_TRENDS, "Tomato") })
                ThulirChoiceChip("Compare Mandis", false, { onNavigate(ScreenIds.MARKET_COMPARISON, "") })
                ThulirChoiceChip("Selling Proceeds Calc", false, { onNavigate(ScreenIds.SMART_SELLING_CALCULATOR, "") })
            }

            state.mandiRates.forEach { rate ->
                GlassFieldCard(onClick = { onNavigate(ScreenIds.CROP_PRICE_TRENDS, rate.crop) }) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("${rate.crop} · ${rate.marketName}", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                            Text("${rate.district} · ${rate.fetchedAt}", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                "${PaiseFinanceEngine.formatInr(rate.modalPaisePerQuintal)}/qtl",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = ThulirColors.InkPrimary
                            )
                            val sign = if (rate.deltaPercent >= 0) "+" else ""
                            StatusPill(
                                text = "$sign${rate.deltaPercent}%",
                                isWarning = rate.deltaPercent < 0
                            )
                        }
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun CropPriceTrends067(
    argCrop: String,
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val crop = argCrop.ifBlank { state.mandiRates.first().crop }
    val rate = state.mandiRates.firstOrNull { it.crop.equals(crop, true) } ?: state.mandiRates.first()
    val base = rate.modalPaisePerQuintal

    val points = remember(base) {
        listOf(
            "Dec 05" to (base - 15000L),
            "Dec 06" to (base - 10000L),
            "Dec 07 (Sun holiday)" to null,
            "Dec 08" to (base - 4000L),
            "Dec 09" to (base + 5000L),
            "Dec 10" to base
        )
    }

    CinematicScaffold(
        screenTag = "screen_067",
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
                eyebrow = "MANDI TREND · ${rate.marketName}",
                title = "${rate.crop} Modal Price",
                subtitle = "Market holidays appear as explicit gaps in the chart and table."
            )

            AccessibleTrendChart(
                title = "${rate.crop} · ${rate.marketName}",
                unitLabel = "INR per quintal (100 kg) · Illustrative sample",
                points = points,
                formatter = { PaiseFinanceEngine.formatInr(it) }
            )

            LimeButton(
                text = "Estimate Net Selling Proceeds",
                onClick = { onNavigate(ScreenIds.SMART_SELLING_CALCULATOR, rate.crop) },
                tag = "trend_to_selling_calc"
            )
        }
    }
}

@Composable
private fun MarketComparison068(
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    CinematicScaffold(
        screenTag = "screen_068",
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
                eyebrow = "MARKET COMPARISON",
                title = "Compare nearby mandis",
                subtitle = "Factor in distance, transport, and commission before choosing a market."
            )

            state.mandiRates.sortedByDescending { it.modalPaisePerQuintal }.forEach { rate ->
                GlassFieldCard(onClick = { onNavigate(ScreenIds.SMART_SELLING_CALCULATOR, rate.crop) }) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(rate.marketName, style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                            Text(
                                "${rate.crop} · ${rate.distanceKm?.let { "$it km" } ?: "Distance unavailable"}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = ThulirColors.InkMuted
                            )
                        }
                        Text(
                            "${PaiseFinanceEngine.formatInr(rate.modalPaisePerQuintal)}/qtl",
                            style = MaterialTheme.typography.titleLarge,
                            color = ThulirColors.InkPrimary
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SmartSellingCalculator069(
    argCrop: String,
    state: ThulirAppState,
    onBack: () -> Unit
) {
    val crop = argCrop.ifBlank { "Tomato" }
    var qtyText by remember { mutableStateOf("10") }
    var pricePerUnitText by remember { mutableStateOf("20") }
    var transportText by remember { mutableStateOf("50") }
    var commissionText by remember { mutableStateOf("10") }

    val qty = qtyText.toDoubleOrNull()
    val price = pricePerUnitText.toDoubleOrNull()
    val transport = transportText.toDoubleOrNull() ?: 0.0
    val commission = commissionText.toDoubleOrNull() ?: 0.0

    val netProceedsPaise = remember(qty, price, transport, commission) {
        if (qty != null && qty >= 0.0 && price != null && price >= 0.0 && transport >= 0.0 && commission >= 0.0) {
            PaiseFinanceEngine.calculateNetSellingProceedsPaise(
                sellPricePaisePerUnit = PaiseFinanceEngine.rupeesToPaise(price),
                quantity = qty,
                transportPaise = PaiseFinanceEngine.rupeesToPaise(transport),
                commissionPaise = PaiseFinanceEngine.rupeesToPaise(commission)
            )
        } else null
    }

    CinematicScaffold(
        screenTag = "screen_069",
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
                eyebrow = "SELLING PROCEEDS · $crop",
                title = "Smart Selling Calculator",
                subtitle = "Calculates net selling proceeds (gross minus selling costs). Cultivation expenses are tracked separately in Finance."
            )

            ThulirField("Quantity (kg or crates)", qtyText, { qtyText = it }, "10", keyboardType = KeyboardType.Decimal, tag = "sell_calc_qty")
            ThulirField("Expected selling price per unit (₹)", pricePerUnitText, { pricePerUnitText = it }, "20", keyboardType = KeyboardType.Decimal, tag = "sell_calc_price")
            ThulirField("Transport & loading cost (₹)", transportText, { transportText = it }, "50", keyboardType = KeyboardType.Decimal, tag = "sell_calc_transport")
            ThulirField("Market / commission fee (₹)", commissionText, { commissionText = it }, "10", keyboardType = KeyboardType.Decimal, tag = "sell_calc_commission")

            GlassFieldCard(selected = netProceedsPaise != null) {
                Text("Estimated Net Selling Proceeds", style = MaterialTheme.typography.labelMedium, color = ThulirColors.InkMuted)
                Spacer(Modifier.height(4.dp))
                Text(
                    text = netProceedsPaise?.let { PaiseFinanceEngine.formatInr(it) } ?: "Enter valid non-negative numbers",
                    style = MaterialTheme.typography.displayMedium,
                    color = ThulirColors.InkPrimary
                )
                Spacer(Modifier.height(6.dp))
                StatusPill(
                    text = "Not farm profit · Excludes seed, labour & input expenses",
                    isWarning = true
                )
            }
            Spacer(Modifier.height(20.dp))
        }
    }
}

@Composable
private fun FinanceDashboard070(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    val summary = remember(state.transactions) {
        PaiseFinanceEngine.summarizeTransactions(state.transactions)
    }

    CinematicScaffold(
        screenTag = "screen_070",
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
                eyebrow = "FARM LEDGER · EXACT PAISE",
                title = "Income & Expense Book",
                subtitle = "Personal farm ledger saved locally & synced when signed in."
            )

            GlassFieldCard(selected = true) {
                Text("Net Farm Balance", style = MaterialTheme.typography.labelMedium, color = ThulirColors.InkMuted)
                Text(
                    PaiseFinanceEngine.formatInr(summary.netProfitPaise),
                    style = MaterialTheme.typography.displayMedium,
                    color = ThulirColors.InkPrimary
                )
                Spacer(Modifier.height(8.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column {
                        Text("Income", style = MaterialTheme.typography.labelMedium, color = ThulirColors.InkMuted)
                        Text(PaiseFinanceEngine.formatInr(summary.totalIncomePaise), style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text("Expenses", style = MaterialTheme.typography.labelMedium, color = ThulirColors.InkMuted)
                        Text(PaiseFinanceEngine.formatInr(summary.totalExpensePaise), style = MaterialTheme.typography.titleMedium, color = ThulirColors.ErrorOnIvory)
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                LimeButton(
                    text = "+ Add Expense",
                    onClick = { onNavigate(ScreenIds.ADD_EXPENSE, "") },
                    modifier = Modifier.weight(1f),
                    tag = "finance_add_expense_btn"
                )
                SecondaryForestButton(
                    text = "+ Add Income",
                    onClick = { onNavigate(ScreenIds.ADD_INCOME, "") },
                    modifier = Modifier.weight(1f),
                    tag = "finance_add_income_btn"
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                SecondaryForestButton(
                    text = "Profit Report & CSV",
                    onClick = { onNavigate(ScreenIds.PROFIT_REPORT, "") },
                    modifier = Modifier.weight(1f),
                    tag = "open_profit_report_btn"
                )
                SecondaryForestButton(
                    text = "Loan & Insurance Guide",
                    onClick = { onNavigate(ScreenIds.LOAN_INSURANCE_GUIDE, "") },
                    modifier = Modifier.weight(1f)
                )
            }

            state.transactions.forEach { tx ->
                GlassFieldCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("${tx.category} · ${tx.crop}", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                            Text("${tx.dateLocal} · ${tx.note}", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = (if (tx.kind == TransactionKind.INCOME) "+" else "-") + PaiseFinanceEngine.formatInr(tx.amountPaise),
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = if (tx.kind == TransactionKind.INCOME) ThulirColors.InkPrimary else ThulirColors.ErrorOnIvory
                            )
                            IconButton(onClick = { viewModel.deleteTransaction(tx.id) }) {
                                Icon(Icons.Filled.Delete, contentDescription = "Delete entry", tint = ThulirColors.InkMuted)
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AddFinanceEntryScreen(
    screenId: Int,
    kind: TransactionKind,
    viewModel: ThulirViewModel,
    onBack: () -> Unit
) {
    val isIncome = kind == TransactionKind.INCOME
    val presets = if (isIncome) listOf("Harvest Sale", "Subsidy Credit", "Dairy / Milk", "Equipment Rent") else listOf("Seeds", "Fertilizer", "Labour", "Transport", "Irrigation")
    var category by remember { mutableStateOf(presets.first()) }
    var crop by remember { mutableStateOf("Paddy") }
    var amountText by remember { mutableStateOf("") }
    var dateLocal by remember { mutableStateOf("2026-12-11") }
    var note by remember { mutableStateOf("") }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    CinematicScaffold(
        screenTag = "screen_0$screenId",
        showBack = true,
        showActions = false,
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = if (isIncome) "Save Income Entry" else "Save Expense Entry",
                onClick = {
                    val rupees = amountText.toDoubleOrNull()
                    if (rupees == null || rupees <= 0.0) {
                        errorMsg = "Enter a valid positive amount in rupees."
                    } else if (viewModel.addTransaction(kind, category, crop, rupees, dateLocal, note)) {
                        onBack()
                    }
                },
                tag = if (isIncome) "save_income_btn" else "save_expense_btn"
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
                eyebrow = if (isIncome) "RECORD INCOME" else "RECORD EXPENSE",
                title = if (isIncome) "Add Farm Income" else "Add Farm Expense",
                subtitle = "Stored internally as exact integer paise (no floating-point rounding drift)."
            )

            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                presets.forEach { preset ->
                    ThulirChoiceChip(preset, category == preset, { category = preset })
                }
            }

            ThulirField("Amount (₹)", amountText, { amountText = it; errorMsg = null }, "e.g., 1250.50", errorMsg, keyboardType = KeyboardType.Decimal, tag = "finance_amount_input")
            ThulirField("Crop", crop, { crop = it }, "Paddy / Tomato", tag = "finance_crop_input")
            ThulirField("Date (YYYY-MM-DD)", dateLocal, { dateLocal = it }, "2026-12-11", tag = "finance_date_input")
            ThulirField("Notes", note, { note = it }, "Optional receipt or buyer note", tag = "finance_note_input")
        }
    }
}

@Composable
private fun ProfitReport073(
    state: ThulirAppState,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val summary = remember(state.transactions) { PaiseFinanceEngine.summarizeTransactions(state.transactions) }
    val byCrop = remember(state.transactions) {
        state.transactions.groupBy { it.crop }.mapValues { (_, list) -> PaiseFinanceEngine.summarizeTransactions(list) }
    }

    CinematicScaffold(
        screenTag = "screen_073",
        showBack = true,
        showActions = false,
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = "Share Ledger as CSV",
                onClick = {
                    val csv = buildString {
                        appendLine("Date,Kind,Category,Crop,AmountINR,Note")
                        state.transactions.forEach { tx ->
                            val cleanNote = tx.note.replace(",", " ")
                            appendLine("${tx.dateLocal},${tx.kind.name},${tx.category},${tx.crop},${tx.amountPaise / 100.0},$cleanNote")
                        }
                    }
                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/csv"
                        putExtra(Intent.EXTRA_SUBJECT, "Thulir Farm Finance Ledger")
                        putExtra(Intent.EXTRA_TEXT, csv)
                    }
                    context.startActivity(Intent.createChooser(shareIntent, "Export CSV"))
                },
                tag = "export_finance_csv_btn"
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
                eyebrow = "SEASONAL PROFIT REPORT",
                title = PaiseFinanceEngine.formatInr(summary.netProfitPaise),
                subtitle = "Income ${PaiseFinanceEngine.formatInr(summary.totalIncomePaise)} · Expenses ${PaiseFinanceEngine.formatInr(summary.totalExpensePaise)}"
            )

            byCrop.forEach { (crop, cropSum) ->
                GlassFieldCard {
                    Text(crop, style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "Income: ${PaiseFinanceEngine.formatInr(cropSum.totalIncomePaise)} · Expense: ${PaiseFinanceEngine.formatInr(cropSum.totalExpensePaise)}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = ThulirColors.InkMuted
                    )
                    Text(
                        "Net: ${PaiseFinanceEngine.formatInr(cropSum.netProfitPaise)}",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = if (cropSum.netProfitPaise >= 0L) ThulirColors.InkPrimary else ThulirColors.ErrorOnIvory
                    )
                }
            }
        }
    }
}

@Composable
private fun LoanInsuranceGuide074(
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    CinematicScaffold(
        screenTag = "screen_074",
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
                eyebrow = "EDUCATIONAL GUIDE",
                title = "Crop Credit & Insurance",
                subtitle = "Thulir does not issue loans or sell policies. Confirm official eligibility with your bank, PACCS, or PMFBY portal."
            )

            GlassFieldCard {
                Text("Kisan Credit Card (KCC)", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                Text("Short-term crop production credit through cooperative and public banks. Prepare Patta/Chitta, sowing record, and ID before visiting your branch.", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
            }
            GlassFieldCard {
                Text("PMFBY Crop Insurance", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                Text("Seasonal crop loss coverage notified per district and crop. Always check official cutoff dates at pmfby.gov.in.", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                Spacer(Modifier.height(8.dp))
                SecondaryForestButton(
                    text = "Open Official PMFBY Portal",
                    onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://pmfby.gov.in"))) }
                )
            }
        }
    }
}

@Composable
private fun ServicesDirectory075(
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    CinematicScaffold(
        screenTag = "screen_075",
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
                eyebrow = "FARM SERVICES",
                title = ThulirText.pick(locale, "Local field coordination", "உள்ளூர் விவசாய சேவைகள்"),
                subtitle = "Coordinate equipment, labour, transport, and bulk buying directly. No payments or bookings are guaranteed inside Thulir."
            )

            VignetteCardRow("Equipment Rental", "Tractors, rotavators, harvesters & sprayers", icon = Icons.Filled.Agriculture, tag = "srv_rental_card") {
                onNavigate(ScreenIds.EQUIPMENT_RENTAL, "")
            }
            VignetteCardRow("Labour Finder", "Seasonal transplanting, weeding & harvest teams", icon = Icons.Filled.Groups, tag = "srv_labour_card") {
                onNavigate(ScreenIds.LABOUR_FINDER, "")
            }
            VignetteCardRow("Transport Sharing", "Split mini-truck freight to Krishnagiri & Hosur mandis", icon = Icons.Filled.LocalShipping, tag = "srv_transport_card") {
                onNavigate(ScreenIds.TRANSPORT_SHARING, "")
            }
            VignetteCardRow("Group Buying Pools", "Pool neighbouring orders for seeds & drip kits", icon = Icons.Filled.AccountBalanceWallet, tag = "srv_groupbuy_card") {
                onNavigate(ScreenIds.GROUP_BUYING, "")
            }
            VignetteCardRow("Agri Officer Directory", "Official Block AAO & extension portal references", icon = Icons.Filled.SupportAgent, tag = "srv_officer_card") {
                onNavigate(ScreenIds.AGRI_OFFICER_DIRECTORY, "")
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun ServiceModuleScreen(
    screenId: Int,
    type: ServiceRequestType,
    title: String,
    subtitle: String,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onBack: () -> Unit
) {
    var reqTitle by remember { mutableStateOf("") }
    var reqDetail by remember { mutableStateOf("") }
    val items = state.serviceRequests.filter { it.type == type }

    CinematicScaffold(
        screenTag = "screen_0$screenId",
        showBack = true,
        showDemoBanner = true,
        onBack = onBack
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(eyebrow = "DIRECT COORDINATION", title = title, subtitle = subtitle)

            items.forEach { req ->
                GlassFieldCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(req.title, style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                            Text("${req.district} · ${req.subtitle}", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                        }
                        ThulirChoiceChip(
                            label = if (req.joinedByMe) "Joined (${req.memberCount})" else "Join (${req.memberCount})",
                            selected = req.joinedByMe,
                            onClick = { viewModel.toggleJoinServiceRequest(req.id) }
                        )
                    }
                    Spacer(Modifier.height(6.dp))
                    StatusPill(text = req.status)
                }
            }

            SmartBanner {
                Text("Post a New Request", style = MaterialTheme.typography.titleMedium, color = ThulirColors.IvoryText)
                Spacer(Modifier.height(8.dp))
                ThulirField("Need summary", reqTitle, { reqTitle = it }, "e.g., Need rotavator for 2 acres on Sunday", tag = "service_req_title")
                Spacer(Modifier.height(8.dp))
                ThulirField("Date & village note", reqDetail, { reqDetail = it }, "Bargur · Confirm rate directly", tag = "service_req_detail")
                Spacer(Modifier.height(10.dp))
                LimeButton(
                    text = "Post Request",
                    onClick = {
                        if (reqTitle.isNotBlank()) {
                            viewModel.postServiceRequest(type, reqTitle, reqDetail)
                            reqTitle = ""
                            reqDetail = ""
                        }
                    },
                    tag = "submit_service_req_btn"
                )
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun AgriOfficerDirectory080(
    state: ThulirAppState,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    CinematicScaffold(
        screenTag = "screen_080",
        showBack = true,
        showDemoBanner = true,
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
                eyebrow = "OFFICIAL EXTENSION OFFICES",
                title = "Agri Officer Directory",
                subtitle = "No fabricated personal mobile numbers. Open official department portals to verify current officer contact details."
            )

            state.officers.forEach { off ->
                GlassFieldCard {
                    Text(off.officeName, style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                    Text("${off.roleTitle} · ${off.district}", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                    Text("Source checked: ${off.verifiedAt}", style = MaterialTheme.typography.labelMedium, color = ThulirColors.InkMuted)
                    Spacer(Modifier.height(8.dp))
                    SecondaryForestButton(
                        text = "Open Official Portal (${off.sourceUrl.removePrefix("https://")})",
                        onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(off.sourceUrl))) }
                    )
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}
