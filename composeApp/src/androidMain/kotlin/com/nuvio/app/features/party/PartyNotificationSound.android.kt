package com.nuvio.app.features.party

import android.media.AudioManager
import android.media.ToneGenerator

private val partyTone by lazy { ToneGenerator(AudioManager.STREAM_NOTIFICATION, 65) }

internal actual fun playPartyNotificationSound() {
    runCatching { partyTone.startTone(ToneGenerator.TONE_PROP_ACK, 140) }
}
