package com.nuvio.app.bestcine

import com.nuvio.app.core.storage.DesktopStorage

internal actual object BestCinePlatformStorage {
    private const val STORE_NAME = "cinedrink_tv"
    private const val KEY_TV_FAVORITE_IDS = "tv_favorite_channel_ids"

    private val store by lazy { DesktopStorage.store(STORE_NAME) }

    actual fun loadTvFavoriteChannelIds(): Set<String> {
        val raw = store.getString(KEY_TV_FAVORITE_IDS).orEmpty()
        return raw.lineSequence()
            .map(String::trim)
            .filter { it.isNotEmpty() }
            .toSet()
    }

    actual fun saveTvFavoriteChannelIds(ids: Set<String>) {
        val cleaned = ids.map(String::trim).filter { it.isNotEmpty() }.toSet()
        store.putString(KEY_TV_FAVORITE_IDS, cleaned.joinToString("\n"))
    }
}

internal actual fun bestCineCurrentTimeMillis(): Long = System.currentTimeMillis()
