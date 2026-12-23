# 🚀 BUILD APK WITH GITHUB + CODEMAGIC (5 STEPS)

Your GitHub: **ursulicadelia-art**

---

## STEP 1: Create Empty Repository on GitHub

1. Go to: https://github.com/new
2. Repository name: `lumos-nox`
3. Description: `Voice-controlled flashlight app`
4. Public (Codemagic needs this for FREE plan)
5. Click "Create repository"

You'll get a page with:
```
https://github.com/ursulicadelia-art/lumos-nox
```

---

## STEP 2: Push Project to GitHub

PowerShell:

```powershell
cd "C:\Users\udi1clj\Desktop\and_apk"

# Initialize git
git init
git add .
git commit -m "Initial commit: Lumos/Nox Android app"
git branch -M main

# Add remote
git remote add origin https://github.com/ursulicadelia-art/lumos-nox.git

# Push
git push -u origin main
```

**When asked for password:**
- Username: `ursulicadelia-art`
- Password: Your GitHub personal access token (see below)

---

## GET GITHUB PERSONAL ACCESS TOKEN (For first push)

1. Go to: https://github.com/settings/tokens/new
2. Token name: `git-push`
3. Expiration: 90 days (or more)
4. Scopes: Select `repo` (Full control of private repositories)
5. Click "Generate token"
6. Copy token (you won't see it again!)

Use this token as password when git asks.

---

## STEP 3: Verify on GitHub

Go to: https://github.com/ursulicadelia-art/lumos-nox

Should see all your files! ✅

---

## STEP 4: Connect to Codemagic

1. Go to: https://codemagic.io
2. Sign in with GitHub account
3. Click "Add app"
4. Select: `lumos-nox`
5. Click "Start building"

Codemagic will read `codemagic.yaml` and start build! ✅

---

## STEP 5: Wait & Download APK

Build takes ~10-15 minutes (first time)

After "BUILD SUCCESSFUL":
1. Click "Artifacts" tab
2. Download: `lumos-nox-release.apk`
3. Transfer to phone
4. Install
5. Done! 🎉

---

## 📱 ON YOUR PHONE

1. Tap APK → Install
2. Grant permissions
3. Click "Start Listening"
4. Say "LUMOS" → ⚡ Flashlight ON
5. Say "NOX" → ⚫ Flashlight OFF
6. Lock screen → Works in background!

---

## 🎁 WHAT HAPPENS NEXT TIME

Every time you:
```
git push
```

GitHub automatically triggers Codemagic build! 🤖

APK ready in 10 minutes without you doing anything!

---

## ❌ IF SOMETHING FAILS

**Codemagic build fails?**
- Check `codemagic.yaml` syntax
- Check all files pushed to GitHub
- Try building again

**Git push fails?**
- Use personal access token (not password)
- Token must have `repo` scope
- Check you're in correct folder

**Codemagic can't find code?**
- Verify at: https://github.com/ursulicadelia-art/lumos-nox
- Files should be visible

---

## TOTAL TIME

- 5 min: Create GitHub repo
- 5 min: Push code
- 15 min: Codemagic build
- 1 min: Download APK

**TOTAL: ~25 minutes** ⏱️

---

## QUICK COPY-PASTE COMMANDS

```powershell
# Full setup
cd "C:\Users\udi1clj\Desktop\and_apk"
git init
git add .
git commit -m "Initial commit: Lumos/Nox Android app"
git branch -M main
git remote add origin https://github.com/ursulicadelia-art/lumos-nox.git
git push -u origin main
```

Then go to Codemagic → Add app → Select `lumos-nox` → Build!

---

**THAT'S IT! You got this!** 🚀💜
