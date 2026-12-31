package com.example.lumosnox

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.SpeechRecognizer
import android.view.WindowManager
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private lateinit var startButton: Button
    private lateinit var stopButton: Button
    private lateinit var statusTextView: TextView
    private lateinit var flashlight: FlashlightManager
    private lateinit var speech: SpeechRecognitionManager

    private var torchStatus: String? = null
    private var heardText: String? = null

    private val microphonePermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) startListening() else statusTextView.setText(R.string.status_no_permission)
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        startButton = findViewById(R.id.start_button)
        stopButton = findViewById(R.id.stop_button)
        statusTextView = findViewById(R.id.status_text)

        flashlight = FlashlightManager(this)
        speech = SpeechRecognitionManager(
            context = this,
            onCommand = ::handleCommand,
            onHeard = { text ->
                heardText = text
                showListeningStatus()
            },
            onFailure = { errorCode ->
                stopListening(getString(R.string.status_speech_error, errorCode))
            }
        )

        startButton.setOnClickListener { onStartClicked() }
        stopButton.setOnClickListener { stopListening(getString(R.string.status_stopped)) }

        setListeningUi(false)
    }

    // Commands work only while the app is on screen
    override fun onStop() {
        if (speech.isListening) stopListening(getString(R.string.status_stopped))
        super.onStop()
    }

    override fun onDestroy() {
        speech.stop()
        flashlight.release()
        super.onDestroy()
    }

    private fun onStartClicked() {
        val permission = Manifest.permission.RECORD_AUDIO
        if (ContextCompat.checkSelfPermission(this, permission) == PackageManager.PERMISSION_GRANTED) {
            startListening()
        } else {
            microphonePermission.launch(permission)
        }
    }

    private fun startListening() {
        if (!SpeechRecognizer.isRecognitionAvailable(this)) {
            statusTextView.setText(R.string.status_no_recognizer)
            return
        }

        torchStatus = null
        heardText = null
        // A screen timeout would close the app's view and stop listening
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        setListeningUi(true)
        showListeningStatus()
        speech.start()
    }

    private fun stopListening(message: String) {
        speech.stop()
        flashlight.release()
        window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        setListeningUi(false)
        statusTextView.text = message
    }

    private fun handleCommand(command: VoiceCommand) {
        val on = command == VoiceCommand.LUMOS
        torchStatus = getString(
            when {
                !flashlight.setTorch(on) -> R.string.status_flashlight_error
                on -> R.string.status_flashlight_on
                else -> R.string.status_flashlight_off
            }
        )
        showListeningStatus()
    }

    private fun showListeningStatus() {
        statusTextView.text = listOfNotNull(
            getString(R.string.status_listening),
            torchStatus,
            heardText?.let { getString(R.string.status_heard, it) }
        ).joinToString("\n")
    }

    private fun setListeningUi(listening: Boolean) {
        startButton.isEnabled = !listening
        stopButton.isEnabled = listening
        startButton.alpha = if (listening) 0.4f else 1f
        stopButton.alpha = if (listening) 1f else 0.4f
    }
}
