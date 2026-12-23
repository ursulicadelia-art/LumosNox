#!/bin/bash
# Build script for Lumos/Nox Android App

echo "🔨 Building Lumos/Nox Android App..."
echo ""

# Check if gradlew exists
if [ ! -f "./gradlew.bat" ]; then
    echo "❌ Error: gradlew.bat not found!"
    echo "Please run from project root: C:\Users\udi1clj\Desktop\and_apk"
    exit 1
fi

# Check Java
echo "🔍 Checking Java..."
if ! command -v java &> /dev/null; then
    echo "❌ Error: Java not found! Install Java 11+"
    exit 1
fi
java -version

echo ""
echo "🧹 Cleaning build cache..."
./gradlew.bat clean

echo ""
echo "🏗️  Building Release APK..."
./gradlew.bat assembleRelease

if [ $? -eq 0 ]; then
    echo ""
    echo "✅ BUILD SUCCESSFUL!"
    echo ""
    echo "📱 APK Location:"
    echo "   app/build/outputs/apk/release/app-release.apk"
    echo ""
    echo "📊 APK Info:"
    if [ -f "app/build/outputs/apk/release/app-release.apk" ]; then
        ls -lh app/build/outputs/apk/release/app-release.apk
    fi
    echo ""
    echo "🚀 Next Steps:"
    echo "   1. Transfer APK to phone"
    echo "   2. Click to install"
    echo "   3. Launch and test"
else
    echo ""
    echo "❌ BUILD FAILED!"
    echo "   Check error messages above"
    echo "   Try: ./gradlew.bat clean"
    exit 1
fi
