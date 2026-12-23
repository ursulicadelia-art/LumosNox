package com.example.lumosnox

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder
import android.os.PowerManager
import android.util.Log
import androidx.core.app.NotificationCompat

class LumosNoxService : Service() {

    private lateinit var speechRecognizer: SpeechRecognitionManager
    private lateinit var flashlight: FlashlightManager
    private lateinit var wakeLock: PowerManager.WakeLock
    private val TAG = "LumosNoxService"
    private val CHANNEL_ID = "lumosnox_channel"
    private val NOTIFICATION_ID = 1

    override fun onCreate() {
        super.onCreate()
        Log.d(TAG, "Service created")

        // Initialize flashlight manager
        flashlight = FlashlightManager(this)

        // Initialize speech recognition
        speechRecognizer = SpeechRecognitionManager(this) { command ->
            handleCommand(command)
        }

        // Acquire wake lock to keep CPU running
        val powerManager = getSystemService(POWER_SERVICE) as PowerManager
        wakeLock = powerManager.newWakeLock(
            PowerManager.PARTIAL_WAKE_LOCK,
            "LumosNox::WakeLock"
        )
        wakeLock.acquire()

        // Create notification channel for Android 8+
        createNotificationChannel()

        // Start as foreground service
        startForeground(NOTIFICATION_ID, createNotification())
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d(TAG, "Service started")
        speechRecognizer.startListening()
        return START_STICKY
    }

    override fun onDestroy() {
        Log.d(TAG, "Service destroyed")
        speechRecognizer.stopListening()
        speechRecognizer.destroy()
        flashlight.release()

        try {
            if (wakeLock.isHeld) {
                wakeLock.release()
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error releasing wake lock", e)
        }

        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun handleCommand(command: String) {
        Log.d(TAG, "Command received: $command")

        when (command) {
            "LUMOS" -> {
                flashlight.turnOnFlashlight()
                Log.d(TAG, "Flashlight turned ON")
            }
            "NOX" -> {
                flashlight.turnOffFlashlight()
                Log.d(TAG, "Flashlight turned OFF")
            }
        }

        updateNotification()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Lumos/Nox Service",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Voice control for flashlight"
                enableVibration(false)
                enableLights(false)
            }

            val notificationManager = getSystemService(NotificationManager::class.java)
            notificationManager?.createNotificationChannel(channel)
        }
    }

    private fun createNotification(): Notification {
        val status = if (flashlight.isFlashlightEnabled()) "ON" else "OFF"
        
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Lumos/Nox - Voice Control")
            .setContentText("Listening... Flashlight: $status")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setOngoing(true)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .build()
    }

    private fun updateNotification() {
        val status = if (flashlight.isFlashlightEnabled()) "ON" else "OFF"
        
        val notification = NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Lumos/Nox - Voice Control")
            .setContentText("Listening... Flashlight: $status")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setOngoing(true)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .build()

        val notificationManager = getSystemService(NotificationManager::class.java)
        notificationManager?.notify(NOTIFICATION_ID, notification)
    }
}
