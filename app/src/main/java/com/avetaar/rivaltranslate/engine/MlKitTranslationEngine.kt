package com.avetaar.rivaltranslate.engine

import com.google.android.gms.tasks.Task
import com.google.mlkit.nl.translate.TranslateLanguage
import com.google.mlkit.nl.translate.Translation
import com.google.mlkit.nl.translate.Translator
import com.google.mlkit.nl.translate.TranslatorOptions
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

/**
 * On-device translation backed by ML Kit. One [Translator] is kept per language direction and
 * reused until the user deletes one of the language packs it depends on.
 */
class MlKitTranslationEngine : TranslationEngine {

    private val translators = HashMap<String, Translator>()

    override suspend fun translate(text: String, sourceLanguage: String, targetLanguage: String): String {
        if (text.isBlank()) return ""
        if (sourceLanguage == targetLanguage) return text
        return translatorFor(sourceLanguage, targetLanguage).translate(text).awaitTask()
    }

    fun release() {
        translators.values.forEach { it.close() }
        translators.clear()
    }

    private fun translatorFor(sourceLanguage: String, targetLanguage: String): Translator {
        val key = "$sourceLanguage>$targetLanguage"
        return translators.getOrPut(key) {
            Translation.getClient(
                TranslatorOptions.Builder()
                    .setSourceLanguage(TranslateLanguage.fromLanguageTag(sourceLanguage) ?: sourceLanguage)
                    .setTargetLanguage(TranslateLanguage.fromLanguageTag(targetLanguage) ?: targetLanguage)
                    .build()
            )
        }
    }
}

internal suspend fun <T> Task<T>.awaitTask(): T = suspendCancellableCoroutine { continuation ->
    addOnSuccessListener { result -> if (continuation.isActive) continuation.resume(result) }
    addOnFailureListener { error -> if (continuation.isActive) continuation.resumeWithException(error) }
    addOnCanceledListener { continuation.cancel() }
}
