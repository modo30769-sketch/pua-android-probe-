package com.pualab.probe

import android.app.Activity
import android.os.Bundle
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val results = try {
            PuaGlyphProbe.runProbe(this)
        } catch (e: Exception) {
            listOf("ERROR -> ${e.message}")
        }

        val textView = TextView(this).apply {
            text = results.joinToString("\n")
            textSize = 18f
            setPadding(48, 48, 48, 48)
        }

        setContentView(ScrollView(this).apply {
            addView(textView)
        })
    }
}
