// © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
// Official Channel: https://t.me/RivalStudio
package com.avetaar.rivaltranslate.ui

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

class RivalSpeaker(context: Context) {

    private var ready = false

    private val tts: TextToSpeech = TextToSpeech(context.applicationContext) { status ->
        ready = status == TextToSpeech.SUCCESS
    }

    fun speak(text: String, languageTag: String): Boolean {
        if (!ready || text.isBlank()) return false
        val locale = Locale.forLanguageTag(languageTag)
        val result = tts.setLanguage(locale)
        if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) return false
        tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "rival-$languageTag")
        return true
    }

    fun release() {
        tts.stop()
        tts.shutdown()
    }
}
