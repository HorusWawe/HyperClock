# HyperClock

Native LSPosed module for the TECNO KL5n / HiOS lock screen.

## Design target

Implement the supplied reference directly in the real HiOS Keyguard/SystemUI:
- very large, heavy stacked time digits, centered on screen (hours above minutes);
- lavender typography;
- compact vertical date on the right;
- retain the phone's existing wallpaper, real status bar, notifications and unlock flow;
- no fake wallpaper, no mock lock-screen screen, no decorative instructional labels.

## Device target

- TECNO KL5n
- Android 14 / API 34
- LSPosed 2.2.2 / libxposed API 102
- module scope: `com.android.systemui`

## Current status

The mock Compose preview has been removed. This APK is currently only the LSPosed module scaffold; it does **not** yet replace the real lock-screen clock.

The exact HiOS SystemUI implementation must be inspected before adding device-specific hooks. Export `com.android.systemui` from the target phone and provide the APK (plus any split APKs if `pm path` returns multiple paths). Then inspect the Keyguard clock host, layout and wallpaper depth/effect support and implement the real clock in SystemUI.

## Build

GitHub Actions builds an installable module APK. It is not a Magisk ZIP.
