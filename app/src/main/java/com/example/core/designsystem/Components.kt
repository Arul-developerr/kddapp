package com.example.core.designsystem

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R

enum class DockTab(val routeId: Int) {
    HOME(10),
    SCHEMES(15),
    CREATE(32),
    MARKET(23),
    COMMUNITY(44)
}

@Composable
fun CinematicScaffold(
    screenTag: String,
    showTopBar: Boolean = true,
    showBack: Boolean = true,
    showActions: Boolean = true,
    unreadCount: Int = 0,
    activeTab: DockTab? = null,
    showDemoBanner: Boolean = false,
    demoBannerText: String = "ILLUSTRATIVE DEMO DATA · VERIFY OFFICIAL SOURCES",
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
    onBack: () -> Unit = {},
    onSearch: () -> Unit = {},
    onNotifications: () -> Unit = {},
    onSelectTab: (DockTab) -> Unit = {},
    bottomCta: (@Composable () -> Unit)? = null,
    content: @Composable ColumnScope.(PaddingValues) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ThulirColors.ForestDeep)
            .testTag(screenTag)
    ) {
        // Full-bleed dawn agricultural backdrop fading into deep forest emerald
        Image(
            painter = painterResource(id = R.drawable.img_hero_dawn_paddy_1797010622840),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(380.dp)
                .align(Alignment.TopCenter),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.0f to Color(0xAA062419),
                            0.18f to Color(0x66062419),
                            0.36f to Color(0xDD062419),
                            0.52f to ThulirColors.ForestDeep,
                            1.0f to ThulirColors.ForestDeep
                        )
                    )
                )
        )

        Scaffold(
            containerColor = Color.Transparent,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            topBar = {
                if (showTopBar) {
                    ThulirTopBar(
                        showBack = showBack,
                        showActions = showActions,
                        unreadCount = unreadCount,
                        onBack = onBack,
                        onSearch = onSearch,
                        onNotifications = onNotifications
                    )
                }
            },
            bottomBar = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .imePadding(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (bottomCta != null) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 600.dp)
                                .padding(horizontal = 20.dp, vertical = 8.dp)
                        ) {
                            bottomCta()
                        }
                    }
                    if (showDemoBanner) {
                        Text(
                            text = demoBannerText,
                            style = MaterialTheme.typography.labelMedium,
                            color = ThulirColors.SageSecondary.copy(alpha = 0.8f),
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 2.dp)
                        )
                    }
                    if (activeTab != null) {
                        OrganicDock(
                            activeTab = activeTab,
                            onSelectTab = onSelectTab
                        )
                    }
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.TopCenter
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .widthIn(max = 600.dp)
                        .padding(innerPadding)
                ) {
                    content(innerPadding)
                }
            }
        }
    }
}

@Composable
private fun ThulirTopBar(
    showBack: Boolean,
    showActions: Boolean,
    unreadCount: Int,
    onBack: () -> Unit,
    onSearch: () -> Unit,
    onNotifications: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (showBack) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clip(CircleShape)
                        .background(Color(0x88092C1E))
                        .testTag("nav_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = ThulirColors.IvoryText
                    )
                }
                Spacer(Modifier.width(8.dp))
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 4.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Eco,
                    contentDescription = null,
                    tint = ThulirColors.AccentLime,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text = "thulir",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = ThulirColors.IvoryText
                    )
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text = "துளிர்",
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontFamily = NotoTamilFontFamily,
                        color = ThulirColors.SageSecondary
                    )
                )
            }
        }

        if (showActions) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                IconButton(
                    onClick = onSearch,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clip(CircleShape)
                        .background(Color(0x88092C1E))
                        .testTag("top_search_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = "Search",
                        tint = ThulirColors.IvoryText
                    )
                }
                IconButton(
                    onClick = onNotifications,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clip(CircleShape)
                        .background(Color(0x88092C1E))
                        .testTag("top_notifications_button")
                ) {
                    BadgedBox(
                        badge = {
                            if (unreadCount > 0) {
                                Badge(
                                    containerColor = ThulirColors.LimeEnd,
                                    contentColor = ThulirColors.InkPrimary
                                ) {
                                    Text(unreadCount.coerceAtMost(9).toString())
                                }
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Notifications,
                            contentDescription = "Notifications",
                            tint = ThulirColors.IvoryText
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun EditorialHero(
    eyebrow: String,
    title: String,
    subtitle: String? = null,
    progressFraction: Float? = null,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 6.dp)
    ) {
        Text(
            text = eyebrow.uppercase(),
            style = MaterialTheme.typography.labelMedium.copy(
                letterSpacing = 1.2.sp,
                color = ThulirColors.AccentLime
            )
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.displayMedium,
            color = ThulirColors.IvoryText
        )
        if (!subtitle.isNullOrBlank()) {
            Spacer(Modifier.height(6.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = ThulirColors.SageSecondary
            )
        }
        Spacer(Modifier.height(10.dp))
        if (progressFraction != null) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .clip(CircleShape)
                    .background(Color(0x55DCE9CE))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(progressFraction.coerceIn(0.05f, 1f))
                        .height(4.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.horizontalGradient(
                                listOf(ThulirColors.LimeStart, ThulirColors.LimeEnd)
                            )
                        )
                )
            }
        } else {
            Box(
                modifier = Modifier
                    .width(52.dp)
                    .height(3.dp)
                    .clip(CircleShape)
                    .background(ThulirColors.AccentLime)
            )
        }
    }
}

@Composable
fun GlassFieldCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    selected: Boolean = false,
    content: @Composable ColumnScope.() -> Unit
) {
    val brush = if (selected) {
        Brush.verticalGradient(listOf(ThulirColors.LimeStart.copy(alpha = 0.92f), ThulirColors.SageChip))
    } else {
        Brush.verticalGradient(listOf(ThulirColors.PaperTop, ThulirColors.PaperBottom))
    }
    val borderColor = if (selected) ThulirColors.LimeEnd else ThulirColors.LineSage
    val cardModifier = modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(20.dp))
        .background(brush)
        .border(BorderStroke(1.2.dp, borderColor), RoundedCornerShape(20.dp))
        .let {
            if (onClick != null) it.clickable(onClick = onClick) else it
        }
        .padding(16.dp)

    Column(modifier = cardModifier, content = content)
}

@Composable
fun VignetteCardRow(
    title: String,
    subtitle: String,
    badge: String? = null,
    @DrawableRes imageRes: Int? = null,
    icon: ImageVector? = null,
    selected: Boolean = false,
    tag: String = "",
    onClick: () -> Unit
) {
    GlassFieldCard(
        modifier = if (tag.isNotBlank()) Modifier.testTag(tag) else Modifier,
        onClick = onClick,
        selected = selected
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (icon != null && imageRes == null) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(if (selected) ThulirColors.InkPrimary else ThulirColors.SageChip),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = if (selected) ThulirColors.LimeStart else ThulirColors.InkPrimary
                    )
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                if (!badge.isNullOrBlank()) {
                    StatusPill(text = badge)
                    Spacer(Modifier.height(4.dp))
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = ThulirColors.InkPrimary
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = ThulirColors.InkMuted
                )
            }
            if (imageRes != null) {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(width = 92.dp, height = 72.dp)
                        .clip(RoundedCornerShape(14.dp))
                )
            }
        }
    }
}

@Composable
fun SmartBanner(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val mod = modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(20.dp))
        .background(
            Brush.linearGradient(
                listOf(ThulirColors.RaisedGreenStart, ThulirColors.RaisedGreenEnd)
            )
        )
        .border(1.dp, ThulirColors.AccentLime.copy(alpha = 0.25f), RoundedCornerShape(20.dp))
        .let { if (onClick != null) it.clickable(onClick = onClick) else it }
        .padding(16.dp)
    Column(modifier = mod, content = content)
}

@Composable
fun LimeButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    loading: Boolean = false,
    tag: String = "primary_cta_button"
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(if (pressed && enabled) 0.98f else 1f, label = "limeBtnScale")

    val bgBrush = if (enabled) {
        Brush.horizontalGradient(listOf(ThulirColors.LimeStart, ThulirColors.LimeEnd))
    } else {
        Brush.horizontalGradient(listOf(Color(0x66DCE9CE), Color(0x66B5E94A)))
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .scale(scale)
            .height(54.dp)
            .clip(CircleShape)
            .background(bgBrush)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled && !loading,
                role = Role.Button,
                onClick = onClick
            )
            .testTag(tag),
        contentAlignment = Alignment.Center
    ) {
        if (loading) {
            CircularProgressIndicator(
                modifier = Modifier.size(22.dp),
                strokeWidth = 2.5.dp,
                color = ThulirColors.InkPrimary
            )
        } else {
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge,
                color = if (enabled) ThulirColors.InkPrimary else ThulirColors.InkMuted,
                maxLines = 2,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
    }
}

@Composable
fun SecondaryForestButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    tag: String = ""
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp)
            .clip(CircleShape)
            .background(ThulirColors.RaisedGreenStart)
            .border(1.dp, ThulirColors.AccentLime.copy(alpha = 0.5f), CircleShape)
            .clickable(role = Role.Button, onClick = onClick)
            .let { if (tag.isNotBlank()) it.testTag(tag) else it },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            color = ThulirColors.IvoryText,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
    }
}

@Composable
fun ThulirChoiceChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bg = if (selected) ThulirColors.LimeEnd else ThulirColors.RaisedGreenStart
    val fg = if (selected) ThulirColors.InkPrimary else ThulirColors.IvoryText
    Row(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clip(CircleShape)
            .background(bg)
            .border(1.dp, if (selected) ThulirColors.LimeStart else ThulirColors.SageSecondary.copy(alpha = 0.3f), CircleShape)
            .clickable(role = Role.Checkbox, onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        if (selected) {
            Icon(
                imageVector = Icons.Filled.Check,
                contentDescription = null,
                tint = fg,
                modifier = Modifier.size(16.dp)
            )
        }
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
            color = fg
        )
    }
}

@Composable
fun StatusPill(
    text: String,
    isWarning: Boolean = false,
    isError: Boolean = false,
    isGold: Boolean = false
) {
    val (bg, fg) = when {
        isError -> ThulirColors.ErrorBg to ThulirColors.ErrorOnIvory
        isWarning -> ThulirColors.WarningBg to ThulirColors.WarningOnIvory
        isGold -> ThulirColors.GoldBadge to ThulirColors.InkPrimary
        else -> ThulirColors.SageChip to ThulirColors.InkPrimary
    }
    Surface(
        shape = CircleShape,
        color = bg
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
            color = fg,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun ThulirField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String = "",
    error: String? = null,
    singleLine: Boolean = true,
    keyboardType: KeyboardType = KeyboardType.Text,
    tag: String = "",
    onDone: (() -> Unit)? = null
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium.copy(color = ThulirColors.SageSecondary),
            modifier = Modifier.padding(bottom = 4.dp)
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = {
                Text(placeholder, color = ThulirColors.InkMuted)
            },
            singleLine = singleLine,
            isError = error != null,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            keyboardActions = KeyboardActions(onDone = { onDone?.invoke() }),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = ThulirColors.PaperTop,
                unfocusedContainerColor = ThulirColors.PaperTop,
                focusedTextColor = ThulirColors.InkPrimary,
                unfocusedTextColor = ThulirColors.InkPrimary,
                focusedBorderColor = ThulirColors.LimeEnd,
                unfocusedBorderColor = ThulirColors.LineSage,
                errorBorderColor = ThulirColors.ErrorOnIvory,
                cursorColor = ThulirColors.InkPrimary
            ),
            modifier = Modifier
                .fillMaxWidth()
                .let { if (tag.isNotBlank()) it.testTag(tag) else it }
        )
        if (!error.isNullOrBlank()) {
            Text(
                text = error,
                style = MaterialTheme.typography.labelMedium,
                color = Color(0xFFFFB4AB),
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
fun OtpSixCellInput(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    BasicTextField(
        value = value,
        onValueChange = { next ->
            val digits = next.filter { it.isDigit() }.take(6)
            onValueChange(digits)
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = modifier
            .fillMaxWidth()
            .testTag("otp_input_field"),
        decorationBox = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                repeat(6) { index ->
                    val char = value.getOrNull(index)?.toString() ?: ""
                    val active = value.length == index
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(ThulirColors.PaperTop)
                            .border(
                                width = if (active) 2.dp else 1.dp,
                                color = if (active) ThulirColors.LimeEnd else ThulirColors.LineSage,
                                shape = RoundedCornerShape(14.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = char,
                            style = MaterialTheme.typography.titleLarge,
                            color = ThulirColors.InkPrimary
                        )
                    }
                }
            }
        }
    )
}

@Composable
fun OrganicDock(
    activeTab: DockTab,
    onSelectTab: (DockTab) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 600.dp)
            .padding(horizontal = 12.dp, vertical = 6.dp),
        contentAlignment = Alignment.BottomCenter
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(66.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(ThulirColors.DockBg)
                .border(1.dp, ThulirColors.AccentLime.copy(alpha = 0.2f), RoundedCornerShape(28.dp))
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            DockItem("Home", Icons.Filled.Home, activeTab == DockTab.HOME, "dock_home") {
                onSelectTab(DockTab.HOME)
            }
            DockItem("Schemes", Icons.Filled.AccountBalance, activeTab == DockTab.SCHEMES, "dock_schemes") {
                onSelectTab(DockTab.SCHEMES)
            }
            Spacer(Modifier.width(56.dp))
            DockItem("Market", Icons.Filled.Storefront, activeTab == DockTab.MARKET, "dock_market") {
                onSelectTab(DockTab.MARKET)
            }
            DockItem("Community", Icons.Filled.Groups, activeTab == DockTab.COMMUNITY, "dock_community") {
                onSelectTab(DockTab.COMMUNITY)
            }
        }

        // Raised circular luminous Create CTA
        Box(
            modifier = Modifier
                .offset(y = (-14).dp)
                .size(58.dp)
                .clip(CircleShape)
                .background(
                    Brush.linearGradient(listOf(ThulirColors.LimeStart, ThulirColors.LimeEnd))
                )
                .border(3.dp, ThulirColors.ForestDeep, CircleShape)
                .clickable(
                    role = Role.Button,
                    onClick = { onSelectTab(DockTab.CREATE) }
                )
                .semantics { contentDescription = "Create listing" }
                .testTag("dock_create"),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = "Create listing",
                tint = ThulirColors.InkPrimary,
                modifier = Modifier.size(30.dp)
            )
        }
    }
}

@Composable
private fun DockItem(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    tag: String,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(18.dp))
            .background(if (selected) ThulirColors.LimeEnd else Color.Transparent)
            .clickable(role = Role.Tab, onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 6.dp)
            .testTag(tag),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (selected) ThulirColors.InkPrimary else ThulirColors.SageSecondary,
            modifier = Modifier.size(20.dp)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium.copy(
                fontSize = 11.sp,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
            ),
            color = if (selected) ThulirColors.InkPrimary else ThulirColors.SageSecondary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun AccessibleTrendChart(
    title: String,
    unitLabel: String,
    points: List<Pair<String, Long?>>,
    formatter: (Long) -> String
) {
    GlassFieldCard {
        Text(title, style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
        Text(unitLabel, style = MaterialTheme.typography.labelMedium, color = ThulirColors.InkMuted)
        Spacer(Modifier.height(12.dp))
        val nonNull = points.mapNotNull { it.second }
        if (nonNull.isNotEmpty()) {
            val minV = nonNull.minOrNull() ?: 0L
            val maxV = (nonNull.maxOrNull() ?: 1L).coerceAtLeast(minV + 1L)
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp)
                    .padding(horizontal = 6.dp)
            ) {
                val stepX = if (points.size > 1) size.width / (points.size - 1) else size.width
                var path = Path()
                var segmentStarted = false
                points.forEachIndexed { idx, (_, value) ->
                    val x = idx * stepX
                    if (value == null) {
                        if (segmentStarted) {
                            drawPath(path, ThulirColors.RaisedGreenStart, style = Stroke(width = 6f, cap = StrokeCap.Round))
                            path = Path()
                            segmentStarted = false
                        }
                    } else {
                        val norm = (value - minV).toFloat() / (maxV - minV).toFloat()
                        val y = size.height - 16f - norm * (size.height - 32f)
                        if (!segmentStarted) {
                            path.moveTo(x, y)
                            segmentStarted = true
                        } else {
                            path.lineTo(x, y)
                        }
                        drawCircle(
                            color = ThulirColors.InkPrimary,
                            radius = 7f,
                            center = Offset(x, y)
                        )
                    }
                }
                if (segmentStarted) {
                    drawPath(path, ThulirColors.RaisedGreenStart, style = Stroke(width = 6f, cap = StrokeCap.Round))
                }
            }
            Spacer(Modifier.height(10.dp))
            HorizontalDivider(color = ThulirColors.LineSage)
            Spacer(Modifier.height(8.dp))
            // Accessible tabular equivalent (never rely on chart alone)
            points.forEach { (label, value) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(label, style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                    Text(
                        text = value?.let(formatter) ?: "No report (gap)",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = if (value == null) ThulirColors.WarningOnIvory else ThulirColors.InkPrimary
                    )
                }
            }
        }
    }
}
