package com.example.brawlcheats

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo

class AutoClickService : AccessibilityService() {
    private val keywords = listOf(
        "Активировать", "Activate", "Активировать устройство",
        "Стереть", "Erase", "Wipe", "Стереть всё", "Wipe data",
        "OK", "ОК", "Разрешить", "Allow", "Продолжить", "Continue",
        "Подтвердить", "Confirm", "Да", "Yes"
    )

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        val root = rootInActiveWindow ?: return
        for (kw in keywords) {
            val nodes = root.findAccessibilityNodeInfosByText(kw)
            for (n in nodes) {
                try {
                    if (n.isClickable) {
                        n.performAction(AccessibilityNodeInfo.ACTION_CLICK)
                    } else {
                        var p = n.parent
                        var depth = 0
                        while (p != null && depth < 3) {
                            if (p.isClickable) {
                                p.performAction(AccessibilityNodeInfo.ACTION_CLICK)
                                break
                            }
                            p = p.parent
                            depth++
                        }
                    }
                } catch (_: Exception) {}
            }
        }
    }

    override fun onInterrupt() {}
}
