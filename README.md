# KinoHub TV
Android TV legal media aggregator. PR01 is a navigation shell, not a streaming application.
Requires JDK 17, Android SDK 35 and Gradle 8.9.
Run: gradle lintDebug testDebugUnitTest assembleDebug
Install debug APK: adb install -r app/build/outputs/apk/debug/app-debug.apk
Check TV launcher, D-pad focus, and section selection. No API keys required.
See docs/ARCHITECTURE.md and docs/SOURCES.md.
