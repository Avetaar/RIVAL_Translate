// © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
// Official Channel: https://t.me/RivalStudio
package com.avetaar.rivaltranslate.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.CloudUpload
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Insights
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.SystemUpdate
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.avetaar.rivaltranslate.AppUiState
import com.avetaar.rivaltranslate.AppViewModel
import com.avetaar.rivaltranslate.data.Phrases
import com.avetaar.rivaltranslate.data.UpdateChecker
import com.avetaar.rivaltranslate.engine.LanguageCatalog
import com.avetaar.rivaltranslate.ui.components.AuroraPillButton
import com.avetaar.rivaltranslate.ui.components.AuroraPrimaryButton
import com.avetaar.rivaltranslate.ui.components.GlassCard
import com.avetaar.rivaltranslate.ui.rivalStrings
import com.avetaar.rivaltranslate.ui.theme.LocalAuroraColors
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private enum class ToolRoute { Menu, Phrases, Vocabulary, Stats, Backup, Update }

@Composable
fun ToolsScreen(
    state: AppUiState,
    viewModel: AppViewModel,
    modifier: Modifier = Modifier,
) {
    var route by remember { mutableStateOf(ToolRoute.Menu) }

    BackHandler(enabled = route != ToolRoute.Menu) { route = ToolRoute.Menu }

    when (route) {
        ToolRoute.Menu -> ToolsMenu(modifier = modifier, onOpen = { route = it })
        ToolRoute.Phrases -> PhrasesScreen(state = state, viewModel = viewModel, onBack = { route = ToolRoute.Menu }, modifier = modifier)
        ToolRoute.Vocabulary -> VocabularyScreen(state = state, viewModel = viewModel, onBack = { route = ToolRoute.Menu }, modifier = modifier)
        ToolRoute.Stats -> StatsScreen(state = state, onBack = { route = ToolRoute.Menu }, modifier = modifier)
        ToolRoute.Backup -> BackupScreen(viewModel = viewModel, onBack = { route = ToolRoute.Menu }, modifier = modifier)
        ToolRoute.Update -> UpdateScreen(onBack = { route = ToolRoute.Menu }, modifier = modifier)
    }
}

@Composable
private fun SubHeader(title: String, onBack: () -> Unit) {
    val colors = LocalAuroraColors.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = onBack) {
            Icon(
                imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                contentDescription = rivalStrings().BACK,
                tint = colors.textSecondary,
            )
        }
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = colors.textPrimary,
        )
    }
}

@Composable
private fun ToolsMenu(onOpen: (ToolRoute) -> Unit, modifier: Modifier = Modifier) {
    val strings = rivalStrings()
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 6.dp, bottom = 132.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item {
            ToolCard(strings.TOOL_PHRASES, strings.TOOL_PHRASES_DESC, Icons.Outlined.Translate) { onOpen(ToolRoute.Phrases) }
        }
        item {
            ToolCard(strings.TOOL_VOCAB, strings.TOOL_VOCAB_DESC, Icons.Outlined.Bookmarks) { onOpen(ToolRoute.Vocabulary) }
        }
        item {
            ToolCard(strings.TOOL_STATS, strings.TOOL_STATS_DESC, Icons.Outlined.Insights) { onOpen(ToolRoute.Stats) }
        }
        item {
            ToolCard(strings.TOOL_BACKUP, strings.TOOL_BACKUP_DESC, Icons.Outlined.CloudUpload) { onOpen(ToolRoute.Backup) }
        }
        item {
            ToolCard(strings.TOOL_UPDATE, strings.TOOL_UPDATE_DESC, Icons.Outlined.SystemUpdate) { onOpen(ToolRoute.Update) }
        }
    }
}

@Composable
private fun ToolCard(title: String, description: String, icon: ImageVector, onClick: () -> Unit) {
    val colors = LocalAuroraColors.current
    GlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = colors.accent, modifier = Modifier.size(22.dp))
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium, color = colors.textPrimary)
                Text(description, style = MaterialTheme.typography.bodySmall, color = colors.textTertiary)
            }
        }
    }
}

@Composable
private fun PhrasesScreen(
    state: AppUiState,
    viewModel: AppViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = rivalStrings()
    val colors = LocalAuroraColors.current
    val scope = rememberCoroutineScope()
    val uiLanguage = strings.UI_LANGUAGE
    var categoryIndex by remember { mutableStateOf(0) }
    var translations by remember { mutableStateOf<Map<String, String>>(emptyMap()) }
    var loading by remember { mutableStateOf(false) }
    val target = state.targetLanguage
    val canTranslate = "ar" in state.downloadedPacks && target in state.downloadedPacks && target != "ar"

    LaunchedEffect(target, state.downloadedPacks) {
        if (!canTranslate) {
            translations = emptyMap()
            return@LaunchedEffect
        }
        loading = true
        val all = Phrases.all
        val result = viewModel.translateMany(all, "ar", target)
        translations = all.zip(result).toMap()
        loading = false
    }

    Column(modifier = modifier.fillMaxSize().padding(horizontal = 18.dp)) {
        SubHeader(strings.TOOL_PHRASES, onBack)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(bottom = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Phrases.categories.forEachIndexed { index, category ->
                val title = if (uiLanguage == "en") category.titleEn else category.titleAr
                AuroraPillButton(
                    text = title,
                    onClick = { categoryIndex = index },
                )
            }
        }
        val category = Phrases.categories.getOrElse(categoryIndex) { Phrases.categories.first() }
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 132.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            items(items = category.phrases) { phrase ->
                GlassCard(
                    shape = RoundedCornerShape(20.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(phrase, style = MaterialTheme.typography.bodyLarge, color = colors.textPrimary)
                            val translated = translations[phrase]
                            if (!translated.isNullOrBlank()) {
                                Text(translated, style = MaterialTheme.typography.bodyMedium, color = colors.textSecondary)
                            } else if (loading && canTranslate) {
                                Text("…", style = MaterialTheme.typography.bodyMedium, color = colors.textTertiary)
                            }
                        }
                        IconButton(
                            onClick = { scope.launch { viewModel.submitSharedText(phrase) } },
                            modifier = Modifier.size(34.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Translate,
                                contentDescription = strings.TAB_TRANSLATE,
                                tint = colors.accent,
                                modifier = Modifier.size(17.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun VocabularyScreen(
    state: AppUiState,
    viewModel: AppViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = rivalStrings()
    val colors = LocalAuroraColors.current

    Column(modifier = modifier.fillMaxSize().padding(horizontal = 18.dp)) {
        SubHeader(strings.TOOL_VOCAB, onBack)
        if (state.vocabulary.isEmpty()) {
            Text(
                text = strings.VOCAB_EMPTY,
                style = MaterialTheme.typography.bodyMedium,
                color = colors.textTertiary,
                modifier = Modifier.padding(top = 24.dp),
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 132.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                items(items = state.vocabulary) { entry ->
                    GlassCard(
                        shape = RoundedCornerShape(20.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text(entry.sourceWord, style = MaterialTheme.typography.titleMedium, color = colors.textPrimary)
                                Text(entry.translatedWord, style = MaterialTheme.typography.bodyMedium, color = colors.textSecondary)
                                Text(
                                    text = "${LanguageCatalog.nameOf(entry.sourceLanguage, strings.UI_LANGUAGE)} → ${LanguageCatalog.nameOf(entry.targetLanguage, strings.UI_LANGUAGE)}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = colors.textTertiary,
                                )
                            }
                            IconButton(
                                onClick = { viewModel.deleteVocabularyEntry(entry.timestamp) },
                                modifier = Modifier.size(36.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Delete,
                                    contentDescription = strings.DELETE_ENTRY,
                                    tint = colors.textTertiary,
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatsScreen(
    state: AppUiState,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = rivalStrings()
    val colors = LocalAuroraColors.current
    val history = state.history
    val favorites = history.count { it.favorite }
    val topPairs = remember(history) {
        history.groupingBy { "${it.sourceLanguage}>${it.targetLanguage}" }.eachCount()
            .entries.sortedByDescending { it.value }.take(5)
    }
    val topLanguages = remember(history) {
        history.flatMap { listOf(it.sourceLanguage, it.targetLanguage) }
            .groupingBy { it }.eachCount()
            .entries.sortedByDescending { it.value }.take(5)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        SubHeader(strings.TOOL_STATS, onBack)
        GlassCard {
            Text(strings.STATS_TOTAL, style = MaterialTheme.typography.labelMedium, color = colors.textTertiary)
            Text(history.size.toString(), style = MaterialTheme.typography.headlineMedium, color = colors.textPrimary)
        }
        GlassCard {
            Text(strings.STATS_FAVORITES, style = MaterialTheme.typography.labelMedium, color = colors.textTertiary)
            Text(favorites.toString(), style = MaterialTheme.typography.headlineMedium, color = colors.textPrimary)
        }
        GlassCard {
            Text(strings.STATS_TOP_PAIRS, style = MaterialTheme.typography.labelMedium, color = colors.textTertiary)
            Spacer(Modifier.height(6.dp))
            topPairs.forEach { pair ->
                val codes = pair.key.split(">")
                val label = LanguageCatalog.nameOf(codes.getOrElse(0) { "" }, strings.UI_LANGUAGE) + " → " +
                    LanguageCatalog.nameOf(codes.getOrElse(1) { "" }, strings.UI_LANGUAGE)
                Row(Modifier.fillMaxWidth().padding(vertical = 3.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(label, style = MaterialTheme.typography.bodyMedium, color = colors.textPrimary, modifier = Modifier.weight(1f))
                    Text(pair.value.toString(), style = MaterialTheme.typography.bodyMedium, color = colors.accent)
                }
            }
        }
        GlassCard {
            Text(strings.STATS_TOP_LANGS, style = MaterialTheme.typography.labelMedium, color = colors.textTertiary)
            Spacer(Modifier.height(6.dp))
            topLanguages.forEach { lang ->
                Row(Modifier.fillMaxWidth().padding(vertical = 3.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(LanguageCatalog.nameOf(lang.key, strings.UI_LANGUAGE), style = MaterialTheme.typography.bodyMedium, color = colors.textPrimary, modifier = Modifier.weight(1f))
                    Text(lang.value.toString(), style = MaterialTheme.typography.bodyMedium, color = colors.accent)
                }
            }
        }
        Spacer(Modifier.height(120.dp))
    }
}

@Composable
private fun BackupScreen(
    viewModel: AppViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = rivalStrings()
    val colors = LocalAuroraColors.current
    val context = LocalContext.current
    var message by remember { mutableStateOf<String?>(null) }

    val exportLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri ->
        if (uri != null) {
            val ok = runCatching {
                context.contentResolver.openOutputStream(uri)?.use { stream ->
                    stream.write(viewModel.exportBackup().toByteArray())
                }
            }.isSuccess
            message = if (ok) strings.BACKUP_DONE else strings.BACKUP_FAILED
        }
    }
    val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            val ok = runCatching {
                val text = context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() } ?: ""
                viewModel.importBackup(text)
            }.getOrDefault(false)
            message = if (ok) strings.BACKUP_DONE else strings.BACKUP_FAILED
        }
    }

    Column(modifier = modifier.fillMaxSize().padding(horizontal = 18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        SubHeader(strings.TOOL_BACKUP, onBack)
        GlassCard {
            Text(strings.TOOL_BACKUP_DESC, style = MaterialTheme.typography.bodySmall, color = colors.textTertiary)
            Spacer(Modifier.height(12.dp))
            AuroraPrimaryButton(
                text = strings.BACKUP_EXPORT,
                onClick = { exportLauncher.launch("RIVAL_Translate_backup.json") },
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(8.dp))
            AuroraPillButton(
                text = strings.BACKUP_IMPORT,
                onClick = { importLauncher.launch(arrayOf("application/json", "text/plain")) },
                modifier = Modifier.fillMaxWidth(),
            )
        }
        message?.let { text ->
            Text(text, style = MaterialTheme.typography.bodyMedium, color = colors.ready)
        }
    }
}

@Composable
private fun UpdateScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = rivalStrings()
    val colors = LocalAuroraColors.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var status by remember { mutableStateOf<String?>(null) }
    var latest by remember { mutableStateOf<String?>(null) }
    var checking by remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxSize().padding(horizontal = 18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        SubHeader(strings.TOOL_UPDATE, onBack)
        GlassCard {
            Text(strings.TOOL_UPDATE_DESC, style = MaterialTheme.typography.bodySmall, color = colors.textTertiary)
            Spacer(Modifier.height(12.dp))
            if (checking) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    CircularProgressIndicator(modifier = Modifier.size(16.dp), color = colors.accent, strokeWidth = 2.dp)
                    Spacer(Modifier.width(8.dp))
                    Text(strings.UPDATE_CHECKING, style = MaterialTheme.typography.bodyMedium, color = colors.textSecondary)
                }
            } else {
                AuroraPrimaryButton(
                    text = strings.TOOL_UPDATE,
                    onClick = {
                        checking = true
                        status = null
                        scope.launch {
                            val version = withContext(Dispatchers.IO) { UpdateChecker.latestVersion() }
                            checking = false
                            if (version == null) {
                                status = strings.UPDATE_FAILED
                            } else {
                                latest = version
                                status = if (UpdateChecker.isNewer(version, UpdateChecker.CURRENT_VERSION)) {
                                    "${strings.UPDATE_AVAILABLE}: $version"
                                } else {
                                    strings.UPDATE_UP_TO_DATE
                                }
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            status?.let { text ->
                Spacer(Modifier.height(10.dp))
                Text(text, style = MaterialTheme.typography.bodyMedium, color = colors.textPrimary)
            }
            latest?.let { version ->
                Spacer(Modifier.height(8.dp))
                AuroraPillButton(
                    text = "${strings.SHARE}: $version",
                    onClick = {
                        val url = "https://github.com/Avetaar/RIVAL_Translate/releases/latest"
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                    },
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}
