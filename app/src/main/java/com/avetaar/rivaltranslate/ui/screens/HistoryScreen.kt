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
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material.icons.outlined.StarBorder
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.avetaar.rivaltranslate.AppUiState
import com.avetaar.rivaltranslate.data.TranslationEntry
import com.avetaar.rivaltranslate.engine.LanguageCatalog
import com.avetaar.rivaltranslate.ui.components.AuroraPillButton
import com.avetaar.rivaltranslate.ui.components.GlassCard
import com.avetaar.rivaltranslate.ui.copyToClipboard
import com.avetaar.rivaltranslate.ui.rivalStrings
import com.avetaar.rivaltranslate.ui.theme.LocalAuroraColors
import java.text.DateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HistoryScreen(
    state: AppUiState,
    onClear: () -> Unit,
    onToggleFavorite: (Long) -> Unit,
    onDeleteEntry: (Long) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalAuroraColors.current
    val context = LocalContext.current
    val strings = rivalStrings()
    var query by remember { mutableStateOf("") }
    var favoritesOnly by remember { mutableStateOf(false) }

    val filtered = remember(state.history, query, favoritesOnly) {
        val trimmed = query.trim()
        state.history.filter { entry ->
            (!favoritesOnly || entry.favorite) &&
                (trimmed.isEmpty() ||
                    entry.sourceText.contains(trimmed, ignoreCase = true) ||
                    entry.translatedText.contains(trimmed, ignoreCase = true))
        }
    }

    if (state.history.isEmpty()) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Icon(
                imageVector = Icons.Outlined.History,
                contentDescription = null,
                tint = colors.textTertiary.copy(alpha = 0.6f),
                modifier = Modifier.size(56.dp),
            )
            Spacer(Modifier.height(18.dp))
            Text(
                text = strings.HISTORY_TITLE,
                style = MaterialTheme.typography.titleLarge,
                color = colors.textPrimary,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = strings.HISTORY_EMPTY,
                style = MaterialTheme.typography.bodyMedium,
                color = colors.textTertiary,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(110.dp))
        }
        return
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 6.dp, bottom = 132.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                HistorySearchField(query = query, onQueryChange = { query = it }, modifier = Modifier.weight(1f))
                AuroraPillButton(
                    text = strings.FILTER_FAVORITES,
                    onClick = { favoritesOnly = !favoritesOnly },
                    icon = if (favoritesOnly) Icons.Outlined.Star else Icons.Outlined.StarBorder,
                )
            }
        }
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "${filtered.size} ${strings.SAVED}",
                    style = MaterialTheme.typography.labelMedium,
                    color = colors.textTertiary,
                    modifier = Modifier.weight(1f),
                )
                AuroraPillButton(
                    text = strings.HISTORY_CLEAR,
                    onClick = onClear,
                    icon = Icons.Outlined.Delete,
                )
            }
        }
        items(items = filtered) { entry ->
            HistoryCard(
                entry = entry,
                onCopy = { copyToClipboard(context, entry.translatedText, strings.COPIED) },
                onToggleFavorite = { onToggleFavorite(entry.timestamp) },
                onDelete = { onDeleteEntry(entry.timestamp) },
            )
        }
    }
}

@Composable
private fun HistorySearchField(query: String, onQueryChange: (String) -> Unit, modifier: Modifier = Modifier) {
    val colors = LocalAuroraColors.current
    val strings = rivalStrings()
    Row(
        modifier = modifier
            .height(44.dp)
            .clip(CircleShape)
            .background(colors.glass)
            .border(1.dp, colors.glassBorder, CircleShape)
            .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = Icons.Outlined.Search,
            contentDescription = null,
            tint = colors.textTertiary,
            modifier = Modifier.size(16.dp),
        )
        Spacer(Modifier.width(8.dp))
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
                        text = strings.HISTORY_SEARCH,
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.textTertiary,
                    )
                }
                inner()
            },
        )
    }
}

@Composable
private fun HistoryCard(
    entry: TranslationEntry,
    onCopy: () -> Unit,
    onToggleFavorite: () -> Unit,
    onDelete: () -> Unit,
) {
    val colors = LocalAuroraColors.current
    val strings = rivalStrings()
    GlassCard {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "${LanguageCatalog.nameOf(entry.sourceLanguage, strings.UI_LANGUAGE)} ${strings.TO_LANGUAGE} ${LanguageCatalog.nameOf(entry.targetLanguage, strings.UI_LANGUAGE)}",
                style = MaterialTheme.typography.labelSmall,
                color = colors.textSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
            )
            Text(
                text = formatTime(entry.timestamp),
                style = MaterialTheme.typography.labelSmall,
                color = colors.textTertiary,
            )
            IconButton(onClick = onToggleFavorite, modifier = Modifier.size(32.dp)) {
                Icon(
                    imageVector = if (entry.favorite) Icons.Outlined.Star else Icons.Outlined.StarBorder,
                    contentDescription = if (entry.favorite) strings.UNFAVORITE else strings.FAVORITE,
                    tint = if (entry.favorite) colors.ready else colors.textTertiary,
                    modifier = Modifier.size(16.dp),
                )
            }
            IconButton(onClick = onCopy, modifier = Modifier.size(32.dp)) {
                Icon(
                    imageVector = Icons.Outlined.ContentCopy,
                    contentDescription = strings.COPY,
                    tint = colors.accent,
                    modifier = Modifier.size(16.dp),
                )
            }
            IconButton(onClick = onDelete, modifier = Modifier.size(32.dp)) {
                Icon(
                    imageVector = Icons.Outlined.Delete,
                    contentDescription = strings.DELETE_ENTRY,
                    tint = colors.textTertiary,
                    modifier = Modifier.size(16.dp),
                )
            }
        }
        Spacer(Modifier.height(6.dp))
        Text(
            text = entry.sourceText,
            style = MaterialTheme.typography.bodySmall,
            color = colors.textTertiary,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = entry.translatedText,
            style = MaterialTheme.typography.bodyMedium,
            color = colors.textPrimary,
            maxLines = 4,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

private fun formatTime(timestamp: Long): String =
    DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT, Locale.forLanguageTag("ar"))
        .format(Date(timestamp))
