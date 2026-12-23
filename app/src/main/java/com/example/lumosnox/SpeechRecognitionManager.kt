package com.example.lumosnox

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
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
        private val NOX_WORDS = listOf("nox", "knox", "nocs", "nocks", "knocks", "nochs", "noks", "nokes", "naks")
        private const val DUPLICATE_WINDOW_MS = 2000L
        private const val ERROR_RESTART_DELAY_MS = 1000L
    }

    private var lastCommand: String? = null
    private var lastCommandTime = 0L
    private val handler = Handler(Looper.getMainLooper())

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
            // Finish each phrase quickly after silence so the next command is heard sooner
            putExtra(android.speech.RecognizerIntent.EXTRA_SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS, 700L)
            putExtra(android.speech.RecognizerIntent.EXTRA_SPEECH_INPUT_POSSIBLY_COMPLETE_SILENCE_LENGTH_MILLIS, 400L)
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
        handler.removeCallbacksAndMessages(null)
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
        // Back off before restarting so a repeating error can't spin the CPU and heat the phone
        if (isListening) {
            handler.postDelayed({ if (isListening) restartListening() }, ERROR_RESTART_DELAY_MS)
        }
    }

    override fun onResults(results: Bundle?) {
        results?.let { handleTranscripts(it) }

        // Restart listening to keep it continuous
        if (isListening) {
            restartListening()
        }
    }

    override fun onPartialResults(partialResults: Bundle?) {
        // React as soon as a keyword appears, without waiting for the final result
        partialResults?.let { handleTranscripts(it) }
    }

    private fun handleTranscripts(bundle: Bundle) {
        val matches = bundle.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
        if (matches.isNullOrEmpty()) return

        // Check all alternative transcripts, not only the top one.
        // Letters only, so "no x" also matches "nox".
        val candidates = matches.map { m -> m.lowercase().filter { it.isLetter() } }
        Log.d(TAG, "Recognized: $candidates")

        val command = when {
            candidates.any { c -> LUMOS_WORDS.any { c.contains(it) } } -> "LUMOS"
            candidates.any { c -> NOX_WORDS.any { c.contains(it) } } -> "NOX"
            else -> return
        }

        // Partial and final results often contain the same word; ignore repeats
        val now = System.currentTimeMillis()
        if (command == lastCommand && now - lastCommandTime < DUPLICATE_WINDOW_MS) return
        lastCommand = command
        lastCommandTime = now
        onCommandDetected(command)
    }

    override fun onEvent(eventType: Int, params: Bundle?) {
        // Event
    }
}
