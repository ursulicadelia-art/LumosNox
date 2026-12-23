# 📱 BUILD APK - OFFLINE GUIDE (For Restricted Networks)

## ⚠️ Situație
Sistemul tău are restricții de proxy care împiedică descărcarea Gradle și a SDK-urilor.

## ✅ Soluții (în ordine de preferință)

### **OPȚIUNEA 1: Android Studio (RECOMMENDED)** ⭐

Aceasta e cea mai ușoară și nu necesită linie de comandă:

1. **Descarcă Android Studio**
   - https://developer.android.com/studio (pe computer cu internet)
   - Transfer pe your computer via USB/Cloud

2. **Instalează Android Studio**
   - Rulează instalatorul
   - Alege componente: Android SDK, Emulator (opțional)
   - Lasă să descarce și instaleze (va cere internet)

3. **Deschide Proiectul**
   - File → Open → Alege `C:\Users\udi1clj\Desktop\and_apk`
   - Lasă gradle sync
   - Build → Generate Signed Bundle / APK
   - Alege APK → Next → Alege keystore (create new dacă nu ai)
   - Finish

4. **APK Gata**
   - Locația: `app/release/app-release.apk`
   - Dimensiune: 15-20 MB

---

### **OPȚIUNEA 2: Gradle Manual Setup**

Dacă vrei command line:

#### **A. Download Gradle Binary Manual (pe computer cu internet)**

1. Merge la: https://gradle.org/releases/
2. Download: `gradle-8.1-bin.zip`
3. Transfer pe your computer (USB/Cloud)
4. Extrage la: `C:\tools\gradle-8.1`

#### **B. Setup Environment Variables**

```batch
# CMD Command Prompt (as Admin)
setx GRADLE_HOME C:\tools\gradle-8.1
setx PATH %PATH%;C:\tools\gradle-8.1\bin
```

#### **C. Build APK**

```batch
cd C:\Users\udi1clj\Desktop\and_apk
gradle assembleRelease
```

---

### **OPȚIUNEA 3: Folosind Gradle Wrapper (cu internet)**

Dacă mai târziu ai internet:

```bash
cd C:\Users\udi1clj\Desktop\and_apk

# Generate wrapper
gradle wrapper --gradle-version 8.1

# Build
.\gradlew.bat assembleRelease
```

---

### **OPȚIUNEA 4: Online Build Service** (Nu recomand pentru production)

Servicii care pot builds APK-uri:
- https://www.apptician.com/
- https://www.appsgeyser.com/
- Alte platforme similare

---

## 📋 Fișierul APK Final

După build, APK-ul va fi la:
```
C:\Users\udi1clj\Desktop\and_apk\app\build\outputs\apk\release\app-release.apk
```

**Dimensiune:** ~15-20 MB

---

## 📱 Transfer pe Telefon

După ce ai APK-ul:

### **Metoda 1: USB Direct**
```bash
adb install C:\Users\udi1clj\Desktop\and_apk\app\build\outputs\apk\release\app-release.apk
```

### **Metoda 2: Prin File Manager**
1. Conectează telefon cu USB
2. Copiază APK în Download folder
3. Deschide pe telefon → Install

### **Metoda 3: Cloud Upload**
1. Upload APK în Google Drive / OneDrive
2. Download pe telefon
3. Deschide → Install

---

## ✅ Check List

- [ ] Android Studio instalat SAU Gradle descărcat
- [ ] Proiect deschis în Android Studio / Terminal
- [ ] Build rulat fără erori
- [ ] APK generat cu dimensiune 15-20 MB
- [ ] APK transferat pe telefon
- [ ] APK instalat pe telefon
- [ ] Permisii acceptate (Camera, Microfon)
- [ ] "Start Listening" apăsat
- [ ] "Lumos" și "Nox" testate cu succes

---

## 🆘 Troubleshooting

### "SDK not found"
- Instalează Android Studio (include SDK)
- Setează ANDROID_SDK_ROOT

### "Gradle not found"
- Descarcă gradle-8.1-bin.zip manual
- Extrage și setează GRADLE_HOME

### "Build fails"
- Rulează: `gradle clean`
- Rebuil: `gradle assembleRelease`
- Check loguri pentru error specific

### "APK very large"
- Expected size: 15-20 MB
- OK dacă e în acest range

### "Won't install on phone"
- Verifică Android version (min 7.0)
- Try "Unknown sources" permission
- Sigur APK e release signed?

---

## 📞 Next Steps

1. Alege Opțiunea 1 (easiest) sau Opțiunea 2
2. Urmărește pașii
3. Build APK-ul
4. Transfer și instalează pe telefon
5. Test comenzi voice: "Lumos" / "Nox"

---

**Good luck! Spor la build!** 🚀

