package com.carereminder.app.tts

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

// Helper object to handle Text To Speech functionality
object TtsManager {

    private var textToSpeech: TextToSpeech? = null

    // Initialize text to speech engine
    fun initialize(context: Context) {
        if (textToSpeech != null) {
            return
        }

        textToSpeech = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                textToSpeech?.language = Locale.getDefault()
            }
        }
    }

    // Speak out text message
    fun speak(message: String) {
        if (textToSpeech != null) {
            textToSpeech?.speak(
                message,
                TextToSpeech.QUEUE_FLUSH,
                null,
                null
            )
        }
    }

    // Stop and shutdown text to speech engine when app closes
    fun shutdown() {
        if (textToSpeech != null) {
            textToSpeech?.stop()
            textToSpeech?.shutdown()
            textToSpeech = null
        }
    }
}