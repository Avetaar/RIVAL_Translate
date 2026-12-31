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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.avetaar.rivaltranslate.AppUiState
import com.avetaar.rivaltranslate.data.ThemeMode
import com.avetaar.rivaltranslate.ui.RivalText
import com.avetaar.rivaltranslate.ui.components.AuroraCapsule
import com.avetaar.rivaltranslate.ui.components.GlassCard
import com.avetaar.rivaltranslate.ui.theme.LocalAuroraColors

@Composable
fun SettingsSheetContent(
    state: AppUiState,
    onThemeChange: (ThemeMode) -> Unit,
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
        SectionTitle(RivalText.SETTINGS_APPEARANCE)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            ThemeOption(
                text = RivalText.THEME_DARK,
                selected = state.themeMode == ThemeMode.Dark,
                onClick = { onThemeChange(ThemeMode.Dark) },
                modifier = Modifier.weight(1f),
            )
            ThemeOption(
                text = RivalText.THEME_LIGHT,
                selected = state.themeMode == ThemeMode.Light,
                onClick = { onThemeChange(ThemeMode.Light) },
                modifier = Modifier.weight(1f),
            )
            ThemeOption(
                text = RivalText.THEME_SYSTEM,
                selected = state.themeMode == ThemeMode.System,
                onClick = { onThemeChange(ThemeMode.System) },
                modifier = Modifier.weight(1f),
            )
        }

        Spacer(Modifier.height(6.dp))
        SectionTitle(RivalText.SETTINGS_TRANSLATION)
        GlassCard {
            ToggleRow(
                text = RivalText.SETTING_AUTO_DETECT,
                checked = state.autoDetect,
                onCheckedChange = onAutoDetectChange,
            )
            ToggleRow(
                text = RivalText.SETTING_WIFI_ONLY,
                checked = state.wifiOnly,
                onCheckedChange = onWifiOnlyChange,
            )
        }

        Spacer(Modifier.height(6.dp))
        SectionTitle(RivalText.SETTINGS_ENGINE)
        GlassCard {
            Text(
                text = RivalText.SETTINGS_ENGINE_BODY,
                style = MaterialTheme.typography.bodySmall,
                color = colors.textTertiary,
            )
        }

        Spacer(Modifier.height(6.dp))
        SectionTitle(RivalText.SETTINGS_ABOUT)
        GlassCard {
            AboutLine(RivalText.ABOUT_DEVELOPER)
            AboutLine(RivalText.ABOUT_TELEGRAM)
            AboutLine(RivalText.ABOUT_CHANNEL)
            AboutLine(RivalText.VERSION_LABEL)
            AboutLine(RivalText.ABOUT_RIGHTS)
            AboutLine(RivalText.ABOUT_NOTICE)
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
