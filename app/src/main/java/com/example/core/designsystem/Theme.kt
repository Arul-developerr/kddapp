package com.example.core.designsystem

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.shape.RoundedCornerShape
import com.example.R

object ThulirColors {
    val ForestDeep = Color(0xFF062419)
    val ForestSurface = Color(0xFF092C1E)
    val RaisedGreenStart = Color(0xFF214D32)
    val RaisedGreenEnd = Color(0xFF163B25)
    val IvoryText = Color(0xFFFFFCEF)
    val SageSecondary = Color(0xFFDCE9CE)
    val PaperTop = Color(0xFFFFFDF4)
    val PaperBottom = Color(0xFFE6E5C8)
    val InkPrimary = Color(0xFF142F23)
    val InkMuted = Color(0xFF4B5F4F)
    val LimeStart = Color(0xFFEFFFA3)
    val LimeEnd = Color(0xFFB5E94A)
    val AccentLime = Color(0xFFDAFA72)
    val SageChip = Color(0xFFE5EFC4)
    val LineSage = Color(0xFFD5DFBA)
    val GoldBadge = Color(0xFFD7C778)
    val WarningOnIvory = Color(0xFF7F4D1D)
    val ErrorOnIvory = Color(0xFFA33E33)
    val WarningBg = Color(0xFFFFF3E0)
    val ErrorBg = Color(0xFFFDECEA)
    val DockBg = Color(0xEE0A2B1D)
}

val FrauncesFontFamily = FontFamily(
    Font(R.font.fraunces, FontWeight.Normal),
    Font(R.font.fraunces, FontWeight.SemiBold),
    Font(R.font.fraunces, FontWeight.Bold)
)

val ManropeFontFamily = FontFamily(
    Font(R.font.manrope, FontWeight.Normal),
    Font(R.font.manrope, FontWeight.Medium),
    Font(R.font.manrope, FontWeight.SemiBold),
    Font(R.font.manrope, FontWeight.Bold)
)

val NotoTamilFontFamily = FontFamily(
    Font(R.font.noto_sans_tamil, FontWeight.Normal),
    Font(R.font.noto_sans_tamil, FontWeight.Medium),
    Font(R.font.noto_sans_tamil, FontWeight.SemiBold),
    Font(R.font.noto_sans_tamil, FontWeight.Bold)
)

private val ThulirColorScheme = darkColorScheme(
    primary = ThulirColors.LimeEnd,
    onPrimary = ThulirColors.InkPrimary,
    primaryContainer = ThulirColors.RaisedGreenStart,
    onPrimaryContainer = ThulirColors.IvoryText,
    secondary = ThulirColors.AccentLime,
    onSecondary = ThulirColors.InkPrimary,
    secondaryContainer = ThulirColors.SageChip,
    onSecondaryContainer = ThulirColors.InkPrimary,
    tertiary = ThulirColors.GoldBadge,
    onTertiary = ThulirColors.InkPrimary,
    background = ThulirColors.ForestDeep,
    onBackground = ThulirColors.IvoryText,
    surface = ThulirColors.ForestSurface,
    onSurface = ThulirColors.IvoryText,
    surfaceVariant = ThulirColors.PaperTop,
    onSurfaceVariant = ThulirColors.InkPrimary,
    outline = ThulirColors.LineSage,
    error = ThulirColors.ErrorOnIvory,
    onError = ThulirColors.IvoryText
)

private val ThulirShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp)
)

fun thulirTypography(isTamil: Boolean): Typography {
    val displayFamily = if (isTamil) NotoTamilFontFamily else FrauncesFontFamily
    val bodyFamily = if (isTamil) NotoTamilFontFamily else ManropeFontFamily
    val lineMult = if (isTamil) 1.48f else 1.28f

    return Typography(
        displayMedium = TextStyle(
            fontFamily = displayFamily,
            fontWeight = FontWeight.Normal,
            fontSize = if (isTamil) 28.sp else 34.sp,
            lineHeight = if (isTamil) 42.sp else 40.sp,
            color = ThulirColors.IvoryText
        ),
        headlineMedium = TextStyle(
            fontFamily = displayFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = if (isTamil) 22.sp else 26.sp,
            lineHeight = (24 * lineMult).sp,
            color = ThulirColors.IvoryText
        ),
        titleLarge = TextStyle(
            fontFamily = bodyFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            lineHeight = (20 * lineMult).sp
        ),
        titleMedium = TextStyle(
            fontFamily = bodyFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
            lineHeight = (16 * lineMult).sp
        ),
        bodyLarge = TextStyle(
            fontFamily = bodyFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 15.sp,
            lineHeight = (15 * lineMult).sp
        ),
        bodyMedium = TextStyle(
            fontFamily = bodyFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp,
            lineHeight = (14 * lineMult).sp
        ),
        labelLarge = TextStyle(
            fontFamily = bodyFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            lineHeight = (15 * lineMult).sp
        ),
        labelMedium = TextStyle(
            fontFamily = bodyFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 12.sp,
            lineHeight = (12 * lineMult).sp
        )
    )
}

@Composable
fun ThulirTheme(
    isTamil: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ThulirColorScheme,
        typography = thulirTypography(isTamil),
        shapes = ThulirShapes,
        content = content
    )
}
