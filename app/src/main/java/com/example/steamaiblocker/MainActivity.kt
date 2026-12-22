package com.example.steamaiblocker

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pad = (20 * resources.displayMetrics.density).toInt()
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(pad, pad, pad, pad)
            gravity = Gravity.CENTER_HORIZONTAL
        }
        layout.addView(TextView(this).apply {
            text = "Steam AI Blocker\n\nPrototype 0.1\n\nEnable the accessibility service below. The service only scans visible accessibility text and covers a screen when it detects a Steam AI disclosure."
            textSize = 18f
        })
        layout.addView(Button(this).apply {
            text = "Open Android Accessibility Settings"
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        })
        layout.addView(TextView(this).apply {
            text = "\nHow to test\n1. Enable Steam AI Blocker in Accessibility settings.\n2. Open the Steam app.\n3. Visit a store page that displays the ‘AI Generated Content Disclosure’ section.\n4. The app should cover the screen if that disclosure is exposed to Android accessibility.\n\nPrivacy: screen text is processed on-device. No network access or data collection is included."
            textSize = 14f
        })
        setContentView(layout)
    }
}