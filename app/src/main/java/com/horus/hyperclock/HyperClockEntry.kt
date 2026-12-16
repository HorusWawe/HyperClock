package com.horus.hyperclock

import io.github.libxposed.api.XposedModule
import io.github.libxposed.api.XposedModuleInterface

/**
 * Safe API-102 entry point.
 *
 * This first build intentionally does not hook SystemUI yet. The exact HiOS
 * Keyguard clock host and view hierarchy must be identified from the firmware
 * before installing any hooks.
 */
class HyperClockEntry : XposedModule() {
    override fun onModuleLoaded(param: XposedModuleInterface.ModuleLoadedParam) {
        log(4, "HyperClock", "Loaded in process: ${param.processName}")
    }

    override fun onPackageReady(param: XposedModuleInterface.PackageReadyParam) {
        if (param.packageName != "com.android.systemui") {
            detach()
            return
        }
        log(4, "HyperClock", "SystemUI classloader ready; no hooks installed in preview build")
    }
}
