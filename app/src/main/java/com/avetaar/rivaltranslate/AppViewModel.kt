// © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
// Official Channel: https://t.me/RivalStudio
package com.avetaar.rivaltranslate

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.avetaar.rivaltranslate.data.HistoryRepository
import com.avetaar.rivaltranslate.data.SettingsRepository
import com.avetaar.rivaltranslate.data.ThemeMode
import com.avetaar.rivaltranslate.data.TranslationEntry
import com.avetaar.rivaltranslate.engine.LanguageCatalog
import com.avetaar.rivaltranslate.ui.theme.RivalPalette
import com.avetaar.rivaltranslate.engine.LanguageDetector
import com.avetaar.rivaltranslate.engine.LanguagePackManager
import com.avetaar.rivaltranslate.engine.MlKitTranslationEngine
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

enum class RivalTab { Translate, Languages, History }

data class AppUiState(
    val themeMode: ThemeMode = ThemeMode.Dark,
    val tab: RivalTab = RivalTab.Translate,
    val sourceLanguage: String = "en",
    val targetLanguage: String = "ar",
    val inputText: String = "",
    val translatedText: String = "",
    val isTranslating: Boolean = false,
    val errorMessage: String? = null,
    val downloadedPacks: Set<String> = emptySet(),
    val downloadingPacks: Set<String> = emptySet(),
    val packsLoading: Boolean = true,
    val history: List<TranslationEntry> = emptyList(),
    val autoDetect: Boolean = true,
    val wifiOnly: Boolean = false,
    val uiLanguage: String = "ar",
    val palette: RivalPalette = RivalPalette.Lattice,
    val dynamicColor: Boolean = false,
) {
    val missingPacks: List<String>
        get() = listOf(sourceLanguage, targetLanguage).filter { it !in downloadedPacks }.distinct()
}

class AppViewModel(application: Application) : AndroidViewModel(application) {

    private val settingsRepository = SettingsRepository(application)
    private val historyRepository = HistoryRepository(application)
    private val packManager = LanguagePackManager()
    private val engine = MlKitTranslationEngine()
    private val detector = LanguageDetector()

    private val _uiState = MutableStateFlow(AppUiState())
    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()

    private var translateJob: Job? = null
    private var detectJob: Job? = null

    init {
        _uiState.value = AppUiState(
            themeMode = settingsRepository.themeMode(),
            sourceLanguage = settingsRepository.sourceLanguage(),
            targetLanguage = settingsRepository.targetLanguage(),
            history = historyRepository.load(),
            autoDetect = settingsRepository.autoDetect(),
            wifiOnly = settingsRepository.wifiOnly(),
            uiLanguage = settingsRepository.uiLanguage(),
            palette = RivalPalette.values().getOrElse(settingsRepository.palette()) { RivalPalette.Lattice },
            dynamicColor = settingsRepository.dynamicColor(),
        )
        refreshPacks()
    }

    fun selectTab(tab: RivalTab) {
        _uiState.update { it.copy(tab = tab, errorMessage = null) }
    }

    fun setThemeMode(mode: ThemeMode) {
        settingsRepository.saveThemeMode(mode)
        _uiState.update { it.copy(themeMode = mode) }
    }

    fun onInputChanged(text: String) {
        _uiState.update { it.copy(inputText = text, errorMessage = null) }
        if (_uiState.value.autoDetect) scheduleDetection(text)
        scheduleTranslation(DEBOUNCE_MILLIS)
    }

    fun submitSharedText(text: String) {
        if (text.isBlank()) return
        _uiState.update { it.copy(tab = RivalTab.Translate, inputText = text, errorMessage = null) }
        if (_uiState.value.autoDetect) scheduleDetection(text)
        scheduleTranslation(0)
    }

    fun setUiLanguage(language: String) {
        settingsRepository.saveUiLanguage(language)
        _uiState.update { it.copy(uiLanguage = language) }
    }

    fun setPalette(palette: RivalPalette) {
        settingsRepository.savePalette(palette.ordinal)
        _uiState.update { it.copy(palette = palette) }
    }

    fun setDynamicColor(enabled: Boolean) {
        settingsRepository.saveDynamicColor(enabled)
        _uiState.update { it.copy(dynamicColor = enabled) }
    }

    fun setAutoDetect(enabled: Boolean) {
        settingsRepository.saveAutoDetect(enabled)
        _uiState.update { it.copy(autoDetect = enabled) }
    }

    fun setWifiOnly(enabled: Boolean) {
        settingsRepository.saveWifiOnly(enabled)
        _uiState.update { it.copy(wifiOnly = enabled) }
    }

    fun clearInput() {
        translateJob?.cancel()
        _uiState.update { it.copy(inputText = "", translatedText = "", isTranslating = false, errorMessage = null) }
    }

    fun selectSourceLanguage(language: String) {
        if (language == _uiState.value.sourceLanguage && !_uiState.value.autoDetect) return
        settingsRepository.saveAutoDetect(false)
        _uiState.update { it.copy(sourceLanguage = language, autoDetect = false, errorMessage = null) }
        settingsRepository.saveLanguagePair(language, _uiState.value.targetLanguage)
        scheduleTranslation(0)
    }

    fun selectTargetLanguage(language: String) {
        if (language == _uiState.value.targetLanguage) return
        _uiState.update { it.copy(targetLanguage = language, errorMessage = null) }
        settingsRepository.saveLanguagePair(_uiState.value.sourceLanguage, language)
        scheduleTranslation(0)
    }

    fun swapLanguages() {
        val state = _uiState.value
        _uiState.update {
            it.copy(
                sourceLanguage = state.targetLanguage,
                targetLanguage = state.sourceLanguage,
                inputText = state.translatedText,
                translatedText = state.inputText,
                errorMessage = null,
            )
        }
        settingsRepository.saveLanguagePair(state.targetLanguage, state.sourceLanguage)
        scheduleTranslation(0)
    }

    fun downloadPack(language: String) {
        val state = _uiState.value
        if (language in state.downloadingPacks || language in state.downloadedPacks) return
        _uiState.update { it.copy(downloadingPacks = it.downloadingPacks + language, errorMessage = null) }
        viewModelScope.launch {
            val wifiOnly = _uiState.value.wifiOnly
            runCatching { withContext(Dispatchers.IO) { packManager.download(language, wifiOnly) } }
                .onSuccess {
                    val downloaded = withContext(Dispatchers.IO) { packManager.downloadedLanguages() }
                    _uiState.update {
                        it.copy(
                            downloadedPacks = downloaded,
                            downloadingPacks = it.downloadingPacks - language,
                        )
                    }
                    if (hasInput()) scheduleTranslation(0)
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(
                            downloadingPacks = it.downloadingPacks - language,
                            errorMessage = error.message ?: "تعذّر تنزيل حزمة اللغة",
                        )
                    }
                }
        }
    }

    fun downloadPacks(languages: List<String>) {
        languages.forEach(::downloadPack)
    }

    fun deletePack(language: String) {
        _uiState.update { it.copy(errorMessage = null) }
        viewModelScope.launch {
            runCatching { withContext(Dispatchers.IO) { packManager.delete(language) } }
                .onSuccess {
                    engine.release()
                    val downloaded = withContext(Dispatchers.IO) { packManager.downloadedLanguages() }
                    _uiState.update { it.copy(downloadedPacks = downloaded) }
                }
                .onFailure { error ->
                    _uiState.update { it.copy(errorMessage = error.message ?: "تعذّر حذف حزمة اللغة") }
                }
        }
    }

    fun deleteAllPacks() {
        val packs = _uiState.value.downloadedPacks.toList()
        if (packs.isEmpty()) return
        _uiState.update { it.copy(errorMessage = null) }
        viewModelScope.launch {
            runCatching {
                withContext(Dispatchers.IO) {
                    packs.forEach { packManager.delete(it) }
                }
            }.onSuccess {
                engine.release()
                val downloaded = withContext(Dispatchers.IO) { packManager.downloadedLanguages() }
                _uiState.update { it.copy(downloadedPacks = downloaded) }
                if (hasInput()) scheduleTranslation(0)
            }.onFailure { error ->
                _uiState.update { it.copy(errorMessage = error.message ?: "تعذّر حذف الحزم") }
            }
        }
    }

    fun clearHistory() {
        historyRepository.save(emptyList())
        _uiState.update { it.copy(history = emptyList()) }
    }

    private fun hasInput(): Boolean = _uiState.value.inputText.isNotBlank()

    private fun refreshPacks() {
        viewModelScope.launch {
            runCatching { withContext(Dispatchers.IO) { packManager.downloadedLanguages() } }
                .onSuccess { downloaded ->
                    _uiState.update { it.copy(downloadedPacks = downloaded, packsLoading = false) }
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(packsLoading = false, errorMessage = error.message ?: "تعذّر فحص حزم اللغات")
                    }
                }
        }
    }

    private fun scheduleDetection(text: String) {
        detectJob?.cancel()
        detectJob = viewModelScope.launch {
            delay(DETECT_DEBOUNCE_MILLIS)
            val trimmed = text.trim()
            if (trimmed.length < 3) return@launch
            val detected = runCatching {
                withContext(Dispatchers.Default) { detector.detect(trimmed) }
            }.getOrNull() ?: return@launch
            val state = _uiState.value
            if (detected == state.sourceLanguage) return@launch
            if (detected !in LanguageCatalog.codes) return@launch
            if (detected == state.targetLanguage) {
                _uiState.update {
                    it.copy(sourceLanguage = detected, targetLanguage = state.sourceLanguage, errorMessage = null)
                }
                settingsRepository.saveLanguagePair(detected, state.sourceLanguage)
            } else {
                _uiState.update { it.copy(sourceLanguage = detected, errorMessage = null) }
                settingsRepository.saveLanguagePair(detected, state.targetLanguage)
            }
            scheduleTranslation(0)
        }
    }

    private fun scheduleTranslation(delayMillis: Long) {
        translateJob?.cancel()
        translateJob = viewModelScope.launch {
            if (delayMillis > 0) delay(delayMillis)
            translateNow()
        }
    }

    private suspend fun translateNow() {
        val state = _uiState.value
        val text = state.inputText.trim()
        if (text.isBlank()) {
            _uiState.update { it.copy(translatedText = "", isTranslating = false, errorMessage = null) }
            return
        }
        if (state.sourceLanguage == state.targetLanguage) {
            _uiState.update { it.copy(translatedText = text, isTranslating = false, errorMessage = null) }
            return
        }
        if (state.missingPacks.isNotEmpty()) {
            _uiState.update { it.copy(translatedText = "", isTranslating = false) }
            return
        }
        _uiState.update { it.copy(isTranslating = true, errorMessage = null) }
        runCatching {
            withContext(Dispatchers.Default) {
                engine.translate(text, state.sourceLanguage, state.targetLanguage)
            }
        }.onSuccess { translated ->
            _uiState.update { it.copy(translatedText = translated, isTranslating = false, errorMessage = null) }
            recordHistory(state.sourceLanguage, state.targetLanguage, text, translated)
        }.onFailure { error ->
            _uiState.update {
                it.copy(isTranslating = false, errorMessage = error.message ?: "تعذّرت الترجمة على الجهاز")
            }
        }
    }

    private fun recordHistory(sourceLanguage: String, targetLanguage: String, sourceText: String, translatedText: String) {
        val current = _uiState.value.history
        val duplicate = current.any {
            it.sourceText == sourceText &&
                it.translatedText == translatedText &&
                it.sourceLanguage == sourceLanguage &&
                it.targetLanguage == targetLanguage
        }
        if (duplicate) return
        val entry = TranslationEntry(
            sourceText = sourceText,
            translatedText = translatedText,
            sourceLanguage = sourceLanguage,
            targetLanguage = targetLanguage,
            timestamp = System.currentTimeMillis(),
        )
        val updated = (listOf(entry) + current).take(MAX_HISTORY_ENTRIES)
        historyRepository.save(updated)
        _uiState.update { it.copy(history = updated) }
    }

    override fun onCleared() {
        engine.release()
        detector.release()
        super.onCleared()
    }

    private companion object {
        const val DEBOUNCE_MILLIS = 450L
        const val DETECT_DEBOUNCE_MILLIS = 250L
        const val MAX_HISTORY_ENTRIES = 60
    }
}
