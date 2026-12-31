// © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
// Official Channel: https://t.me/RivalStudio
package com.avetaar.rivaltranslate.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.avetaar.rivaltranslate.data.ThemeMode
import com.avetaar.rivaltranslate.ui.ArabicStrings
import com.avetaar.rivaltranslate.ui.EnglishStrings
import com.avetaar.rivaltranslate.ui.LocalRivalStrings

@Immutable
data class AuroraColors(
    val backgroundTop: Color,
    val backgroundBottom: Color,
    val glow: Color,
    val glass: Color,
    val glassStrong: Color,
    val glassBorder: Color,
    val field: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textTertiary: Color,
    val accent: Color,
    val accentDeep: Color,
    val accentPale: Color,
    val onAccent: Color,
    val ready: Color,
    val danger: Color,
    val scrim: Color,
    val isDark: Boolean,
)

private val DarkAurora = AuroraColors(
    backgroundTop = Color(0xFF0E1B21),
    backgroundBottom = Color(0xFF050608),
    glow = Color(0xFF0095AE),
    glass = Color(0x12FFFFFF),
    glassStrong = Color(0x24FFFFFF),
    glassBorder = Color(0x24FFFFFF),
    field = Color(0xFF182226),
    textPrimary = Color(0xFFDDEAEE),
    textSecondary = Color(0xFFA8BEC6),
    textTertiary = Color(0xFF6F8289),
    accent = Color(0xFF0095AE),
    accentDeep = Color(0xFF00536A),
    accentPale = Color(0xFF004A5E),
    onAccent = Color(0xFFE9FBFF),
    ready = Color(0xFFFFA726),
    danger = Color(0xFFFFB4AB),
    scrim = Color(0xB3000000),
    isDark = true,
)

private val LightAurora = AuroraColors(
    backgroundTop = Color(0xFFF6FAFD),
    backgroundBottom = Color(0xFFE6EDF2),
    glow = Color(0xFF0095AE),
    glass = Color(0xB8FFFFFF),
    glassStrong = Color(0xE6FFFFFF),
    glassBorder = Color(0x1F171D21),
    field = Color(0xFFDBE4EA),
    textPrimary = Color(0xFF171D21),
    textSecondary = Color(0xFF3F484E),
    textTertiary = Color(0xFF6F767C),
    accent = Color(0xFF003A66),
    accentDeep = Color(0xFF003557),
    accentPale = Color(0xFFCAE6FF),
    onAccent = Color(0xFFFFFFFF),
    ready = Color(0xFF995900),
    danger = Color(0xFFBA1A1A),
    scrim = Color(0x59000000),
    isDark = false,
)

val LocalAuroraColors = staticCompositionLocalOf { DarkAurora }

private val RivalTypography = Typography(
    displaySmall = TextStyle(fontSize = 30.sp, fontWeight = FontWeight.Bold, lineHeight = 40.sp),
    headlineMedium = TextStyle(fontSize = 26.sp, fontWeight = FontWeight.Bold, lineHeight = 36.sp),
    titleLarge = TextStyle(fontSize = 21.sp, fontWeight = FontWeight.Bold, lineHeight = 30.sp),
    titleMedium = TextStyle(fontSize = 17.sp, fontWeight = FontWeight.SemiBold, lineHeight = 26.sp),
    titleSmall = TextStyle(fontSize = 15.sp, fontWeight = FontWeight.Medium, lineHeight = 22.sp),
    bodyLarge = TextStyle(fontSize = 17.sp, fontWeight = FontWeight.Normal, lineHeight = 28.sp),
    bodyMedium = TextStyle(fontSize = 15.sp, fontWeight = FontWeight.Normal, lineHeight = 24.sp),
    bodySmall = TextStyle(fontSize = 13.sp, fontWeight = FontWeight.Normal, lineHeight = 20.sp),
    labelLarge = TextStyle(fontSize = 15.sp, fontWeight = FontWeight.SemiBold, lineHeight = 20.sp),
    labelMedium = TextStyle(fontSize = 13.sp, fontWeight = FontWeight.Medium, lineHeight = 18.sp),
    labelSmall = TextStyle(fontSize = 11.sp, fontWeight = FontWeight.Medium, lineHeight = 16.sp),
)

private val RivalShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
)

@Composable
fun RivalTranslateTheme(themeMode: ThemeMode, uiLanguage: String = "ar", content: @Composable () -> Unit) {
    val dark = when (themeMode) {
        ThemeMode.Dark -> true
        ThemeMode.Light -> false
        ThemeMode.System -> isSystemInDarkTheme()
    }
    val aurora = if (dark) DarkAurora else LightAurora
    val colorScheme = if (dark) {
        darkColorScheme(
            primary = aurora.accent,
            onPrimary = aurora.onAccent,
            secondary = aurora.textSecondary,
            background = aurora.backgroundBottom,
            onBackground = aurora.textPrimary,
            surface = aurora.backgroundTop,
            onSurface = aurora.textPrimary,
            outline = aurora.glassBorder,
            surfaceVariant = aurora.field,
            onSurfaceVariant = aurora.textSecondary,
            error = aurora.danger,
            onError = Color(0xFF3A0909),
        )
    } else {
        lightColorScheme(
            primary = aurora.accent,
            onPrimary = aurora.onAccent,
            secondary = aurora.textSecondary,
            background = aurora.backgroundTop,
            onBackground = aurora.textPrimary,
            surface = Color.White,
            onSurface = aurora.textPrimary,
            outline = aurora.glassBorder,
            surfaceVariant = aurora.field,
            onSurfaceVariant = aurora.textSecondary,
            error = aurora.danger,
            onError = Color.White,
        )
    }
    val strings = if (uiLanguage == "en") EnglishStrings else ArabicStrings
    val direction = if (uiLanguage == "en") LayoutDirection.Ltr else LayoutDirection.Rtl
    CompositionLocalProvider(
        LocalAuroraColors provides aurora,
        LocalRivalStrings provides strings,
        LocalLayoutDirection provides direction,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = RivalTypography,
            shapes = RivalShapes,
            content = content,
        )
    }
}
