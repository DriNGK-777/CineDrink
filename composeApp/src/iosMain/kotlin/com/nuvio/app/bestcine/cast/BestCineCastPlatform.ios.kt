package com.nuvio.app.bestcine.cast

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

internal actual object BestCineCastPlatform {
    actual val supportsSystemScreenCastShortcut: Boolean = false

    actual val isBatteryOptimizationRestricting: Boolean = false

    actual fun openBatteryOptimizationSettings(): Boolean = false

    actual fun openSystemScreenCastSettings(): Boolean = false

    actual suspend fun discoverSsdpLocations(timeoutMs: Long): List<String> = emptyList()

    actual suspend fun probeHostLocations(hostIp: String, timeoutMs: Long): List<String> = emptyList()

    actual fun startLocalStreamProxy(
        sourceUrl: String,
        headers: Map<String, String>,
        contentType: String,
        isLive: Boolean,
        targetHostIp: String?,
    ): String? = null

    actual fun hasLocalProxyReceivedRequest(): Boolean = false

    actual fun lastLocalProxyDiagnostic(): String? = null

    actual fun stopLocalStreamProxy() = Unit
}

@Composable
internal actual fun BestCineCastModalContainer(
    onDismissRequest: () -> Unit,
    content: @Composable () -> Unit,
) {
    Dialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 460.dp)
                .padding(horizontal = 16.dp, vertical = 20.dp),
            contentAlignment = Alignment.Center,
        ) {
            content()
        }
    }
}
