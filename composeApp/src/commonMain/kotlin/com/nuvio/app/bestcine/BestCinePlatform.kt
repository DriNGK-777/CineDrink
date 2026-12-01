package com.nuvio.app.bestcine

internal expect object BestCinePlatformStorage {
    fun loadTvFavoriteChannelIds(): Set<String>
    fun saveTvFavoriteChannelIds(ids: Set<String>)
}

internal expect fun bestCineCurrentTimeMillis(): Long
