package com.example.lumosnox

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.util.Log

/** Continuous listening on top of [SpeechRecognizer]. Must be used from the main thread. */
class SpeechRecognitionManager(
    private val context: Context,
    private val onCommand: (VoiceCommand) -> Unit,
    private val onHeard: (String) -> Unit,
    private val onFailure: (errorCode: Int) -> Unit
) : RecognitionListener {

    var isListening = false
        private set

    private var recognizer: SpeechRecognizer? = null
    private var consecutiveFailures = 0
    private val handler = Handler(Looper.getMainLooper())

    fun start() {
        if (isListening) return
        isListening = true
        consecutiveFailures = 0
        createRecognizer()
        listen()
    }

    fun stop() {
        isListening = false
        handler.removeCallbacksAndMessages(null)
        releaseRecognizer()
    }

    private fun createRecognizer() {
        releaseRecognizer()
        recognizer = SpeechRecognizer.createSpeechRecognizer(context).also {
            it.setRecognitionListener(this)
        }
    }

    private fun releaseRecognizer() {
        try {
            // cancel(), unlike stopListening(), doesn't deliver a late result
            recognizer?.cancel()
            recognizer?.destroy()
        } catch (e: Exception) {
            Log.w(TAG, "Error releasing recognizer", e)
        }
        recognizer = null
    }

    private fun listen() {
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-US")
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 5)
            putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS, 700L)
            putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_POSSIBLY_COMPLETE_SILENCE_LENGTH_MILLIS, 400L)
        }
        recognizer?.startListening(intent)
    }

    private fun restart(delayMs: Long, recreate: Boolean = false) {
        handler.removeCallbacksAndMessages(null)
        handler.postDelayed({
            if (recreate) createRecognizer()
            listen()
        }, delayMs)
    }

    override fun onResults(results: Bundle?) {
        if (!isListening) return
        consecutiveFailures = 0
        handleTranscripts(results)
        restart(RESTART_DELAY_MS)
    }

    override fun onPartialResults(partialResults: Bundle?) {
        // React as soon as a keyword appears, without waiting for the final result
        if (isListening) handleTranscripts(partialResults)
    }

    override fun onError(error: Int) {
        if (!isListening) return
        Log.d(TAG, "Speech recognition error: $error")

        when (error) {
            // Normal whenever nobody is speaking
            SpeechRecognizer.ERROR_NO_MATCH,
            SpeechRecognizer.ERROR_SPEECH_TIMEOUT -> {
                consecutiveFailures = 0
                restart(RESTART_DELAY_MS)
            }
            SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> onFailure(error)
            // Retry with a growing delay, then give up instead of looping forever
            else -> if (++consecutiveFailures >= MAX_FAILURES) {
                onFailure(error)
            } else {
                restart(ERROR_DELAY_MS * consecutiveFailures, recreate = true)
            }
        }
    }

    private fun handleTranscripts(bundle: Bundle?) {
        val transcripts = bundle?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
        val best = transcripts?.firstOrNull()
        if (best.isNullOrBlank()) return

        onHeard(best)
        VoiceCommandParser.parse(transcripts)?.let(onCommand)
    }

    override fun onReadyForSpeech(params: Bundle?) = Unit
    override fun onBeginningOfSpeech() = Unit
    override fun onRmsChanged(rmsdB: Float) = Unit
    override fun onBufferReceived(buffer: ByteArray?) = Unit
    override fun onEndOfSpeech() = Unit
    override fun onEvent(eventType: Int, params: Bundle?) = Unit

    private companion object {
        const val TAG = "SpeechRecognition"
        const val RESTART_DELAY_MS = 100L
        const val ERROR_DELAY_MS = 1000L
        const val MAX_FAILURES = 5
    }
}
