// © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
// Official Channel: https://t.me/RivalStudio
package com.avetaar.rivaltranslate.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

class HistoryRepository(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun load(): List<TranslationEntry> {
        val raw = prefs.getString(KEY_ENTRIES, null) ?: return emptyList()
        return runCatching {
            val array = JSONArray(raw)
            buildList {
                for (index in 0 until array.length()) {
                    val item = array.optJSONObject(index) ?: continue
                    add(
                        TranslationEntry(
                            sourceText = item.optString(KEY_SOURCE),
                            translatedText = item.optString(KEY_TARGET),
                            sourceLanguage = item.optString(KEY_SOURCE_LANGUAGE),
                            targetLanguage = item.optString(KEY_TARGET_LANGUAGE),
                            timestamp = item.optLong(KEY_TIMESTAMP),
                            favorite = item.optBoolean(KEY_FAVORITE),
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    fun save(entries: List<TranslationEntry>) {
        val array = JSONArray()
        entries.forEach { entry ->
            array.put(
                JSONObject().apply {
                    put(KEY_SOURCE, entry.sourceText)
                    put(KEY_TARGET, entry.translatedText)
                    put(KEY_SOURCE_LANGUAGE, entry.sourceLanguage)
                    put(KEY_TARGET_LANGUAGE, entry.targetLanguage)
                    put(KEY_TIMESTAMP, entry.timestamp)
                    put(KEY_FAVORITE, entry.favorite)
                }
            )
        }
        prefs.edit().putString(KEY_ENTRIES, array.toString()).apply()
    }

    private companion object {
        const val PREFS_NAME = "RIVAL_Translate_history"
        const val KEY_ENTRIES = "entries"
        const val KEY_SOURCE = "source"
        const val KEY_TARGET = "target"
        const val KEY_SOURCE_LANGUAGE = "sourceLanguage"
        const val KEY_TARGET_LANGUAGE = "targetLanguage"
        const val KEY_TIMESTAMP = "timestamp"
        const val KEY_FAVORITE = "favorite"
    }
}
