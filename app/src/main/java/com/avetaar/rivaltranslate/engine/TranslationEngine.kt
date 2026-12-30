// © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
// Official Channel: https://t.me/RivalStudio
package com.avetaar.rivaltranslate.engine

interface TranslationEngine {
    suspend fun translate(text: String, sourceLanguage: String, targetLanguage: String): String
}
