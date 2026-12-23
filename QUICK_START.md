# ⚡ QUICK START GUIDE - Lumos/Nox

## 🚀 5 Minute Setup

### **Pasul 1: Verifică Prerequisites** (1 min)

```powershell
# Check Java
java -version
# Should be 11+

# Check if Android SDK exists
dir "%USERPROFILE%\AppData\Local\Android\Sdk"
```

If Android SDK nu e găsit, **download Android Studio**: https://developer.android.com/studio

---

### **Pasul 2: Navigate to Project** (30 sec)

```powershell
cd C:\Users\udi1clj\Desktop\and_apk
```

---

### **Pasul 3: Build APK** (10-15 min)

```powershell
# Clean build cache (first time)
.\gradlew.bat clean

# Build release APK
.\gradlew.bat assembleRelease
```

**Rezultat:**
```
✅ app\build\outputs\apk\release\app-release.apk
```

**Dimensiune**: ~15-20 MB

---

### **Pasul 4: Transfer to Phone** (2 min)

Alege una:

**A) Via USB Cable**
```powershell
adb install app/build/outputs/apk/release/app-release.apk
```

**B) Via File Transfer**
1. Connect USB
2. Copy `app-release.apk` to phone storage
3. Open on phone & install

**C) Via Cloud**
1. Upload APK to Google Drive / OneDrive
2. Download on phone
3. Install

---

### **Pasul 5: Test on Phone** (2 min)

```
1. Open "Lumos/Nox" app
2. Accept permissions (Camera, Microphone)
3. Click "Start Listening"
4. Say "Lumos" ➜ ⚡ Flashlight ON
5. Say "Nox" ➜ ⚫ Flashlight OFF
```

✅ **Done!**

---

## 📋 Troubleshooting Quick Fixes

| Problem | Fix |
|---------|-----|
| **"gradle not found"** | Run from same terminal or restart |
| **"SDK path not found"** | Set `ANDROID_SDK_ROOT` environment variable |
| **"Build fails"** | Run `.\gradlew.bat clean` then retry |
| **"Voice not working"** | Check internet + microphone permission |
| **"Flashlight off"** | Test on real phone (emulator has no hardware) |
| **"Permissions denied"** | Grant permissions when app asks |

---

## 🎯 Commands Cheat Sheet

```powershell
# Clean build
.\gradlew.bat clean

# Build release APK
.\gradlew.bat assembleRelease

# Build debug APK (faster)
.\gradlew.bat assembleDebug

# Install on connected phone
adb install app/build/outputs/apk/release/app-release.apk

# View build output
.\gradlew.bat assembleRelease --info

# Show gradle tasks
.\gradlew.bat tasks
```

---

## 🔊 Voice Commands

| Command | Action |
|---------|--------|
| **"Lumos"** | Turn flashlight ON |
| **"Nox"** | Turn flashlight OFF |

Tips:
- Speak clearly
- Full sentence works better: "Zic lumos" vs just "Lumos"
- Requires internet (Google API)
- Romanian language is set by default

---

## 📱 After Installation

**First Launch:**
1. App asks for permissions
2. Accept all (Camera, Microphone, etc.)
3. Click "Start Listening"

**Features:**
- ✅ Works in background
- ✅ Works with screen off
- ✅ Persistent notification shows status
- ✅ Auto-restart on error

**To Stop:**
- Click "Stop Listening" in app
- Or swipe notification away

---

## 📂 Project Structure Recap

```
and_apk/
├── app/src/main/
│   ├── java/com/example/lumosnox/
│   │   ├── MainActivity.kt .............. UI
│   │   ├── LumosNoxService.kt .......... Background service
│   │   ├── SpeechRecognitionManager.kt . Voice recognition
│   │   └── FlashlightManager.kt ........ Flashlight control
│   └── res/ ........................... Resources (UI)
├── build.gradle ....................... Gradle config
├── gradlew.bat ........................ Build script (Windows)
└── README.md .......................... Full documentation
```

---

## 🔗 Important Links

- **Android Studio**: https://developer.android.com/studio
- **Android Docs**: https://developer.android.com/docs
- **Gradle**: https://gradle.org/
- **Kotlin**: https://kotlinlang.org/

---

## ✅ Verification Checklist

Before building:
- [ ] Java installed (`java -version`)
- [ ] Android SDK installed
- [ ] Project folder: `C:\Users\udi1clj\Desktop\and_apk`
- [ ] `gradlew.bat` exists
- [ ] All .kt files present

After building:
- [ ] `app-release.apk` created (~15-20 MB)
- [ ] APK size reasonable
- [ ] No build errors

After installing:
- [ ] App appears in phone's app list
- [ ] App can be opened
- [ ] Permissions can be granted
- [ ] "Start Listening" button works

---

## 🎓 Next Steps

1. ✅ Build APK
2. ✅ Install on phone
3. ✅ Test commands
4. 📚 Read README.md for advanced info
5. 🔧 Customize in code (change language, add commands, etc.)

---

## 💬 Need Help?

Check these files:
1. **PLAN.md** - Architecture & design
2. **BUILD_INSTRUCTIONS.md** - Detailed build steps
3. **README.md** - Full documentation
4. **Source code comments** - Code explanation

---

**Ready? Start with Pasul 1!** 🚀
