package com.nuvio.app.bestcine

import com.nuvio.app.bestcine.tv.BestCineTvChannel

/**
 * Controle parental simplificado para a aba de TV ao vivo do CineDrink.
 * O BestCine original usa perfis e PINs próprios; aqui os canais ficam sempre liberados.
 */
internal object BestCineParentalControl {
    fun isRestricted(): Boolean = false

    fun filterTvChannels(channels: List<BestCineTvChannel>): List<BestCineTvChannel> = channels

    fun isKidsTvChannel(channel: BestCineTvChannel): Boolean = false
}
