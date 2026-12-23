# Proiect Android - Lumos/Nox Voice Control

## Descriere
Aplicație Android care controlează lanterna telefonului (camera flash) prin comenzi vocale:
- **"Lumos"** - aprinde lanterna
- **"Nox"** - oprește lanterna

## Structura Proiectului

```
LumosNox/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── AndroidManifest.xml
│   │   │   ├── java/com/example/lumosnox/
│   │   │   │   ├── MainActivity.kt
│   │   │   │   └── SpeechRecognitionManager.kt
│   │   │   └── res/
│   │   │       ├── layout/
│   │   │       │   └── activity_main.xml
│   │   │       ├── values/
│   │   │       │   ├── strings.xml
│   │   │       │   └── colors.xml
│   │   │       └── drawable/
│   ├── build.gradle
│   └── proguard-rules.pro
├── build.gradle
├── settings.gradle
├── gradle.properties
└── local.properties
```

## Componente Principale

### 1. **MainActivity.kt**
   - Interfață folosind XML layout
   - Butoane pentru pornire/oprire recunoaștere vocală
   - Affișare status lanternă și comenzi recunoscute
   - Start/Stop Foreground Service

### 2. **LumosNoxService.kt** (Foreground Service)
   - Ruleaza în background chiar și cu ecranul apagat
   - Gestionează speech recognition continuu
   - Controlează lanterna
   - Notificare persistent (Android 8.0+)
   - Wake locks pentru a păstra CPU activ

### 3. **SpeechRecognitionManager.kt**
   - Folosește `SpeechRecognizer` din Android SDK
   - Ascultă comenzi vocale în loop
   - Trigger-uri pentru "Lumos" și "Nox"
   - Restart automat pe erori

### 4. **FlashlightManager.kt**
   - Controlează lanterna folosind `Camera2` API
   - Pornire/oprire flash
   - Gestionează resurse camera

## Permisiuni Necesare
- `CAMERA` - acces la lanterna
- `RECORD_AUDIO` - recunoaștere vocală
- `INTERNET` - Google Speech-to-Text
- `FOREGROUND_SERVICE` - rulare background service (Android 12+)
- `FOREGROUND_SERVICE_MICROPHONE` - acces mic în background
- `WAKE_LOCK` - menținere CPU activ

## Dependențe
- AndroidX
- Jetpack Compose (UI modern) SAU XML layouts
- Google Play Services (SpeechRecognizer)

## Pași Implementare

1. ✅ Creare structură proiect Gradle
2. ✅ Configurare build.gradle
3. ✅ Implementare SpeechRecognitionManager
4. ✅ Implementare FlashlightManager
5. ✅ Creare UI (MainActivity)
6. ✅ Setare permisiuni în AndroidManifest.xml
7. ✅ Testare pe emulator/dispozitiv real
8. ✅ Build APK

## Flux Aplicație

1. Utilizatorul pornește aplicația
2. Click pe buton "Start Listening" - pornește Foreground Service
3. Serviciul ruleaza în background (chiar și cu ecranul apagat)
4. Microfonul ascultă continuu comenzi vocale
5. Când detectează "Lumos" → aprinde lanterna
6. Când detectează "Nox" → oprește lanterna
7. Click pe "Stop Listening" - oprește serviciul
8. Notificare persistent arată că serviciul ruleaza

## Tehnologii Utilizate
- **Kotlin** - limbaj de programare
- **Android API 24+** (Android 7.0+)
- **SpeechRecognizer** - recunoaștere vocală
- **Camera2 API** - control lanternă
- **Jetpack Compose** (opțional pentru UI)

## Considerații
- Aplicația trebuie să ruleze în background
- Trebuie confirmări de permisiuni (Android 6.0+)
- Recunoașterea vocală necesită internetul pentru precizie maximă
- Testare pe dispozitiv real recomandată (emulator-ul nu are lanternă)

