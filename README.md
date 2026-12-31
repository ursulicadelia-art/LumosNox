# Lumos/Nox

Android flashlight controlled by voice: say **"Lumos"** to turn it on and **"Nox"** to turn it off.

## Usage

1. Open the app and press **Start Listening**.
2. Allow the microphone (the only permission the app asks for).
3. Say "Lumos" or "Nox". The status box shows what the recognizer heard.

Commands work **only while the app is on screen and after pressing Start Listening**. The screen
stays on while listening. Leaving the app or locking the phone stops listening and turns off a
flashlight that the app turned on. Press **Start Listening** again when you come back.

## Requirements

- Android 7.0+ with a camera flash
- A speech recognition service (normally the Google app) with English (US); it may need internet

## Build

The APK is built on Codemagic ([codemagic.yaml](codemagic.yaml)), which runs the unit tests and
`assembleDebug`, then publishes `lumos-nox-debug.apk`.

Each Codemagic machine signs debug builds with its own key, so uninstall the old version before
installing a new APK.

## Code

| File | Role |
|---|---|
| `MainActivity.kt` | UI, microphone permission, start/stop tied to the app being visible |
| `SpeechRecognitionManager.kt` | Continuous listening and error handling |
| `VoiceCommandParser.kt` | Finds "Lumos"/"Nox" in the recognized text |
| `FlashlightManager.kt` | Torch control |

The other guides in this folder describe the earlier background-service version and are outdated.
