package com.freedomguard.app

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.widget.Toast

class AppBlockerService : AccessibilityService() {
    private val blockedPackages = setOf(
        "com.android.vending", // Google Play Store
        "com.android.chrome",  // Google Chrome
        "com.vivo.browser"     // Vivo Browser
    )

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event?.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED &&
            event?.eventType != AccessibilityEvent.TYPE_WINDOWS_CHANGED) return

        val packageName = event.packageName?.toString() ?: return
        if (packageName in blockedPackages) {
            performGlobalAction(GLOBAL_ACTION_HOME)
            Toast.makeText(this, "Blocked by Freedom Guard", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onInterrupt() = Unit
}
