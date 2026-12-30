package com.avetaar.rivaltranslate.data

data class TranslationEntry(
    val sourceText: String,
    val translatedText: String,
    val sourceLanguage: String,
    val targetLanguage: String,
    val timestamp: Long,
)
