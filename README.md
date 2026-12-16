# HyperClock

HyperClock is an Android application and LSPosed module for a layered lock-screen clock inspired by the supplied reference: oversized stacked hour/minute digits, lavender typography, vertical date capsule and foreground wallpaper subject.

## Target
- TECNO KL5n / HiOS
- Android 14 (API 34), ARM64
- LSPosed 2.2.2, libxposed API 102

## Current milestone
The app contains a visual preview and a safe LSPosed entry scaffold scoped to `com.android.systemui`. It does not yet replace the real HiOS lock-screen clock. The exact SystemUI implementation must be inspected before adding hooks.

## Build
GitHub Actions builds an installable APK. Download the `HyperClock APK` artifact from Actions, or the APK attached to a tagged GitHub Release.
