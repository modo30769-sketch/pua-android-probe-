package com.pualab.probe

import android.content.Context
import android.graphics.Paint

object PuaGlyphProbe {
    fun loadTargets(context: Context): List<String> {
        return context.assets.open("glyph_targets.txt").bufferedReader().use { reader ->
            reader.readLines()
                .map { it.trim() }
                .filter { it.isNotEmpty() && !it.startsWith("#") }
        }
    }

    fun probeCodePoint(codePoint: Int): Boolean {
        val paint = Paint()
        val text = String(Character.toChars(codePoint))
        return paint.hasGlyph(text)
    }

    fun parseTarget(target: String): Int? {
        val cleaned = target.removePrefix("U+").removePrefix("u+")
        return cleaned.toIntOrNull(16)
    }

    fun runProbe(context: Context): List<String> {
        return loadTargets(context).map { target ->
            val cp = parseTarget(target)
            if (cp == null) {
                "$target -> INVALID"
            } else {
                val supported = probeCodePoint(cp)
                "$target -> hasGlyph=$supported"
            }
        }
    }
}
