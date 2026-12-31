// © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
// Official Channel: https://t.me/RivalStudio
package com.avetaar.rivaltranslate.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.avetaar.rivaltranslate.AppUiState
import com.avetaar.rivaltranslate.data.ThemeMode
import com.avetaar.rivaltranslate.ui.components.AuroraCapsule
import com.avetaar.rivaltranslate.ui.components.GlassCard
import com.avetaar.rivaltranslate.ui.theme.LocalAuroraColors
import com.avetaar.rivaltranslate.ui.theme.RivalPalette
import com.avetaar.rivaltranslate.ui.rivalStrings

@Composable
fun SettingsSheetContent(
    state: AppUiState,
    onThemeChange: (ThemeMode) -> Unit,
    onPaletteChange: (RivalPalette) -> Unit,
    onDynamicColorChange: (Boolean) -> Unit,
    onUiLanguageChange: (String) -> Unit,
    onAutoDetectChange: (Boolean) -> Unit,
    onWifiOnlyChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalAuroraColors.current
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        SectionTitle(rivalStrings().SETTINGS_APPEARANCE)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            ThemeOption(
                text = rivalStrings().THEME_DARK,
                selected = state.themeMode == ThemeMode.Dark,
                onClick = { onThemeChange(ThemeMode.Dark) },
                modifier = Modifier.weight(1f),
            )
            ThemeOption(
                text = rivalStrings().THEME_LIGHT,
                selected = state.themeMode == ThemeMode.Light,
                onClick = { onThemeChange(ThemeMode.Light) },
                modifier = Modifier.weight(1f),
            )
            ThemeOption(
                text = rivalStrings().THEME_SYSTEM,
                selected = state.themeMode == ThemeMode.System,
                onClick = { onThemeChange(ThemeMode.System) },
                modifier = Modifier.weight(1f),
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            ThemeOption(
                text = rivalStrings().THEME_AMOLED,
                selected = state.themeMode == ThemeMode.Amoled,
                onClick = { onThemeChange(ThemeMode.Amoled) },
                modifier = Modifier.weight(1f),
            )
        }

        Spacer(Modifier.height(6.dp))
        SectionTitle(rivalStrings().PALETTE_TITLE)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            PaletteOption(
                text = rivalStrings().PALETTE_LATTICE,
                selected = state.palette == RivalPalette.Lattice,
                onClick = { onPaletteChange(RivalPalette.Lattice) },
                modifier = Modifier.weight(1f),
            )
            PaletteOption(
                text = rivalStrings().PALETTE_TIDAL,
                selected = state.palette == RivalPalette.Tidal,
                onClick = { onPaletteChange(RivalPalette.Tidal) },
                modifier = Modifier.weight(1f),
            )
            PaletteOption(
                text = rivalStrings().PALETTE_NORD,
                selected = state.palette == RivalPalette.Nord,
                onClick = { onPaletteChange(RivalPalette.Nord) },
                modifier = Modifier.weight(1f),
            )
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            GlassCard {
                ToggleRow(
                    text = rivalStrings().SETTING_DYNAMIC_COLOR,
                    checked = state.dynamicColor,
                    onCheckedChange = onDynamicColorChange,
                )
            }
        }

        Spacer(Modifier.height(6.dp))
        SectionTitle(rivalStrings().SETTINGS_LANGUAGE)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            ThemeOption(
                text = rivalStrings().LANG_ARABIC,
                selected = state.uiLanguage == "ar",
                onClick = { onUiLanguageChange("ar") },
                modifier = Modifier.weight(1f),
            )
            ThemeOption(
                text = rivalStrings().LANG_ENGLISH,
                selected = state.uiLanguage == "en",
                onClick = { onUiLanguageChange("en") },
                modifier = Modifier.weight(1f),
            )
        }

        Spacer(Modifier.height(6.dp))
        SectionTitle(rivalStrings().SETTINGS_TRANSLATION)
        GlassCard {
            ToggleRow(
                text = rivalStrings().SETTING_AUTO_DETECT,
                checked = state.autoDetect,
                onCheckedChange = onAutoDetectChange,
            )
            ToggleRow(
                text = rivalStrings().SETTING_WIFI_ONLY,
                checked = state.wifiOnly,
                onCheckedChange = onWifiOnlyChange,
            )
        }

        Spacer(Modifier.height(6.dp))
        SectionTitle(rivalStrings().SETTINGS_ENGINE)
        GlassCard {
            Text(
                text = rivalStrings().SETTINGS_ENGINE_BODY,
                style = MaterialTheme.typography.bodySmall,
                color = colors.textTertiary,
            )
        }

        Spacer(Modifier.height(6.dp))
        SectionTitle(rivalStrings().SETTINGS_ABOUT)
        GlassCard {
            AboutLine(rivalStrings().ABOUT_DEVELOPER)
            AboutLine(rivalStrings().ABOUT_TELEGRAM)
            AboutLine(rivalStrings().ABOUT_CHANNEL)
            AboutLine(rivalStrings().VERSION_LABEL)
            AboutLine(rivalStrings().ABOUT_RIGHTS)
            AboutLine(rivalStrings().ABOUT_NOTICE)
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    val colors = LocalAuroraColors.current
    Text(
        text = text,
        style = MaterialTheme.typography.titleSmall,
        color = colors.textSecondary,
    )
}

@Composable
private fun ThemeOption(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    AuroraCapsule(
        text = text,
        selected = selected,
        onClick = onClick,
        modifier = modifier,
        textStyle = MaterialTheme.typography.labelMedium,
    )
}

@Composable
private fun PaletteOption(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    AuroraCapsule(
        text = text,
        selected = selected,
        onClick = onClick,
        modifier = modifier,
        textStyle = MaterialTheme.typography.labelSmall,
    )
}

@Composable
private fun AboutLine(text: String) {
    val colors = LocalAuroraColors.current
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        color = colors.textPrimary,
    )
}

@Composable
private fun ToggleRow(text: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    val colors = LocalAuroraColors.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = colors.textPrimary,
            modifier = Modifier.weight(1f),
        )
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = colors.onAccent,
                checkedTrackColor = colors.accent,
                uncheckedThumbColor = colors.textTertiary,
                uncheckedTrackColor = colors.field,
            ),
        )
    }
}
