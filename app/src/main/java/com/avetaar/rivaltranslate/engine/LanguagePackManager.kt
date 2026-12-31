// © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
// Official Channel: https://t.me/RivalStudio
package com.avetaar.rivaltranslate.engine

import com.google.mlkit.common.model.DownloadConditions
import com.google.mlkit.common.model.RemoteModelManager
import com.google.mlkit.nl.translate.TranslateRemoteModel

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

    suspend fun download(language: String, wifiOnly: Boolean = false) {
        val builder = DownloadConditions.Builder()
        if (wifiOnly) builder.requireWifi()
        modelManager.download(modelFor(language), builder.build()).awaitTask()
    }

    suspend fun delete(language: String) {
        modelManager.deleteDownloadedModel(modelFor(language)).awaitTask()
    }
}
