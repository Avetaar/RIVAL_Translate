// © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
// Official Channel: https://t.me/RivalStudio
package com.avetaar.rivaltranslate.data

import android.content.Context

enum class ThemeMode { Dark, Light, System, Amoled }

class SettingsRepository(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun uiLanguage(): String = prefs.getString(KEY_UI_LANGUAGE, "ar") ?: "ar"

    fun saveUiLanguage(language: String) {
        prefs.edit().putString(KEY_UI_LANGUAGE, language).apply()
    }

    fun themeMode(): ThemeMode {
        val stored = prefs.getInt(KEY_THEME_MODE, ThemeMode.values().size)
        return ThemeMode.values().getOrNull(stored) ?: ThemeMode.Dark
    }

    fun saveThemeMode(mode: ThemeMode) {
        prefs.edit().putInt(KEY_THEME_MODE, mode.ordinal).apply()
    }

    fun sourceLanguage(): String = prefs.getString(KEY_SOURCE_LANGUAGE, DEFAULT_SOURCE) ?: DEFAULT_SOURCE

    fun targetLanguage(): String = prefs.getString(KEY_TARGET_LANGUAGE, DEFAULT_TARGET) ?: DEFAULT_TARGET

    fun onboardingDone(): Boolean = prefs.getBoolean(KEY_ONBOARDING, false)

    fun saveOnboardingDone(done: Boolean) {
        prefs.edit().putBoolean(KEY_ONBOARDING, done).apply()
    }

    fun palette(): Int = prefs.getInt(KEY_PALETTE, 0)

    fun savePalette(value: Int) {
        prefs.edit().putInt(KEY_PALETTE, value).apply()
    }

    fun dynamicColor(): Boolean = prefs.getBoolean(KEY_DYNAMIC_COLOR, false)

    fun saveDynamicColor(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_DYNAMIC_COLOR, enabled).apply()
    }

    fun autoDetect(): Boolean = prefs.getBoolean(KEY_AUTO_DETECT, true)

    fun saveAutoDetect(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_AUTO_DETECT, enabled).apply()
    }

    fun wifiOnly(): Boolean = prefs.getBoolean(KEY_WIFI_ONLY, false)

    fun saveWifiOnly(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_WIFI_ONLY, enabled).apply()
    }

    fun saveLanguagePair(sourceLanguage: String, targetLanguage: String) {
        prefs.edit()
            .putString(KEY_SOURCE_LANGUAGE, sourceLanguage)
            .putString(KEY_TARGET_LANGUAGE, targetLanguage)
            .apply()
    }

    private companion object {
        const val PREFS_NAME = "RIVAL_Translate_settings"
        const val KEY_THEME_MODE = "theme_mode"
        const val KEY_UI_LANGUAGE = "ui_language"
        const val KEY_ONBOARDING = "onboarding_done"
        const val KEY_PALETTE = "palette"
        const val KEY_DYNAMIC_COLOR = "dynamic_color"
        const val KEY_SOURCE_LANGUAGE = "source_language"
        const val KEY_TARGET_LANGUAGE = "target_language"
        const val KEY_AUTO_DETECT = "auto_detect"
        const val KEY_WIFI_ONLY = "wifi_only"
        const val DEFAULT_SOURCE = "en"
        const val DEFAULT_TARGET = "ar"
    }
}
