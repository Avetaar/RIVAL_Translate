// © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
// Official Channel: https://t.me/RivalStudio
package com.avetaar.rivaltranslate.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

data class VocabularyEntry(
    val sourceWord: String,
    val translatedWord: String,
    val sourceLanguage: String,
    val targetLanguage: String,
    val timestamp: Long,
)

class VocabularyRepository(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun load(): List<VocabularyEntry> {
        val raw = prefs.getString(KEY_ENTRIES, null) ?: return emptyList()
        return runCatching {
            val array = JSONArray(raw)
            buildList {
                for (index in 0 until array.length()) {
                    val item = array.optJSONObject(index) ?: continue
                    add(
                        VocabularyEntry(
                            sourceWord = item.optString(KEY_SOURCE),
                            translatedWord = item.optString(KEY_TARGET),
                            sourceLanguage = item.optString(KEY_SOURCE_LANGUAGE),
                            targetLanguage = item.optString(KEY_TARGET_LANGUAGE),
                            timestamp = item.optLong(KEY_TIMESTAMP),
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    fun save(entries: List<VocabularyEntry>) {
        val array = JSONArray()
        entries.forEach { entry ->
            array.put(
                JSONObject().apply {
                    put(KEY_SOURCE, entry.sourceWord)
                    put(KEY_TARGET, entry.translatedWord)
                    put(KEY_SOURCE_LANGUAGE, entry.sourceLanguage)
                    put(KEY_TARGET_LANGUAGE, entry.targetLanguage)
                    put(KEY_TIMESTAMP, entry.timestamp)
                }
            )
        }
        prefs.edit().putString(KEY_ENTRIES, array.toString()).apply()
    }

    private companion object {
        const val PREFS_NAME = "RIVAL_Translate_vocabulary"
        const val KEY_ENTRIES = "entries"
        const val KEY_SOURCE = "source"
        const val KEY_TARGET = "target"
        const val KEY_SOURCE_LANGUAGE = "sourceLanguage"
        const val KEY_TARGET_LANGUAGE = "targetLanguage"
        const val KEY_TIMESTAMP = "timestamp"
    }
}
