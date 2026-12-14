#!/usr/bin/env bash
# Run after `npx cap add android` and before `npx cap sync android`.
set -euo pipefail

JAVA_DIR=android/app/src/main/java/com/gba/pink
MANIFEST=android/app/src/main/AndroidManifest.xml

cp native/MainActivity.java "$JAVA_DIR/MainActivity.java"

grep -q "android.permission.VIBRATE" "$MANIFEST" || \
  sed -i 's#<uses-permission android:name="android.permission.INTERNET" />#&\n    <uses-permission android:name="android.permission.VIBRATE" />#' "$MANIFEST"

grep -q "screenOrientation" "$MANIFEST" || \
  sed -i 's#android:name=".MainActivity"#& android:screenOrientation="portrait"#' "$MANIFEST"

echo "Android project patched."
