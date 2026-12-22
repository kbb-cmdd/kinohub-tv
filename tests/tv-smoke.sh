#!/usr/bin/env bash
set -euo pipefail
pkg=tv.kinohub.app
test "$(adb shell getprop ro.build.version.sdk | tr -d '\r')" = 34
adb shell pm list features | grep -F android.software.leanback
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb shell svc wifi disable
adb shell svc data disable
trap 'adb shell svc wifi enable; adb shell svc data enable' EXIT
adb shell am start -W -n "$pkg/.MainActivity"
expect_text() {
    local label="$1"
    for attempt in {1..10}; do
        adb shell uiautomator dump /sdcard/window.xml >/dev/null
        if adb shell cat /sdcard/window.xml | grep -F "text=\"$label\"" >/dev/null; then return 0; fi
        sleep 1
    done
    echo "Missing TV text: $label" >&2
    return 1
}
expect_text 'About'
adb shell input keyevent KEYCODE_DPAD_CENTER
expect_text 'Version 0.1.0 · Android TV'
adb shell input keyevent KEYCODE_BACK
expect_text 'About'
