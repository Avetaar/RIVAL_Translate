// © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
// Official Channel: https://t.me/RivalStudio
package com.avetaar.rivaltranslate.ui.screens

import android.app.Activity
import android.content.Intent
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowDropDown
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.BookmarkAdd
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.SwapHoriz
import androidx.compose.material.icons.automirrored.outlined.VolumeUp
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import android.widget.Toast
import com.avetaar.rivaltranslate.AppUiState
import com.avetaar.rivaltranslate.engine.LanguageCatalog
import com.avetaar.rivaltranslate.ui.components.AuroraPrimaryButton
import com.avetaar.rivaltranslate.ui.components.GlassCard
import com.avetaar.rivaltranslate.ui.RivalSpeaker
import com.avetaar.rivaltranslate.ui.copyToClipboard
import com.avetaar.rivaltranslate.ui.shareText
import com.avetaar.rivaltranslate.ui.theme.LocalAuroraColors
import com.avetaar.rivaltranslate.ui.rivalStrings

@Composable
fun TranslateScreen(
    state: AppUiState,
    onInputChange: (String) -> Unit,
    onPickSource: () -> Unit,
    onPickTarget: () -> Unit,
    onSwap: () -> Unit,
    onClear: () -> Unit,
    onDownloadPacks: (List<String>) -> Unit,
    onOpenLanguages: () -> Unit,
    onSaveWord: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalAuroraColors.current
    val context = LocalContext.current
    val strings = rivalStrings()
    val speaker = remember { RivalSpeaker(context) }

    DisposableEffect(Unit) {
        onDispose { speaker.release() }
    }

    val speechLauncher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val matches = result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            if (!matches.isNullOrEmpty()) onInputChange(matches.first())
        }
    }
    val startVoice: () -> Unit = {
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, state.sourceLanguage)
        }
        val launched = runCatching { speechLauncher.launch(intent) }.isSuccess
        if (!launched) {
            Toast.makeText(context, strings.VOICE_UNAVAILABLE, Toast.LENGTH_SHORT).show()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp)
            .padding(top = 4.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            LanguageChip(
                name = LanguageCatalog.nameOf(state.sourceLanguage, rivalStrings().UI_LANGUAGE),
                onClick = onPickSource,
                modifier = Modifier.weight(1f),
            )
            SwapButton(onClick = onSwap)
            LanguageChip(
                name = LanguageCatalog.nameOf(state.targetLanguage, rivalStrings().UI_LANGUAGE),
                onClick = onPickTarget,
                modifier = Modifier.weight(1f),
            )
        }

        if (state.downloadedPacks.isEmpty() && !state.packsLoading) {
            GlassCard {
                Text(
                    text = rivalStrings().NO_PACKS_TITLE,
                    style = MaterialTheme.typography.titleMedium,
                    color = colors.textPrimary,
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = rivalStrings().NO_PACKS_BODY,
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textTertiary,
                )
                Spacer(Modifier.height(14.dp))
                AuroraPrimaryButton(
                    text = rivalStrings().NO_PACKS_ACTION,
                    onClick = onOpenLanguages,
                    icon = Icons.Outlined.Download,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }

        GlassCard {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = rivalStrings().SOURCE_LABEL,
                    style = MaterialTheme.typography.labelMedium,
                    color = colors.textTertiary,
                    modifier = Modifier.weight(1f),
                )
                IconButton(onClick = startVoice, modifier = Modifier.size(32.dp)) {
                    Icon(
                        imageVector = Icons.Outlined.Mic,
                        contentDescription = strings.VOICE_INPUT,
                        tint = colors.accent,
                        modifier = Modifier.size(18.dp),
                    )
                }
                if (state.inputText.isNotEmpty()) {
                    IconButton(onClick = onClear, modifier = Modifier.size(32.dp)) {
                        Icon(
                            imageVector = Icons.Outlined.Close,
                            contentDescription = rivalStrings().CLEAR_INPUT,
                            tint = colors.textTertiary,
                            modifier = Modifier.size(17.dp),
                        )
                    }
                }
            }
            Spacer(Modifier.height(4.dp))
            BasicTextField(
                value = state.inputText,
                onValueChange = onInputChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 96.dp),
                textStyle = MaterialTheme.typography.bodyLarge.copy(color = colors.textPrimary),
                cursorBrush = SolidColor(colors.accent),
                decorationBox = { inner ->
                    if (state.inputText.isEmpty()) {
                        Text(
                            text = rivalStrings().SOURCE_PLACEHOLDER,
                            style = MaterialTheme.typography.bodyLarge,
                            color = colors.textTertiary,
                        )
                    }
                    inner()
                },
            )
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "${state.inputText.length} ${rivalStrings().CHARACTERS}",
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.textTertiary,
                    modifier = Modifier.weight(1f),
                )
                if (state.isTranslating) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(15.dp),
                        color = colors.accent,
                        strokeWidth = 2.dp,
                    )
                }
            }
        }

        if (state.inputText.isNotBlank() && state.missingPacks.isNotEmpty()) {
            MissingPacksCard(
                missing = state.missingPacks,
                downloading = state.downloadingPacks,
                onDownload = { onDownloadPacks(state.missingPacks) },
            )
        } else {
            OutputCard(
                text = state.translatedText,
                onCopy = { copyToClipboard(context, state.translatedText, strings.COPIED) },
                onShare = { shareText(context, state.translatedText, strings.SHARE) },
                onSaveWord = {
                    onSaveWord()
                    Toast.makeText(context, strings.WORD_SAVED, Toast.LENGTH_SHORT).show()
                },
                onSpeak = {
                    val spoken = speaker.speak(state.translatedText, state.targetLanguage)
                    if (!spoken) {
                        Toast.makeText(context, strings.TTS_UNAVAILABLE, Toast.LENGTH_SHORT).show()
                    }
                },
            )
        }

        if (state.errorMessage != null) {
            Text(
                text = rivalStrings().ERROR_PREFIX + state.errorMessage,
                style = MaterialTheme.typography.bodySmall,
                color = colors.danger,
            )
        }

        Spacer(Modifier.height(124.dp))
    }
}

@Composable
private fun LanguageChip(name: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val colors = LocalAuroraColors.current
    Row(
        modifier = modifier
            .height(48.dp)
            .clip(CircleShape)
            .background(colors.glass)
            .border(1.dp, colors.glassBorder, CircleShape)
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = name,
            style = MaterialTheme.typography.titleSmall,
            color = colors.textPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f),
        )
        Icon(
            imageVector = Icons.Outlined.ArrowDropDown,
            contentDescription = null,
            tint = colors.textTertiary,
        )
    }
}

@Composable
private fun SwapButton(onClick: () -> Unit) {
    val colors = LocalAuroraColors.current
    var turned by remember { mutableStateOf(false) }
    val angle by animateFloatAsState(
        targetValue = if (turned) 180f else 0f,
        animationSpec = tween(280),
        label = "swap",
    )
    Box(
        modifier = Modifier
            .size(48.dp)
            .rotate(angle)
            .clip(CircleShape)
            .background(colors.glassStrong)
            .border(1.dp, colors.glassBorder, CircleShape)
            .clickable {
                turned = !turned
                onClick()
            },
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = Icons.Outlined.SwapHoriz,
            contentDescription = rivalStrings().SWAP_LANGUAGES,
            tint = colors.accent,
        )
    }
}

@Composable
private fun OutputCard(
    text: String,
    onCopy: () -> Unit,
    onShare: () -> Unit,
    onSpeak: () -> Unit,
    onSaveWord: () -> Unit,
) {
    val colors = LocalAuroraColors.current
    val enabled = text.isNotBlank()
    val activeTint = colors.accent
    val idleTint = colors.textTertiary.copy(alpha = 0.45f)
    GlassCard {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = rivalStrings().OUTPUT_LABEL,
                style = MaterialTheme.typography.labelMedium,
                color = colors.textTertiary,
                modifier = Modifier.weight(1f),
            )
            IconButton(onClick = onSpeak, enabled = enabled, modifier = Modifier.size(34.dp)) {
                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.VolumeUp,
                    contentDescription = rivalStrings().SPEAK,
                    tint = if (enabled) activeTint else idleTint,
                    modifier = Modifier.size(18.dp),
                )
            }
            IconButton(onClick = onSaveWord, enabled = enabled, modifier = Modifier.size(34.dp)) {
                Icon(
                    imageVector = Icons.Outlined.BookmarkAdd,
                    contentDescription = rivalStrings().SAVE_WORD,
                    tint = if (enabled) activeTint else idleTint,
                    modifier = Modifier.size(18.dp),
                )
            }
            IconButton(onClick = onShare, enabled = enabled, modifier = Modifier.size(34.dp)) {
                Icon(
                    imageVector = Icons.Outlined.Share,
                    contentDescription = rivalStrings().SHARE,
                    tint = if (enabled) activeTint else idleTint,
                    modifier = Modifier.size(17.dp),
                )
            }
            IconButton(onClick = onCopy, enabled = enabled, modifier = Modifier.size(34.dp)) {
                Icon(
                    imageVector = Icons.Outlined.ContentCopy,
                    contentDescription = rivalStrings().COPY,
                    tint = if (enabled) activeTint else idleTint,
                    modifier = Modifier.size(17.dp),
                )
            }
        }
        Spacer(Modifier.height(4.dp))
        Text(
            text = if (text.isBlank()) rivalStrings().OUTPUT_PLACEHOLDER else text,
            style = MaterialTheme.typography.bodyLarge,
            color = if (text.isBlank()) colors.textTertiary else colors.textPrimary,
        )
    }
}

@Composable
private fun MissingPacksCard(missing: List<String>, downloading: Set<String>, onDownload: () -> Unit) {
    val colors = LocalAuroraColors.current
    val strings = rivalStrings()
    GlassCard {
        Text(
            text = rivalStrings().MISSING_PACKS_TITLE,
            style = MaterialTheme.typography.titleMedium,
            color = colors.textPrimary,
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = missing.joinToString(separator = " · ") { LanguageCatalog.nameOf(it, strings.UI_LANGUAGE) },
            style = MaterialTheme.typography.bodyMedium,
            color = colors.textSecondary,
        )
        Spacer(Modifier.height(14.dp))
        if (missing.any { it in downloading }) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                CircularProgressIndicator(
                    modifier = Modifier.size(16.dp),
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
        } else {
            AuroraPrimaryButton(
                text = rivalStrings().MISSING_PACKS_ACTION,
                onClick = onDownload,
                icon = Icons.Outlined.Download,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}
