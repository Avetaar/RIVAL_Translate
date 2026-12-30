package com.avetaar.rivaltranslate.engine

import com.google.mlkit.common.model.DownloadConditions
import com.google.mlkit.common.model.RemoteModelManager
import com.google.mlkit.nl.translate.TranslateRemoteModel

/**
 * Owns every downloaded language pack: listing, downloading and deleting.
 * A pack is one language (for example Arabic) and is downloaded once by the user's choice.
 */
class LanguagePackManager {

    private val modelManager: RemoteModelManager = RemoteModelManager.getInstance()

    private fun modelFor(language: String): TranslateRemoteModel =
        TranslateRemoteModel.Builder(language).build()

    suspend fun downloadedLanguages(): Set<String> =
        modelManager.getDownloadedModels(TranslateRemoteModel::class.java)
            .awaitTask()
            .map { it.language }
            .toSet()

    suspend fun isDownloaded(language: String): Boolean =
        modelManager.isModelDownloaded(modelFor(language)).awaitTask()

    suspend fun download(language: String) {
        val conditions = DownloadConditions.Builder().build()
        modelManager.download(modelFor(language), conditions).awaitTask()
    }

    suspend fun delete(language: String) {
        modelManager.deleteDownloadedModel(modelFor(language)).awaitTask()
    }
}
