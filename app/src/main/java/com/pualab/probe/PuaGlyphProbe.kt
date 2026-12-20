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

    fun probeCodePoint(codePoint: Int): Pair<Boolean, Float> {
        val paint = Paint().apply {
            isAntiAlias = true
            textSize = 48f
        }
        val text = String(Character.toChars(codePoint))
        return paint.hasGlyph(text) to paint.measureText(text)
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
                val (supported, width) = probeCodePoint(cp)
                val glyph = String(Character.toChars(cp))
                val wFormatted = String.format(java.util.Locale.US, "%.1f", width)
                "$target -> hasGlyph=$supported | w=$wFormatted | [$glyph]"
            }
        }
    }
}
