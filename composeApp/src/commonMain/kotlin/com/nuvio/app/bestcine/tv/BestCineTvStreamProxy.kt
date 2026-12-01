package com.nuvio.app.bestcine.tv

/**
 * Encaminha a reprodução dos canais ao vivo por um relay HTTP local.
 *
 * O host do add-on bloqueia o handshake TLS do ffmpeg/libmpv usado pelo player
 * do desktop, mas o cliente HTTP da aplicação consegue acessar o mesmo link.
 * O relay busca a playlist/segmentos e entrega em `127.0.0.1` para o player.
 */
internal expect object BestCineTvStreamProxy {
    fun proxyPlaybackUrl(url: String): String
}
