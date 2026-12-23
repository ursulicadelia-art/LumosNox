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

    companion object {
        // Common misrecognitions of the spoken words
        private val LUMOS_WORDS = listOf("lumos", "lumoș", "lumus", "lumoss", "lumoz")
        private val NOX_WORDS = listOf("nox", "knox", "nocs", "nocks")
    }

    init {
        speechRecognizer.setRecognitionListener(this)
    }

    fun startListening() {
        if (isListening) return

        isListening = true
        val intent = Intent(android.speech.RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(android.speech.RecognizerIntent.EXTRA_LANGUAGE_MODEL, 
                android.speech.RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(android.speech.RecognizerIntent.EXTRA_LANGUAGE, "en-US")
            putExtra(android.speech.RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
            putExtra(android.speech.RecognizerIntent.EXTRA_MAX_RESULTS, 5)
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
                // Check all alternative transcripts, not only the top one
                val candidates = matches.map { m -> m.lowercase().trim() }
                Log.d(TAG, "Recognized: $candidates")

                when {
                    candidates.any { c -> LUMOS_WORDS.any { w -> c.contains(w) } } -> onCommandDetected("LUMOS")
                    candidates.any { c -> NOX_WORDS.any { w -> c.contains(w) } } -> onCommandDetected("NOX")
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
