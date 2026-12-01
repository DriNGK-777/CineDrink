package com.nuvio.app.bestcine

import platform.Foundation.NSDate
import platform.Foundation.NSUserDefaults
import platform.Foundation.timeIntervalSince1970

private const val IOS_KEY_TV_FAVORITES = "bestcine_tv_favorite_channel_ids"

internal actual object BestCinePlatformStorage {
    private val defaults: NSUserDefaults
        get() = NSUserDefaults.standardUserDefaults

    actual fun loadTvFavoriteChannelIds(): Set<String> {
        val raw = defaults.stringForKey(IOS_KEY_TV_FAVORITES).orEmpty()
        return raw.lineSequence()
            .map(String::trim)
            .filter { it.isNotEmpty() }
            .toSet()
    }

    actual fun saveTvFavoriteChannelIds(ids: Set<String>) {
        defaults.setObject(ids.joinToString("\n"), forKey = IOS_KEY_TV_FAVORITES)
    }
}

internal actual fun bestCineCurrentTimeMillis(): Long =
    (NSDate().timeIntervalSince1970 * 1000.0).toLong()
