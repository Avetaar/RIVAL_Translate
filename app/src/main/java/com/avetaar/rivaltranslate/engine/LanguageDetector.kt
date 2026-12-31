// © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
// Official Channel: https://t.me/RivalStudio
package com.avetaar.rivaltranslate.engine

import com.google.mlkit.nl.languageid.LanguageIdentification
import com.google.mlkit.nl.languageid.LanguageIdentificationOptions
import com.google.mlkit.nl.languageid.LanguageIdentifier
import com.google.mlkit.nl.translate.TranslateLanguage

class LanguageDetector {

    private val client: LanguageIdentifier = LanguageIdentification.getClient(
        LanguageIdentificationOptions.Builder()
            .setConfidenceThreshold(0.55f)
            .build()
    )

    suspend fun detect(text: String): String? {
        if (text.length < 3) return null
        val tag = client.identifyLanguage(text).awaitTask()
        if (tag == LanguageIdentifier.UNDETERMINED_LANGUAGE_TAG) return null
        return TranslateLanguage.fromLanguageTag(tag)
    }

    fun release() {
        client.close()
    }
}
