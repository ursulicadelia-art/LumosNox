package com.example.lumosnox

import android.content.Context
import android.hardware.camera2.CameraManager
import android.os.Build

class FlashlightManager(private val context: Context) {

    private val cameraManager: CameraManager = 
        context.getSystemService(Context.CAMERA_SERVICE) as CameraManager
    
    private var cameraId: String? = null
    private var isFlashlightOn = false

    init {
        try {
            cameraId = cameraManager.cameraIdList.firstOrNull {
                cameraManager.getCameraCharacteristics(it)
                    .get(android.hardware.camera2.CameraCharacteristics.FLASH_INFO_AVAILABLE) == true
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun turnOnFlashlight() {
        if (isFlashlightOn) return
        
        try {
            cameraId?.let {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    cameraManager.setTorchMode(it, true)
                    isFlashlightOn = true
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun turnOffFlashlight() {
        if (!isFlashlightOn) return
        
        try {
            cameraId?.let {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    cameraManager.setTorchMode(it, false)
                    isFlashlightOn = false
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun toggleFlashlight() {
        if (isFlashlightOn) {
            turnOffFlashlight()
        } else {
            turnOnFlashlight()
        }
    }

    fun isFlashlightEnabled(): Boolean = isFlashlightOn

    fun release() {
        try {
            if (isFlashlightOn) {
                turnOffFlashlight()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
