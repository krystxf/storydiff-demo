#!/usr/bin/env bash
# On the emulator runner: pin, then say what the status bar is doing.
cd storydiff/packages/cli/src || exit 1
node --disable-warning=ExperimentalWarning pin.ts; code=$?
echo "RESULT api=$(adb shell getprop ro.build.version.sdk) exit=$code"
out=$GITHUB_WORKSPACE/out; mkdir -p "$out"
adb logcat -d > "$out/logcat.txt"
timeout 30 adb shell dumpsys activity processes com.android.systemui > "$out/processes.txt" 2>&1
timeout 30 adb shell dumpsys window windows > "$out/windows.txt" 2>&1
timeout 30 adb shell dumpsys activity service com.android.systemui/.SystemUIService DemoModeController > "$out/demo.txt" 2>&1
timeout 30 adb shell ps -A > "$out/ps.txt" 2>&1
grep -E "Not Responding|Application Error|mCurrentFocus" "$out/windows.txt"; head -20 "$out/demo.txt"; grep systemui "$out/ps.txt"
exit $code
