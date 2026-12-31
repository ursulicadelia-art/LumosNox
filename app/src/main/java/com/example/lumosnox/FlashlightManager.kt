package com.example.lumosnox

import android.content.Context
import android.hardware.camera2.CameraCharacteristics
import android.hardware.camera2.CameraManager
import android.util.Log

class FlashlightManager(context: Context) {

    private val cameraManager = context.getSystemService(Context.CAMERA_SERVICE) as CameraManager

    private val cameraId: String? = try {
        cameraManager.cameraIdList.firstOrNull {
            cameraManager.getCameraCharacteristics(it)
                .get(CameraCharacteristics.FLASH_INFO_AVAILABLE) == true
        }
    } catch (e: Exception) {
        Log.w(TAG, "Cannot read cameras", e)
        null
    }

    private var turnedOnByApp = false

    /**
     * Returns false if there is no flash or the camera is in use.
     * The request is always sent, because the torch can also be toggled from quick settings.
     */
    fun setTorch(on: Boolean): Boolean {
        val id = cameraId ?: return false
        return try {
            cameraManager.setTorchMode(id, on)
            turnedOnByApp = on
            true
        } catch (e: Exception) {
            Log.w(TAG, "Cannot change torch mode", e)
            false
        }
    }

    fun release() {
        if (turnedOnByApp) setTorch(false)
    }

    private companion object {
        const val TAG = "Flashlight"
    }
}
