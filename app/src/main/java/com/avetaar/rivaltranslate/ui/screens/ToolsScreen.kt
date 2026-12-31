// © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
// Official Channel: https://t.me/RivalStudio
package com.avetaar.rivaltranslate.ui.screens

import android.app.Activity
import android.graphics.Bitmap
import android.provider.MediaStore
import android.content.Intent
import android.speech.RecognizerIntent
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
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.outlined.DocumentScanner
import androidx.compose.material.icons.outlined.Subtitles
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
import androidx.compose.runtime.DisposableEffect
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
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import com.avetaar.rivaltranslate.data.Phrases
import com.avetaar.rivaltranslate.data.UpdateChecker
import com.avetaar.rivaltranslate.engine.LanguageCatalog
import com.avetaar.rivaltranslate.ui.components.AuroraPillButton
import com.avetaar.rivaltranslate.ui.components.AuroraPrimaryButton
import com.avetaar.rivaltranslate.ui.components.GlassCard
import com.avetaar.rivaltranslate.ui.RivalSpeaker
import com.avetaar.rivaltranslate.ui.rivalStrings
import com.avetaar.rivaltranslate.ui.theme.LocalAuroraColors
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private enum class ToolRoute { Menu, Phrases, Conversation, Vocabulary, Stats, Backup, Update, Srt, Ocr }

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
        ToolRoute.Conversation -> ConversationScreen(state = state, viewModel = viewModel, onBack = { route = ToolRoute.Menu }, modifier = modifier)
        ToolRoute.Srt -> SrtScreen(state = state, viewModel = viewModel, onBack = { route = ToolRoute.Menu }, modifier = modifier)
        ToolRoute.Ocr -> OcrScreen(state = state, viewModel = viewModel, onBack = { route = ToolRoute.Menu }, modifier = modifier)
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
            ToolCard(strings.TOOL_CONVERSATION, strings.TOOL_CONVERSATION_DESC, Icons.Outlined.Mic) { onOpen(ToolRoute.Conversation) }
        }
        item {
            ToolCard(strings.TOOL_SRT, strings.TOOL_SRT_DESC, Icons.Outlined.Subtitles) { onOpen(ToolRoute.Srt) }
        }
        item {
            ToolCard(strings.TOOL_OCR, strings.TOOL_OCR_DESC, Icons.Outlined.DocumentScanner) { onOpen(ToolRoute.Ocr) }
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

private fun recognitionIntent(languageTag: String, prompt: String): Intent =
    Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
        putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
        putExtra(RecognizerIntent.EXTRA_LANGUAGE, languageTag)
        putExtra(RecognizerIntent.EXTRA_PROMPT, prompt)
    }

@Composable
private fun ConversationScreen(
    state: AppUiState,
    viewModel: AppViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = rivalStrings()
    val colors = LocalAuroraColors.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val speaker = remember { RivalSpeaker(context) }
    var sourceText by remember { mutableStateOf("") }
    var targetText by remember { mutableStateOf("") }
    var busy by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }

    DisposableEffect(Unit) {
        onDispose { speaker.release() }
    }

    val sourceLauncher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        val matches = result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
        if (result.resultCode == Activity.RESULT_OK && !matches.isNullOrEmpty()) {
            val heard = matches.first()
            sourceText = heard
            busy = true
            scope.launch {
                val translated = runCatching { viewModel.translateOnce(heard, state.sourceLanguage, state.targetLanguage) }.getOrDefault("")
                targetText = translated
                busy = false
                if (translated.isNotBlank()) speaker.speak(translated, state.targetLanguage)
            }
        }
    }
    val targetLauncher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        val matches = result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
        if (result.resultCode == Activity.RESULT_OK && !matches.isNullOrEmpty()) {
            val heard = matches.first()
            targetText = heard
            busy = true
            scope.launch {
                val translated = runCatching { viewModel.translateOnce(heard, state.targetLanguage, state.sourceLanguage) }.getOrDefault("")
                sourceText = translated
                busy = false
                if (translated.isNotBlank()) speaker.speak(translated, state.sourceLanguage)
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 18.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        SubHeader(strings.TOOL_CONVERSATION, onBack)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = LanguageCatalog.nameOf(state.sourceLanguage, strings.UI_LANGUAGE),
                style = MaterialTheme.typography.labelMedium,
                color = colors.textSecondary,
                modifier = Modifier.weight(1f),
            )
            Text(
                text = LanguageCatalog.nameOf(state.targetLanguage, strings.UI_LANGUAGE),
                style = MaterialTheme.typography.labelMedium,
                color = colors.textSecondary,
                modifier = Modifier.weight(1f),
            )
        }
        GlassCard {
            Text(strings.CONV_YOU, style = MaterialTheme.typography.labelMedium, color = colors.textTertiary)
            Spacer(Modifier.height(6.dp))
            Text(
                text = sourceText.ifBlank { "…" },
                style = MaterialTheme.typography.bodyLarge,
                color = colors.textPrimary,
            )
            Spacer(Modifier.height(10.dp))
            AuroraPrimaryButton(
                text = strings.SPEAK_NOW,
                onClick = {
                    val launched = runCatching { sourceLauncher.launch(recognitionIntent(state.sourceLanguage, strings.SPEAK_NOW)) }.isSuccess
                    if (!launched) error = strings.VOICE_UNAVAILABLE
                },
                modifier = Modifier.fillMaxWidth(),
            )
        }
        GlassCard {
            Text(strings.CONV_OTHER, style = MaterialTheme.typography.labelMedium, color = colors.textTertiary)
            Spacer(Modifier.height(6.dp))
            Text(
                text = targetText.ifBlank { "…" },
                style = MaterialTheme.typography.bodyLarge,
                color = colors.textPrimary,
            )
            Spacer(Modifier.height(10.dp))
            AuroraPrimaryButton(
                text = strings.SPEAK_NOW,
                onClick = {
                    val launched = runCatching { targetLauncher.launch(recognitionIntent(state.targetLanguage, strings.SPEAK_NOW)) }.isSuccess
                    if (!launched) error = strings.VOICE_UNAVAILABLE
                },
                modifier = Modifier.fillMaxWidth(),
            )
        }
        if (busy) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                CircularProgressIndicator(modifier = Modifier.size(16.dp), color = colors.accent, strokeWidth = 2.dp)
            }
        }
        error?.let {
            Text(it, style = MaterialTheme.typography.bodySmall, color = colors.danger)
        }
    }
}

private data class SrtCue(val timing: String, val text: String)

private fun parseSrt(content: String): List<SrtCue> {
    val normalized = content.replace("\r\n", "\n").replace('\r', '\n').trim()
    if (normalized.isEmpty()) return emptyList()
    return normalized.split("\n\n").mapNotNull { block ->
        val lines = block.split("\n").filter { it.isNotBlank() }
        if (lines.isEmpty()) return@mapNotNull null
        val timingIndex = lines.indexOfFirst { it.contains("-->") }
        if (timingIndex >= 0) {
            SrtCue(
                timing = lines[timingIndex].trim(),
                text = lines.drop(timingIndex + 1).joinToString(" ").trim(),
            )
        } else {
            SrtCue(timing = "", text = lines.joinToString(" ").trim())
        }
    }.filter { it.text.isNotBlank() }
}

@Composable
private fun SrtScreen(
    state: AppUiState,
    viewModel: AppViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = rivalStrings()
    val colors = LocalAuroraColors.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var source by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    var busy by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }

    val pickLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            source = runCatching {
                context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() } ?: ""
            }.getOrDefault("")
            result = ""
            message = null
        }
    }
    val saveLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("text/plain")) { uri ->
        if (uri != null && result.isNotBlank()) {
            val ok = runCatching {
                context.contentResolver.openOutputStream(uri)?.use { stream -> stream.write(result.toByteArray()) }
            }.isSuccess
            message = if (ok) strings.SRT_DONE else strings.SRT_FAILED
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 18.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        SubHeader(strings.TOOL_SRT, onBack)
        GlassCard {
            Text(strings.TOOL_SRT_DESC, style = MaterialTheme.typography.bodySmall, color = colors.textTertiary)
            Spacer(Modifier.height(12.dp))
            AuroraPillButton(
                text = strings.SRT_PICK,
                onClick = { pickLauncher.launch(arrayOf("text/plain", "application/x-subrip", "*/*")) },
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(8.dp))
            val cues = remember(source) { parseSrt(source) }
            Text(
                text = "${cues.size}",
                style = MaterialTheme.typography.labelSmall,
                color = colors.textTertiary,
            )
            Spacer(Modifier.height(8.dp))
            if (busy) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    CircularProgressIndicator(modifier = Modifier.size(16.dp), color = colors.accent, strokeWidth = 2.dp)
                    Spacer(Modifier.width(8.dp))
                    Text(strings.SRT_TRANSLATING, style = MaterialTheme.typography.bodySmall, color = colors.textSecondary)
                }
            } else {
                AuroraPrimaryButton(
                    text = strings.SRT_SAVE,
                    onClick = {
                        if (cues.isEmpty()) {
                            message = strings.SRT_FAILED
                            return@AuroraPrimaryButton
                        }
                        busy = true
                        message = null
                        scope.launch {
                            val translated = viewModel.translateMany(cues.map { it.text }, state.sourceLanguage, state.targetLanguage)
                            val builder = StringBuilder()
                            cues.forEachIndexed { index, cue ->
                                builder.append(index + 1).append('\n')
                                if (cue.timing.isNotEmpty()) builder.append(cue.timing).append('\n')
                                builder.append(translated.getOrElse(index) { "" }).append("\n\n")
                            }
                            result = builder.toString()
                            busy = false
                            saveLauncher.launch("translated.srt")
                        }
                    },
                    enabled = cues.isNotEmpty(),
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            message?.let {
                Spacer(Modifier.height(8.dp))
                Text(it, style = MaterialTheme.typography.bodyMedium, color = colors.ready)
            }
        }
    }
}

@Composable
private fun OcrScreen(
    state: AppUiState,
    viewModel: AppViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = rivalStrings()
    val colors = LocalAuroraColors.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var recognized by remember { mutableStateOf("") }
    var translated by remember { mutableStateOf("") }
    var busy by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }

    fun recognize(bitmap: Bitmap) {
        busy = true
        message = null
        translated = ""
        val image = InputImage.fromBitmap(bitmap, 0)
        val recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
        recognizer.process(image)
            .addOnSuccessListener { visionText ->
                recognized = visionText.text
                recognizer.close()
                scope.launch {
                    translated = runCatching {
                        viewModel.translateOnce(recognized, state.sourceLanguage, state.targetLanguage)
                    }.getOrDefault("")
                    busy = false
                }
            }
            .addOnFailureListener {
                recognizer.close()
                busy = false
                message = strings.OCR_HINT
            }
    }

    val captureLauncher = rememberLauncherForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
        if (bitmap != null) recognize(bitmap)
    }
    val pickLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            val bitmap = runCatching { MediaStore.Images.Media.getBitmap(context.contentResolver, uri) }.getOrNull()
            if (bitmap != null) recognize(bitmap)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        SubHeader(strings.TOOL_OCR, onBack)
        GlassCard {
            Text(strings.TOOL_OCR_DESC, style = MaterialTheme.typography.bodySmall, color = colors.textTertiary)
            Spacer(Modifier.height(12.dp))
            AuroraPrimaryButton(
                text = strings.OCR_CAPTURE,
                onClick = {
                    val launched = runCatching { captureLauncher.launch(null) }.isSuccess
                    if (!launched) message = strings.OCR_HINT
                },
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(8.dp))
            AuroraPillButton(
                text = strings.OCR_PICK,
                onClick = { pickLauncher.launch("image/*") },
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(8.dp))
            Text(strings.OCR_HINT, style = MaterialTheme.typography.labelSmall, color = colors.textTertiary)
        }
        if (busy) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                CircularProgressIndicator(modifier = Modifier.size(16.dp), color = colors.accent, strokeWidth = 2.dp)
                Spacer(Modifier.width(8.dp))
                Text(strings.TRANSLATING, style = MaterialTheme.typography.bodySmall, color = colors.textSecondary)
            }
        }
        if (recognized.isNotBlank()) {
            GlassCard {
                Text(strings.OCR_RECOGNIZED, style = MaterialTheme.typography.labelMedium, color = colors.textTertiary)
                Spacer(Modifier.height(4.dp))
                Text(recognized, style = MaterialTheme.typography.bodyMedium, color = colors.textPrimary)
                if (translated.isNotBlank()) {
                    Spacer(Modifier.height(10.dp))
                    Text(strings.OUTPUT_LABEL, style = MaterialTheme.typography.labelMedium, color = colors.textTertiary)
                    Spacer(Modifier.height(4.dp))
                    Text(translated, style = MaterialTheme.typography.bodyLarge, color = colors.textPrimary)
                }
            }
        }
        message?.let {
            Text(it, style = MaterialTheme.typography.bodySmall, color = colors.textTertiary)
        }
        Spacer(Modifier.height(24.dp))
    }
}
