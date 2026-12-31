// © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
// Official Channel: https://t.me/RivalStudio
package com.avetaar.rivaltranslate

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.avetaar.rivaltranslate.ui.RivalText
import com.avetaar.rivaltranslate.ui.components.AuroraBackdrop
import com.avetaar.rivaltranslate.ui.components.AuroraBottomBar
import com.avetaar.rivaltranslate.ui.components.AuroraSheet
import com.avetaar.rivaltranslate.ui.components.AuroraTopBar
import com.avetaar.rivaltranslate.ui.screens.HistoryScreen
import com.avetaar.rivaltranslate.ui.screens.LanguagePickerContent
import com.avetaar.rivaltranslate.ui.screens.LanguagesScreen
import com.avetaar.rivaltranslate.ui.screens.SettingsSheetContent
import com.avetaar.rivaltranslate.ui.screens.TranslateScreen
import com.avetaar.rivaltranslate.ui.theme.RivalTranslateTheme

class RIVAL_TranslateMainActivity : ComponentActivity() {

    private val viewModel: AppViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        handleSharedText(intent)
        setContent { RIVAL_TranslateApp(viewModel) }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        handleSharedText(intent)
    }

    private fun handleSharedText(intent: Intent?) {
        if (intent?.action != Intent.ACTION_SEND) return
        val text = intent.getStringExtra(Intent.EXTRA_TEXT) ?: return
        viewModel.submitSharedText(text)
    }
}

private enum class PickerTarget { Source, Target }

@Composable
fun RIVAL_TranslateApp(viewModel: AppViewModel) {
    val state by viewModel.uiState.collectAsState()
    var showSettings by remember { mutableStateOf(false) }
    var pickerTarget by remember { mutableStateOf<PickerTarget?>(null) }

    RivalTranslateTheme(themeMode = state.themeMode) {
        Box(Modifier.fillMaxSize()) {
            AuroraBackdrop {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .systemBarsPadding(),
                ) {
                    AuroraTopBar(
                        title = RivalText.APP_TITLE,
                        subtitle = tabSubtitle(state.tab),
                        onSettings = { showSettings = true },
                        leading = {
                            Image(
                                painter = painterResource(R.drawable.rival_mark),
                                contentDescription = null,
                                modifier = Modifier.height(32.dp),
                                contentScale = ContentScale.Fit,
                            )
                        },
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                    ) {
                        when (state.tab) {
                            RivalTab.Translate -> TranslateScreen(
                                state = state,
                                onInputChange = viewModel::onInputChanged,
                                onPickSource = { pickerTarget = PickerTarget.Source },
                                onPickTarget = { pickerTarget = PickerTarget.Target },
                                onSwap = viewModel::swapLanguages,
                                onClear = viewModel::clearInput,
                                onDownloadPacks = viewModel::downloadPacks,
                                onOpenLanguages = { viewModel.selectTab(RivalTab.Languages) },
                            )
                            RivalTab.Languages -> LanguagesScreen(
                                state = state,
                                onDownload = viewModel::downloadPack,
                                onDelete = viewModel::deletePack,
                                onDeleteAll = viewModel::deleteAllPacks,
                            )
                            RivalTab.History -> HistoryScreen(
                                state = state,
                                onClear = viewModel::clearHistory,
                            )
                        }
                    }
                }
            }

            AuroraBottomBar(
                selected = state.tab,
                onSelect = viewModel::selectTab,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
                    .padding(bottom = 12.dp),
            )

            AuroraSheet(
                visible = showSettings,
                onDismiss = { showSettings = false },
                title = RivalText.SETTINGS_TITLE,
            ) {
                SettingsSheetContent(
                    state = state,
                    onThemeChange = viewModel::setThemeMode,
                    onAutoDetectChange = viewModel::setAutoDetect,
                    onWifiOnlyChange = viewModel::setWifiOnly,
                )
            }

            val target = pickerTarget
            AuroraSheet(
                visible = target != null,
                onDismiss = { pickerTarget = null },
                title = if (target == PickerTarget.Target) RivalText.PICKER_TARGET_TITLE else RivalText.PICKER_SOURCE_TITLE,
            ) {
                if (target != null) {
                    LanguagePickerContent(
                        selectedCode = if (target == PickerTarget.Source) state.sourceLanguage else state.targetLanguage,
                        state = state,
                        onSelect = { code ->
                            if (target == PickerTarget.Source) {
                                viewModel.selectSourceLanguage(code)
                            } else {
                                viewModel.selectTargetLanguage(code)
                            }
                            pickerTarget = null
                        },
                        onDownload = { code -> viewModel.downloadPack(code) },
                    )
                }
            }
        }
    }
}

private fun tabSubtitle(tab: RivalTab): String = when (tab) {
    RivalTab.Translate -> RivalText.SUBTITLE_TRANSLATE
    RivalTab.Languages -> RivalText.SUBTITLE_LANGUAGES
    RivalTab.History -> RivalText.SUBTITLE_HISTORY
}
