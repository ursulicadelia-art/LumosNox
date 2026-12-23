package com.example.lumosnox

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.SpeechRecognizer
import android.util.Log

class SpeechRecognitionManager(
    private val context: Context,
    private val onCommandDetected: (command: String) -> Unit
) : RecognitionListener {

    private val speechRecognizer: SpeechRecognizer = SpeechRecognizer.createSpeechRecognizer(context)
    private var isListening = false
    private val TAG = "SpeechRecognition"

    init {
        speechRecognizer.setRecognitionListener(this)
    }

    fun startListening() {
        if (isListening) return

        isListening = true
        val intent = Intent(android.speech.RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(android.speech.RecognizerIntent.EXTRA_LANGUAGE_MODEL, 
                android.speech.RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(android.speech.RecognizerIntent.EXTRA_LANGUAGE, "ro_RO")
            putExtra(android.speech.RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
            putExtra(android.speech.RecognizerIntent.EXTRA_MAX_RESULTS, 1)
        }

        try {
            speechRecognizer.startListening(intent)
        } catch (e: Exception) {
            Log.e(TAG, "Error starting listening", e)
            isListening = false
        }
    }

    fun stopListening() {
        isListening = false
        try {
            speechRecognizer.stopListening()
        } catch (e: Exception) {
            Log.e(TAG, "Error stopping listening", e)
        }
    }

    fun destroy() {
        stopListening()
        speechRecognizer.destroy()
    }

    private fun restartListening() {
        stopListening()
        startListening()
    }

    override fun onReadyForSpeech(params: Bundle?) {
        Log.d(TAG, "Ready for speech")
    }

    override fun onBeginningOfSpeech() {
        Log.d(TAG, "Beginning of speech")
    }

    override fun onRmsChanged(rmsdB: Float) {
        // Speech level changed
    }

    override fun onBufferReceived(buffer: ByteArray?) {
        // Buffer received
    }

    override fun onEndOfSpeech() {
        Log.d(TAG, "End of speech")
    }

    override fun onError(error: Int) {
        Log.e(TAG, "Speech recognition error: $error")
        // Restart listening after error
        if (isListening) {
            restartListening()
        }
    }

    override fun onResults(results: Bundle?) {
        results?.let {
            val matches = it.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
            if (!matches.isNullOrEmpty()) {
                val command = matches[0].lowercase().trim()
                Log.d(TAG, "Recognized: $command")

                // Check for Lumos or Nox commands
                when {
                    command.contains("lumos") -> onCommandDetected("LUMOS")
                    command.contains("nox") -> onCommandDetected("NOX")
                }
            }
        }

        // Restart listening to keep it continuous
        if (isListening) {
            restartListening()
        }
    }

    override fun onPartialResults(partialResults: Bundle?) {
        // Partial results
    }

    override fun onEvent(eventType: Int, params: Bundle?) {
        // Event
    }
}
