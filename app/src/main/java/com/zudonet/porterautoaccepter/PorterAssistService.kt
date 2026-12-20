package com.zudonet.porterautoaccepter

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

/**
 * Accessibility observer scaffold, limited to Porter Driver.
 * This version does not extract customer information or click Accept.
 * Validate Porter's terms and supported integration options before adding automation.
 */
class PorterAssistService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event?.packageName?.toString() != "com.theporter.android.driverapp") return
        // Future permitted implementation: detect an order card and notify the driver.
    }
    override fun onInterrupt() = Unit
}
