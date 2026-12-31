// © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
// Official Channel: https://t.me/RivalStudio
package com.avetaar.rivaltranslate.engine

import com.google.mlkit.nl.translate.TranslateLanguage
import java.util.Locale

data class AppLanguage(
    val code: String,
    val arabicName: String,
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
                nativeName = locale.getDisplayLanguage(locale),
            )
        }
        .sortedBy { it.arabicName }

    val codes: Set<String> = languages.map { it.code }.toSet()

    fun nameOf(code: String): String = languages.firstOrNull { it.code == code }?.arabicName ?: code

    fun nativeNameOf(code: String): String = languages.firstOrNull { it.code == code }?.nativeName ?: code
}
