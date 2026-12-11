package com.carereminder.app.tts

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

object TtsManager {

    private var textToSpeech: TextToSpeech? = null

    fun initialize(
        context: Context
    ) {

        if (textToSpeech != null) return

        textToSpeech = TextToSpeech(
            context
        ) { status ->

            if (status == TextToSpeech.SUCCESS) {

                textToSpeech?.language =
                    Locale.getDefault()
            }
        }
    }

    fun speak(
        message: String
    ) {

        textToSpeech?.speak(
            message,
            TextToSpeech.QUEUE_FLUSH,
            null,
            null
        )
    }

    fun shutdown() {

        textToSpeech?.stop()
        textToSpeech?.shutdown()
        textToSpeech = null
    }
}
