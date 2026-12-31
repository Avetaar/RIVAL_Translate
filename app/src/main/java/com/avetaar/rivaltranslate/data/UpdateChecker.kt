// © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
// Official Channel: https://t.me/RivalStudio
package com.avetaar.rivaltranslate.data

import java.net.HttpURLConnection
import java.net.URL

object UpdateChecker {

    const val CURRENT_VERSION = "1.0.0"

    private const val RELEASE_URL = "https://api.github.com/repos/Avetaar/RIVAL_Translate/releases/latest"

    fun latestVersion(): String? {
        val connection = (URL(RELEASE_URL).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = 8000
            readTimeout = 8000
            setRequestProperty("Accept", "application/vnd.github+json")
        }
        return try {
            if (connection.responseCode != 200) return null
            val body = connection.inputStream.bufferedReader().use { it.readText() }
            val marker = "\"tag_name\""
            val markerIndex = body.indexOf(marker)
            if (markerIndex < 0) return null
            val afterMarker = body.substring(markerIndex + marker.length)
            val firstQuote = afterMarker.indexOf('"')
            val secondQuote = afterMarker.indexOf('"', firstQuote + 1)
            if (firstQuote < 0 || secondQuote < 0) return null
            afterMarker.substring(firstQuote + 1, secondQuote).removePrefix("v")
        } catch (error: Exception) {
            null
        } finally {
            connection.disconnect()
        }
    }

    fun isNewer(remote: String, current: String): Boolean {
        val remoteParts = remote.split(".").mapNotNull { it.toIntOrNull() }
        val currentParts = current.split(".").mapNotNull { it.toIntOrNull() }
        val size = maxOf(remoteParts.size, currentParts.size)
        for (index in 0 until size) {
            val r = remoteParts.getOrElse(index) { 0 }
            val c = currentParts.getOrElse(index) { 0 }
            if (r != c) return r > c
        }
        return false
    }
}
