package com.avetaar.rivaltranslate.engine

/**
 * Translates text fully on the device. Implementations must not call any remote service.
 */
interface TranslationEngine {
    suspend fun translate(text: String, sourceLanguage: String, targetLanguage: String): String
}
