# 🔥 Lumos/Nox - Android Voice Control Flashlight App

Aplicație Android pe care o controlezi cu comenzi vocale: **"Lumos"** pentru aprinderea lanterner și **"Nox"** pentru stingere.

## ✨ Caracteristici

✅ **Comandă vocală**: Spune "Lumos" sau "Nox"  
✅ **Background Service**: Funcționează chiar și cu ecranul apagat  
✅ **Wake Lock**: CPU rămâne activ pentru ascultare continuă  
✅ **Notificare Persistentă**: Arată status-ul serviciului  
✅ **Suport Android 7.0+**: Compatibil cu orice telefon recent  
✅ **Recunoaștere vocală în limba română**  

---

## 📱 Cum Funcționează

```
1. Deschizi aplicația Lumos/Nox
2. Click "Start Listening" 
3. Acceptezi permisiunile (Camera, Microfon)
4. Spui "Lumos" → ⚡ Lanterna se aprinde
5. Spui "Nox" → ⚫ Lanterna se stinge
6. Ruleaza în background, chiar și cu telefon în buzunar!
```

---

## 🛠️ Structura Proiect

```
LumosNox/
├── app/
│   ├── src/main/
│   │   ├── AndroidManifest.xml          # Permisiuni și declarări
│   │   ├── java/com/example/lumosnox/
│   │   │   ├── MainActivity.kt          # UI principal
│   │   │   ├── LumosNoxService.kt       # Foreground Service
│   │   │   ├── SpeechRecognitionManager.kt  # Voice recognition
│   │   │   └── FlashlightManager.kt     # Control lanternă
│   │   └── res/
│   │       ├── layout/activity_main.xml
│   │       ├── drawable/status_background.xml
│   │       └── values/
│   │           ├── strings.xml
│   │           ├── colors.xml
│   │           └── styles.xml
│   └── build.gradle
├── build.gradle
├── settings.gradle
├── gradle.properties
├── gradlew & gradlew.bat               # Gradle wrapper
├── PLAN.md                              # Plan detaliat
└── BUILD_INSTRUCTIONS.md                # Instrucțiuni build
```

---

## 🔧 Setup & Build

### **Prerequisite**
- Android SDK (instalat cu Android Studio)
- Java 11+ (verifică cu `java -version`)

### **Build APK**

```bash
# Merge în folder
cd C:\Users\udi1clj\Desktop\and_apk

# Build
.\gradlew.bat assembleRelease
```

**APK Output:** `app\build\outputs\apk\release\app-release.apk`

---

## 📝 Permisiuni Necesare

- `CAMERA` - Acces lanternă
- `RECORD_AUDIO` - Microfon pentru comenzi vocale
- `INTERNET` - Google Speech Recognition
- `WAKE_LOCK` - CPU rămâne activ
- `FOREGROUND_SERVICE` - Rulare background (Android 12+)
- `FOREGROUND_SERVICE_MICROPHONE` - Microfon în background

**Aplicația va cere permisiile la prima rulare** ✓

---

## 📲 Instalare pe Telefon

### **Metoda 1: Prin File Manager (Ușor)**
1. Transferă APK pe telefon (USB / WhatsApp / Cloud)
2. Deschide APK
3. Click "Install"
4. Acceptă permisiuni
5. ✅ Gata!

### **Metoda 2: Prin ADB (Advanced)**
```bash
adb install app/build/outputs/apk/release/app-release.apk
```

### **Metoda 3: Prin Android Studio**
1. Conectează telefonul cu USB + activează USB Debugging
2. Click "Run" în Android Studio
3. Alege telefon
4. ✅ Instalează și lansează automat

---

## 🎯 Componente Principale

### **MainActivity.kt**
- Interfață cu 2 butoane: "Start Listening" și "Stop Listening"
- Afișează status curent
- Cere permisiuni la pornire
- Pornește/oprește Foreground Service

### **LumosNoxService.kt** (Foreground Service)
- **Ruleaza în background** chiar și cu ecranul apagat ⭐
- Gestionează SpeechRecognizer continuu
- Deține wake lock pentru CPU
- Afișează notificare persistentă
- Redeschide ascultare după erori

### **SpeechRecognitionManager.kt**
- Folosește Android's native `SpeechRecognizer`
- Detectează "Lumos" și "Nox" în text recunoscut
- Restart automat după finalizare propoziție

### **FlashlightManager.kt**
- Folosește `Camera2 API`
- Control torch mode on/off
- Verifică dacă dispozitivul are lanternă

---

## 🔊 Cum Funcționează Voice Recognition

1. **SpeechRecognizer** ascultă audio continuu
2. Trimite audio la **Google Speech Recognition API**
3. Primește text înapoi
4. Caută cuvintele "lumos" sau "nox"
5. Executează comandă corespunzătoare
6. Redeschide ascultare automat

**Notă**: Necesită internet pentru precizie maximă. Funcționează mai bine cu accent clar și propoziție completă ("Zic lumos" vs. "Lumos").

---

## ⚠️ Troubleshooting

### **APK Nu Se Construiește**
```bash
# Curăță cache
.\gradlew.bat clean

# Rebuild
.\gradlew.bat assembleRelease
```

### **Eroare: Android SDK Nu Găsit**
1. Deschide Android Studio
2. File → Settings → Appearance & Behavior → System Settings → Android SDK
3. Verifică SDK Installation Path
4. Copiază path-ul și setează variabila de mediu `ANDROID_SDK_ROOT`

### **Voice Recognition Nu Funcționează**
- Verifica dacă microfonul este activ
- Verifica conexiunea internet (cere Google API)
- Verifica limbajul în `SpeechRecognitionManager.kt` (setez "ro_RO" pt. română)

### **Lanterna Nu Se Aprinde**
- Verifica dacă telefonul are lanternă (emulator-ul nu are!)
- Verifica permisii Camera
- Verifica loguri cu `adb logcat`

---

## 📊 Specificații Aplicație

| Aspect | Valoare |
|--------|---------|
| **API Min** | 24 (Android 7.0) |
| **API Target** | 34 (Android 14) |
| **Dimensiune APK** | ~15-20 MB |
| **Limbă** | Română (configurabil) |
| **Mod Excecuție** | Foreground Service |
| **Limbaj** | Kotlin |
| **Build System** | Gradle 8.1 |

---

## 🚀 Versiuni Viitoare

Idei pentru upgrade:
- [ ] Multi-language support (EN, FR, ES, etc.)
- [ ] Custom wake words
- [ ] Battery optimization
- [ ] Notification de comenzi recunoscute
- [ ] Widget pentru control rapid
- [ ] Settings page cu opțiuni
- [ ] Offline voice recognition (PocketSphinx)

---

## 📄 Licență

Proiect educațional, folosit liber.

---

## 👨‍💻 Autor

Creat cu ❤️ folosind Copilot SDK in VS Code

---

**Spor la dezvoltare și testare! 🎉**
