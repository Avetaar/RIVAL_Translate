// © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
// Official Channel: https://t.me/RivalStudio
package com.avetaar.rivaltranslate.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.avetaar.rivaltranslate.AppUiState
import com.avetaar.rivaltranslate.engine.AppLanguage
import com.avetaar.rivaltranslate.engine.LanguageCatalog
import com.avetaar.rivaltranslate.ui.RivalText
import com.avetaar.rivaltranslate.ui.components.AuroraPillButton
import com.avetaar.rivaltranslate.ui.components.GlassCard
import com.avetaar.rivaltranslate.ui.theme.LocalAuroraColors
import com.avetaar.rivaltranslate.ui.rivalStrings

@Composable
fun LanguagesScreen(
    state: AppUiState,
    onDownload: (String) -> Unit,
    onDelete: (String) -> Unit,
    onDeleteAll: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalAuroraColors.current
    var query by remember { mutableStateOf("") }
    var confirmDeleteAll by remember { mutableStateOf(false) }

    val filtered = remember(query) {
        val trimmed = query.trim()
        if (trimmed.isEmpty()) {
            LanguageCatalog.languages
        } else {
            LanguageCatalog.languages.filter { language ->
                language.arabicName.contains(trimmed) ||
                    language.englishName.contains(trimmed, ignoreCase = true) ||
                    language.nativeName.contains(trimmed, ignoreCase = true) ||
                    language.code.contains(trimmed, ignoreCase = true)
            }
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        Column(Modifier.padding(horizontal = 18.dp)) {
            GlassCard(contentPadding = PaddingValues(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            text = rivalStrings().PACK_INSTALLED_COUNT,
                            style = MaterialTheme.typography.labelMedium,
                            color = colors.textTertiary,
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = state.downloadedPacks.size.toString(),
                                style = MaterialTheme.typography.headlineMedium,
                                color = colors.textPrimary,
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = "${rivalStrings().OF_TOTAL} ${LanguageCatalog.languages.size}",
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.textTertiary,
                            )
                        }
                    }
                    Text(
                        text = rivalStrings().PACK_ESTIMATE,
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.textTertiary,
                    )
                }
                Spacer(Modifier.height(8.dp))
                Text(
                    text = rivalStrings().LANGUAGES_HINT,
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textTertiary,
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "${rivalStrings().STORAGE_ESTIMATE}: ${state.downloadedPacks.size * PACK_SIZE_MB} ${rivalStrings().MB}",
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.textTertiary,
                )
            }
            Spacer(Modifier.height(12.dp))
            SearchField(query = query, onQueryChange = { query = it })
            Spacer(Modifier.height(8.dp))
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 6.dp, bottom = 132.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            items(items = filtered, key = { language -> language.code }) { language ->
                LanguagePackRow(
                    language = language,
                    downloaded = language.code in state.downloadedPacks,
                    downloading = language.code in state.downloadingPacks,
                    onDownload = { onDownload(language.code) },
                    onDelete = { onDelete(language.code) },
                )
            }
            if (filtered.isEmpty()) {
                item {
                    Text(
                        text = rivalStrings().LANGUAGES_EMPTY_SEARCH,
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.textTertiary,
                        modifier = Modifier.padding(top = 24.dp),
                    )
                }
            }
            if (state.downloadedPacks.isNotEmpty()) {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        if (confirmDeleteAll) {
                            AuroraPillButton(
                                text = rivalStrings().CONFIRM_DELETE_ALL,
                                onClick = {
                                    confirmDeleteAll = false
                                    onDeleteAll()
                                },
                                modifier = Modifier.weight(1f),
                            )
                            AuroraPillButton(
                                text = rivalStrings().CANCEL,
                                onClick = { confirmDeleteAll = false },
                                modifier = Modifier.weight(1f),
                            )
                        } else {
                            AuroraPillButton(
                                text = rivalStrings().DELETE_ALL_PACKS,
                                onClick = { confirmDeleteAll = true },
                                icon = Icons.Outlined.Delete,
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                }
            }
        }
    }
}

private const val PACK_SIZE_MB = 30

@Composable
private fun SearchField(query: String, onQueryChange: (String) -> Unit) {
    val colors = LocalAuroraColors.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .clip(CircleShape)
            .background(colors.glass)
            .border(1.dp, colors.glassBorder, CircleShape)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = Icons.Outlined.Search,
            contentDescription = null,
            tint = colors.textTertiary,
            modifier = Modifier.size(18.dp),
        )
        Spacer(Modifier.width(10.dp))
        BasicTextField(
            value = query,
            onValueChange = onQueryChange,
            singleLine = true,
            modifier = Modifier.weight(1f),
            textStyle = MaterialTheme.typography.bodyMedium.copy(color = colors.textPrimary),
            cursorBrush = SolidColor(colors.accent),
            decorationBox = { inner ->
                if (query.isEmpty()) {
                    Text(
                        text = rivalStrings().LANGUAGES_SEARCH,
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.textTertiary,
                    )
                }
                inner()
            },
        )
        if (query.isNotEmpty()) {
            IconButton(onClick = { onQueryChange("") }, modifier = Modifier.size(30.dp)) {
                Icon(
                    imageVector = Icons.Outlined.Close,
                    contentDescription = rivalStrings().CLEAR_INPUT,
                    tint = colors.textTertiary,
                    modifier = Modifier.size(16.dp),
                )
            }
        }
    }
}

@Composable
private fun LanguagePackRow(
    language: AppLanguage,
    downloaded: Boolean,
    downloading: Boolean,
    onDownload: () -> Unit,
    onDelete: () -> Unit,
) {
    val colors = LocalAuroraColors.current
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = LanguageCatalog.displayName(language, rivalStrings().UI_LANGUAGE),
                    style = MaterialTheme.typography.titleMedium,
                    color = colors.textPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = "${language.nativeName} · ${language.code.uppercase()}",
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textTertiary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            when {
                downloading -> Row(verticalAlignment = Alignment.CenterVertically) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(18.dp),
                        color = colors.accent,
                        strokeWidth = 2.dp,
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = rivalStrings().PACK_DOWNLOADING,
                        style = MaterialTheme.typography.labelMedium,
                        color = colors.textSecondary,
                    )
                }
                downloaded -> Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = rivalStrings().PACK_READY,
                        style = MaterialTheme.typography.labelMedium,
                        color = colors.ready,
                    )
                    IconButton(onClick = onDelete, modifier = Modifier.size(40.dp)) {
                        Icon(
                            imageVector = Icons.Outlined.Delete,
                            contentDescription = rivalStrings().PACK_DELETE_CONFIRM,
                            tint = colors.textTertiary,
                            modifier = Modifier.size(19.dp),
                        )
                    }
                }
                else -> AuroraPillButton(
                    text = rivalStrings().PACK_DOWNLOAD,
                    onClick = onDownload,
                    icon = Icons.Outlined.Download,
                )
            }
        }
    }
}
