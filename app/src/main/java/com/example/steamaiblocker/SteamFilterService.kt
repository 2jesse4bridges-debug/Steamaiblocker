package com.example.steamaiblocker

import android.accessibilityservice.AccessibilityService
import android.graphics.Color
import android.graphics.PixelFormat
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import android.widget.TextView
import java.util.Locale

class SteamFilterService : AccessibilityService() {
    private var blockerView: View? = null
    private var lastShown = false

    private val disclosureMarkers = listOf(
        "ai generated content disclosure",
        "ai-generated content disclosure",
        "disclosure of ai generated content",
        "disclosure of ai-generated content"
    )

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        val root = rootInActiveWindow ?: return
        val packageName = root.packageName?.toString() ?: return
        if (packageName != "com.valvesoftware.android.steam.community") {
            hideBlocker()
            return
        }
        val text = StringBuilder()
        collectText(root, text, 0)
        val haystack = text.toString().lowercase(Locale.ROOT)
        val detected = disclosureMarkers.any { haystack.contains(it) }
        if (detected) showBlocker() else hideBlocker()
    }

    private fun collectText(node: AccessibilityNodeInfo?, out: StringBuilder, depth: Int) {
        if (node == null || depth > 45 || out.length > 120_000) return
        node.text?.let { out.append(it).append('\n') }
        node.contentDescription?.let { out.append(it).append('\n') }
        for (i in 0 until node.childCount) collectText(node.getChild(i), out, depth + 1)
    }

    private fun showBlocker() {
        if (lastShown) return
        val wm = getSystemService(WINDOW_SERVICE) as WindowManager
        val panel = TextView(this).apply {
            text = "BLOCKED\n\nThis Steam game displays an AI-generated content disclosure.\n\nSteam AI Blocker"
            textSize = 21f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setBackgroundColor(Color.BLACK)
            isClickable = true
            isFocusable = true
        }
        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
            WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        )
        try {
            wm.addView(panel, params)
            blockerView = panel
            lastShown = true
        } catch (_: Exception) { }
    }

    private fun hideBlocker() {
        val view = blockerView ?: run { lastShown = false; return }
        try { (getSystemService(WINDOW_SERVICE) as WindowManager).removeView(view) } catch (_: Exception) { }
        blockerView = null
        lastShown = false
    }

    override fun onInterrupt() { hideBlocker() }
    override fun onDestroy() { hideBlocker(); super.onDestroy() }
}