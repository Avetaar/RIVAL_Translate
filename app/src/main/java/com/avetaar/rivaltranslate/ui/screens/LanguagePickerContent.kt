// © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
// Official Channel: https://t.me/RivalStudio
package com.avetaar.rivaltranslate.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.avetaar.rivaltranslate.AppUiState
import com.avetaar.rivaltranslate.engine.LanguageCatalog
import com.avetaar.rivaltranslate.ui.RivalText
import com.avetaar.rivaltranslate.ui.theme.LocalAuroraColors
import com.avetaar.rivaltranslate.ui.rivalStrings

@Composable
fun LanguagePickerContent(
    selectedCode: String,
    state: AppUiState,
    onSelect: (String) -> Unit,
    onDownload: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalAuroraColors.current
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(items = LanguageCatalog.languages, key = { language -> language.code }) { language ->
            val downloaded = language.code in state.downloadedPacks
            val downloading = language.code in state.downloadingPacks
            val selected = language.code == selectedCode
            val shape = RoundedCornerShape(18.dp)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(shape)
                    .background(if (selected) colors.accent.copy(alpha = 0.16f) else colors.glass)
                    .border(
                        width = 1.dp,
                        color = if (selected) colors.accent.copy(alpha = 0.55f) else colors.glassBorder,
                        shape = shape,
                    )
                    .clickable {
                        if (downloaded) onSelect(language.code) else onDownload(language.code)
                    }
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(Modifier.weight(1f)) {
                    Text(
                        text = LanguageCatalog.displayName(language, rivalStrings().UI_LANGUAGE),
                        style = MaterialTheme.typography.titleSmall,
                        color = colors.textPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = language.nativeName,
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.textTertiary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                when {
                    downloading -> CircularProgressIndicator(
                        modifier = Modifier.size(18.dp),
                        color = colors.accent,
                        strokeWidth = 2.dp,
                    )
                    downloaded -> Icon(
                        imageVector = Icons.Outlined.Check,
                        contentDescription = rivalStrings().PACK_READY,
                        tint = if (selected) colors.accent else colors.ready,
                        modifier = Modifier.size(20.dp),
                    )
                    else -> Icon(
                        imageVector = Icons.Outlined.Download,
                        contentDescription = rivalStrings().PACK_DOWNLOAD,
                        tint = colors.textTertiary,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
        }
    }
}
