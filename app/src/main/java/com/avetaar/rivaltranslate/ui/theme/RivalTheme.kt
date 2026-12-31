// © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
// Official Channel: https://t.me/RivalStudio
package com.avetaar.rivaltranslate.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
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

enum class RivalPalette { Lattice, Tidal, Nord }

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

private fun Color.darken(factor: Float): Color =
    Color(red * factor, green * factor, blue * factor, alpha)

private fun latticeDark() = AuroraColors(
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

private fun latticeLight() = AuroraColors(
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

private fun tidalDark() = AuroraColors(
    backgroundTop = Color(0xFF062544),
    backgroundBottom = Color(0xFF001C3B),
    glow = Color(0xFF5ED4FC),
    glass = Color(0x12FFFFFF),
    glassStrong = Color(0x24FFFFFF),
    glassBorder = Color(0x26FFFFFF),
    field = Color(0xFF082B4B),
    textPrimary = Color(0xFFE8F6FF),
    textSecondary = Color(0xFF9FD2EA),
    textTertiary = Color(0xFF6C97B5),
    accent = Color(0xFF5ED4FC),
    accentDeep = Color(0xFF1F8FC7),
    accentPale = Color(0xFF0B3D63),
    onAccent = Color(0xFF062236),
    ready = Color(0xFF92F7BC),
    danger = Color(0xFFFFA8A8),
    scrim = Color(0xB3000000),
    isDark = true,
)

private fun tidalLight() = AuroraColors(
    backgroundTop = Color(0xFFFDFBFF),
    backgroundBottom = Color(0xFFE8EFF5),
    glow = Color(0xFF5ED4FC),
    glass = Color(0xB8FFFFFF),
    glassStrong = Color(0xE6FFFFFF),
    glassBorder = Color(0x1F0B1F2A),
    field = Color(0xFFDCEAF2),
    textPrimary = Color(0xFF0B1F2A),
    textSecondary = Color(0xFF3E5D68),
    textTertiary = Color(0xFF6E8A94),
    accent = Color(0xFF006780),
    accentDeep = Color(0xFF00546A),
    accentPale = Color(0xFFBFE9F5),
    onAccent = Color(0xFFFFFFFF),
    ready = Color(0xFF1E7A5C),
    danger = Color(0xFFB3261E),
    scrim = Color(0x59000000),
    isDark = false,
)

private fun nordDark() = AuroraColors(
    backgroundTop = Color(0xFF343C4B),
    backgroundBottom = Color(0xFF2A303C),
    glow = Color(0xFF88C0D0),
    glass = Color(0x14FFFFFF),
    glassStrong = Color(0x24FFFFFF),
    glassBorder = Color(0x24FFFFFF),
    field = Color(0xFF414C5C),
    textPrimary = Color(0xFFECEFF4),
    textSecondary = Color(0xFFB9C6D8),
    textTertiary = Color(0xFF8C9AAF),
    accent = Color(0xFF88C0D0),
    accentDeep = Color(0xFF5E81AC),
    accentPale = Color(0xFF3B5266),
    onAccent = Color(0xFF1E2A36),
    ready = Color(0xFFA3BE8C),
    danger = Color(0xFFBF616A),
    scrim = Color(0xB3000000),
    isDark = true,
)

private fun nordLight() = AuroraColors(
    backgroundTop = Color(0xFFECEFF4),
    backgroundBottom = Color(0xFFE0E6EE),
    glow = Color(0xFF88C0D0),
    glass = Color(0xB8FFFFFF),
    glassStrong = Color(0xE6FFFFFF),
    glassBorder = Color(0x1F2E3440),
    field = Color(0xFFD8DEE9),
    textPrimary = Color(0xFF232831),
    textSecondary = Color(0xFF4C566A),
    textTertiary = Color(0xFF6E7A8F),
    accent = Color(0xFF5E81AC),
    accentDeep = Color(0xFF4A6A93),
    accentPale = Color(0xFFD8E5F2),
    onAccent = Color(0xFFFFFFFF),
    ready = Color(0xFF4F7A46),
    danger = Color(0xFFBF616A),
    scrim = Color(0x59000000),
    isDark = false,
)

private fun amoled(colors: AuroraColors): AuroraColors = colors.copy(
    backgroundTop = Color(0xFF000000),
    backgroundBottom = Color(0xFF000000),
    field = colors.field.darken(0.55f).copy(alpha = 1f),
    glass = colors.glass.copy(alpha = colors.glass.alpha * 0.85f),
)

val LocalAuroraColors = staticCompositionLocalOf { latticeDark() }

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
fun RivalTranslateTheme(
    themeMode: ThemeMode,
    palette: RivalPalette = RivalPalette.Lattice,
    dynamicColor: Boolean = false,
    uiLanguage: String = "ar",
    content: @Composable () -> Unit,
) {
    val systemDark = isSystemInDarkTheme()
    val dark = when (themeMode) {
        ThemeMode.Dark -> true
        ThemeMode.Light -> false
        ThemeMode.System -> systemDark
        ThemeMode.Amoled -> true
    }
    var aurora = when (palette) {
        RivalPalette.Lattice -> if (dark) latticeDark() else latticeLight()
        RivalPalette.Tidal -> if (dark) tidalDark() else tidalLight()
        RivalPalette.Nord -> if (dark) nordDark() else nordLight()
    }
    if (themeMode == ThemeMode.Amoled) aurora = amoled(aurora)
    if (dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        val context = LocalContext.current
        val dynamic = if (dark) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        aurora = aurora.copy(
            accent = dynamic.primary,
            accentDeep = dynamic.primary.darken(0.72f),
            accentPale = dynamic.primaryContainer,
            onAccent = dynamic.onPrimary,
        )
    }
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
