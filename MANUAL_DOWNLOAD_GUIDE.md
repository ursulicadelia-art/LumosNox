# MANUAL DOWNLOAD LIST - ANDROID BUILD DEPENDENCIES

## WHAT YOU NEED TO DOWNLOAD

You need Gradle dependency cache folder with Android plugin pre-downloaded.

### OPTION 1: Download Maven Central Repository Artifacts (EASIEST)

Download these individual files from Maven Central:

#### Android Gradle Plugin (REQUIRED - 300 MB):
```
https://repo.maven.apache.org/maven2/com/android/tools/build/gradle/8.1.0/gradle-8.1.0.jar
```

Download to:
```
C:\Users\udi1clj\.gradle\caches\modules-2\files-2.1\com.android.tools.build\gradle\8.1.0\
```

#### Android Build Tools (REQUIRED - 500 MB+):
```
https://dl.google.com/android/repository/build-tools_r34-windows.zip
```

Extract to:
```
C:\Android\sdk\build-tools\34.0.0\
```

#### Android Platform SDK (REQUIRED - 300 MB):
```
https://dl.google.com/android/repository/android-34_r01.zip
```

Extract to:
```
C:\Android\sdk\platforms\android-34\
```

---

### OPTION 2: Gradle Dependency Download Script (RECOMMENDED)

On a computer WITH internet, run this PowerShell script:

```powershell
$gradleHome = "C:\gradle-8.1"
$gradleUserHome = "$env:USERPROFILE\.gradle"

# Set environment
$env:GRADLE_HOME = $gradleHome
$env:GRADLE_USER_HOME = $gradleUserHome
$env:Path += ";$gradleHome\bin"

# Download gradle dependencies
cd C:\temp
gradle dependencies --refresh-dependencies

# This will download everything to:
# C:\Users\YourName\.gradle\caches\

# Then ZIP this folder and transfer to your work computer:
# C:\Users\YourName\.gradle\ -> gradle-cache.zip
```

**Transfer the .gradle folder from home computer to:**
```
C:\Users\udi1clj\.gradle\
```

---

### OPTION 3: Pre-Built Gradle Wrapper (SIMPLEST BUT SLOWER)

Download full Gradle wrapper with pre-built cache:

This already has all dependencies pre-cached:
```
https://gradle.org/distributions/gradle-8.1-all.zip
```

(You likely already have this)

BUT also need Android SDK (see Option 1)

---

## STEP BY STEP (OPTION 2 - RECOMMENDED):

### On computer WITH internet:

1. **Install Gradle 8.1** (if not already)
   - Download: https://gradle.org/distributions/gradle-8.1-all.zip
   - Extract to: C:\gradle-8.1

2. **Create dummy Android project** (anywhere)
   ```
   mkdir C:\temp\dummy-android
   cd C:\temp\dummy-android
   
   # Create build.gradle
   cat > build.gradle <<'EOF'
   plugins {
       id 'com.android.application' version '8.1.0'
   }
   
   android {
       compileSdk 34
   }
   EOF
   
   # Download dependencies
   set GRADLE_HOME=C:\gradle-8.1
   set GRADLE_USER_HOME=C:\temp\gradle-cache
   gradle build
   
   # This will download ~1 GB to C:\temp\gradle-cache
   ```

3. **ZIP the cache**
   ```
   cd C:\temp
   Compress-Archive -Path gradle-cache -DestinationPath gradle-cache.zip
   # Creates: C:\temp\gradle-cache.zip (~800 MB compressed)
   ```

4. **Transfer to work computer**
   - Copy gradle-cache.zip to USB drive / Cloud drive
   - Transfer to: C:\Users\udi1clj\

5. **On work computer:**
   ```
   # Unzip
   cd C:\Users\udi1clj\
   Expand-Archive -Path gradle-cache.zip -DestinationPath .
   # Creates: C:\Users\udi1clj\.gradle\
   
   # Now build should work!
   cd C:\Users\udi1clj\Desktop\and_apk
   gradle assembleRelease
   ```

---

## WHAT GRADLE NEEDS:

When you run `gradle assembleRelease`, it looks for:

1. **Android Gradle Plugin** (com.android.application)
   - File: gradle-8.1.0.jar (~50 MB)
   - From: Maven Central Repository
   
2. **Android Build Tools** (aapt, dx, zipalign)
   - From: Google Android Repository
   - Size: ~500 MB
   
3. **Android Platform SDK** (android.jar, classes)
   - From: Google Android Repository
   - Size: ~300 MB

4. **Kotlin Compiler** (already in Gradle)
   - Already included in gradle-8.1
   
5. **Other dependencies** (Groovy, Guava, etc.)
   - Already in gradle-8.1

---

## EASIEST PATH:

1. Find someone with internet
2. Run the gradle build once on their computer (even with error, it downloads)
3. Copy their `C:\Users\username\.gradle` folder
4. Put in your computer: `C:\Users\udi1clj\.gradle\`
5. Done! Now your computer has cached deps

---

## SIZE ESTIMATES:

- Gradle 8.1 itself: 200 MB (you have this)
- .gradle cache folder: 1.5 GB compressed, 3-5 GB extracted
- Android SDK (optional): 1-2 GB extra

---

## WHAT TO DO:

**TL;DR:**
1. Download/copy `.gradle` cache folder (3-5 GB)
2. Put in: `C:\Users\udi1clj\.gradle\`
3. Run: `gradle assembleRelease`
4. Done!

If you don't have `.gradle` cache, build WILL FAIL because Gradle can't download dependencies.

---

**Pick a friend/colleague WITH internet, ask them to:**
1. Run: `gradle build` or `gradle wrapper` once
2. Copy folder: `C:\Users\username\.gradle\`
3. Send you zip

Then you unzip to your `.gradle` folder and build works! 🚀

