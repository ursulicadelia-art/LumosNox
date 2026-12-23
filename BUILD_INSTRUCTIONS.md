# Instrucțiuni Instalare și Build APK

## ⚠️ Pré-Cerințe

### 1. **Instalează Android SDK**
   - Download Android Studio: https://developer.android.com/studio
   - După instalare, Android SDK va fi în: `%USERPROFILE%\AppData\Local\Android\Sdk`
   - Setează variabila de mediu: `ANDROID_SDK_ROOT`

### 2. **Verifică Java**
   - Trebuie Java 11+ sau 17
   - Verific: `java -version`

---

## 🔨 Pași Build

### **Opțiunea 1: Folosind Android Studio** (Ușor - Recomandat)

1. Deschide Android Studio
2. File → Open → Alege folderul `and_apk`
3. Așteaptă sincronizare Gradle
4. Build → Generate Signed Bundle / APK
5. Alege "APK" și urmează wizard-ul
6. APK va fi în: `app/release/app-release.apk`

---

### **Opțiunea 2: Usando Command Line (cu Gradle)**

```bash
# Merge în folder proiect
cd C:\Users\udi1clj\Desktop\and_apk

# Build release APK
.\gradlew.bat assembleRelease
```

**Rezultat:**
- APK va fi: `app\build\outputs\apk\release\app-release.apk`

---

### **Opțiunea 3: Folosind WSL/Git Bash** (Advanced)

```bash
cd /mnt/c/Users/udi1clj/Desktop/and_apk
chmod +x gradlew
./gradlew assembleRelease
```

---

## 📱 Instalare pe Telefon

### **Via File Manager:**
1. Transfer APK pe telefon (USB / Cloud / Email)
2. Deschide APK cu File Manager
3. Click "Install"
4. Acceptă permisiunile
5. Gata! ✓

### **Via USB/ADB:**
```bash
adb install app/build/outputs/apk/release/app-release.apk
```

---

## 🐛 Troubleshooting

### "SDK nu e găsit"
```bash
# Setează manual
set ANDROID_SDK_ROOT=C:\Users\%USERNAME%\AppData\Local\Android\Sdk
```

### "Gradle nu merge"
- Download Gradle wrapper: Proiectul ar trebui să aibă `gradlew.bat`
- Daca nu e, incearca: `gradle wrapper --gradle-version 8.1`

### "Build fails"
- Sterge cache: `gradlew clean`
- Rebuild: `gradlew assembleRelease`

---

## ✅ După Build Reușit

1. APK-ul va fi în: `app/build/outputs/apk/release/app-release.apk`
2. Dimensiune: ~15-20 MB
3. Suport: Android 7.0+ (API 24+)
4. Signat: Release keystore

---

## 🎯 Cum Folosești Aplicația

1. **Deschide Lumos/Nox pe telefon**
2. **Acceptă permisiuni** (Camera, Microfon, etc.)
3. **Click "Start Listening"**
4. **Spune "Lumos"** → ⚡ Lanterna se aprinde
5. **Spune "Nox"** → ⚫ Lanterna se stinge
6. Ruleaza în **background chiar și cu ecranul apagat** 🌙

---

## 📝 Note

- Aplicația folosește **Google Speech Recognition** (cere internet)
- Pentru recunoaștere în limba română, funcționează cel mai bine
- Microfonul trebuie activ pentru voice commands
- Lanterna funcționează pe orice Android 7.0+

---

Spor la build! 🚀
