// © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
// Official Channel: https://t.me/RivalStudio
package com.avetaar.rivaltranslate.engine

import com.google.mlkit.nl.translate.TranslateLanguage
import java.util.Locale

data class AppLanguage(
    val code: String,
    val arabicName: String,
    val englishName: String,
    val nativeName: String,
)

object LanguageCatalog {

    private val arabicLocale: Locale = Locale.forLanguageTag("ar")

    val languages: List<AppLanguage> = TranslateLanguage.getAllLanguages()
        .distinct()
        .map { code ->
            val locale = Locale.forLanguageTag(code)
            AppLanguage(
                code = code,
                arabicName = locale.getDisplayLanguage(arabicLocale),
                englishName = locale.getDisplayLanguage(Locale.ENGLISH),
                nativeName = locale.getDisplayLanguage(locale),
            )
        }
        .sortedBy { it.arabicName }

    val codes: Set<String> = languages.map { it.code }.toSet()

    fun nameOf(code: String, uiLanguage: String = "ar"): String {
        val language = languages.firstOrNull { it.code == code } ?: return code
        return displayName(language, uiLanguage)
    }

    fun displayName(language: AppLanguage, uiLanguage: String): String =
        if (uiLanguage == "en") language.englishName else language.arabicName

    fun nativeNameOf(code: String): String = languages.firstOrNull { it.code == code }?.nativeName ?: code
}
