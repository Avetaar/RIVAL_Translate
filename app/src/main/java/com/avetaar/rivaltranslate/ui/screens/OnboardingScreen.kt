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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.avetaar.rivaltranslate.engine.LanguageCatalog
import com.avetaar.rivaltranslate.ui.components.AuroraCapsule
import com.avetaar.rivaltranslate.ui.components.AuroraPillButton
import com.avetaar.rivaltranslate.ui.components.AuroraPrimaryButton
import com.avetaar.rivaltranslate.ui.components.GlassCard
import com.avetaar.rivaltranslate.ui.rivalStrings
import com.avetaar.rivaltranslate.ui.theme.LocalAuroraColors

private val FEATURED_LANGUAGES = listOf("ar", "en", "fr", "es", "de", "tr", "ru", "fa", "ur", "zh", "it", "id")

@Composable
fun OnboardingScreen(
    onDownload: (List<String>) -> Unit,
    onSkip: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = rivalStrings()
    val colors = LocalAuroraColors.current
    var selected by remember { mutableStateOf(setOf("ar", "en")) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 22.dp, vertical = 26.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Text(
            text = strings.ONBOARD_TITLE,
            style = MaterialTheme.typography.displaySmall,
            color = colors.textPrimary,
        )
        Text(
            text = strings.ONBOARD_BODY,
            style = MaterialTheme.typography.bodyMedium,
            color = colors.textSecondary,
        )
        GlassCard {
            FEATURED_LANGUAGES.chunked(3).forEach { rowCodes ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    rowCodes.forEach { code ->
                        val isSelected = code in selected
                        AuroraCapsule(
                            text = LanguageCatalog.nameOf(code, strings.UI_LANGUAGE),
                            selected = isSelected,
                            onClick = {
                                selected = if (isSelected) selected - code else selected + code
                            },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
        }
        Spacer(Modifier.height(4.dp))
        AuroraPrimaryButton(
            text = strings.ONBOARD_ACTION,
            onClick = { onDownload(selected.toList()); onSkip() },
            enabled = selected.isNotEmpty(),
            modifier = Modifier.fillMaxWidth(),
        )
        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            AuroraPillButton(
                text = strings.ONBOARD_SKIP,
                onClick = onSkip,
            )
        }
        Spacer(Modifier.height(20.dp))
    }
}
