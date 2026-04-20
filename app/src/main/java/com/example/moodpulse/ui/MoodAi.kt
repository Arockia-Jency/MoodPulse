package com.example.moodpulse.ui

import androidx.compose.ui.graphics.Color
import kotlin.random.Random

data class MoodPalette(
    val label: String,
    val c1: Color,
    val c2: Color,
    val c3: Color,
    val c4: Color,
    val accent: Color,
    val onAccent: Color,
    val onTopText: Color,
)

/**
 * Offline “AI” for learning:
 * - Step 1: classify vibe using simple keyword rules (deterministic, fast, debuggable).
 * - Step 2: pick a palette for that vibe (with slight randomness for variety).
 *
 * Later you can replace `classifyVibe()` with:
 * - an on-device model (TensorFlow Lite / MediaPipe), or
 * - a server/API call (returning a label + hex colors).
 */
fun inferMoodPalette(userText: String): MoodPalette {
    val vibe = classifyVibe(userText)
    return paletteFor(vibe)
}

private enum class Vibe {
    CALM,
    HAPPY,
    SAD,
    ANXIOUS,
    ANGRY,
    TIRED,
    FOCUSED,
    ROMANTIC,
    CONFIDENT,
}

private fun classifyVibe(text: String): Vibe {
    val t = text.lowercase()

    fun hasAny(vararg words: String): Boolean = words.any { w -> t.contains(w) }

    return when {
        hasAny("panic", "panicky", "anxious", "anxiety", "nervous", "overwhelmed", "stressed", "stress") -> Vibe.ANXIOUS
        hasAny("angry", "mad", "furious", "rage", "annoyed", "irritated") -> Vibe.ANGRY
        hasAny("sad", "down", "depressed", "lonely", "heartbroken", "grief", "cry") -> Vibe.SAD
        hasAny("tired", "sleepy", "exhausted", "burnt", "burned out", "drained") -> Vibe.TIRED
        hasAny("focus", "focused", "productive", "study", "studying", "flow", "locked in") -> Vibe.FOCUSED
        hasAny("love", "romantic", "crush", "warm", "soft") -> Vibe.ROMANTIC
        hasAny("confident", "strong", "powerful", "ready", "bold") -> Vibe.CONFIDENT
        hasAny("happy", "excited", "joy", "grateful", "awesome", "great", "hype", "hyped") -> Vibe.HAPPY
        else -> Vibe.CALM
    }
}

private fun paletteFor(vibe: Vibe): MoodPalette {
    val r = Random(vibe.ordinal + 17) // stable per vibe

    fun pick(colors: List<Color>) = colors[r.nextInt(colors.size)]

    return when (vibe) {
        Vibe.CALM -> MoodPalette(
            label = "Calm",
            c1 = Color(0xFF071A2B),
            c2 = Color(0xFF0B3A53),
            c3 = Color(0xFF0D6E6E),
            c4 = Color(0xFF2FA4FF),
            accent = Color(0xFF8AE2FF),
            onAccent = Color(0xFF00131A),
            onTopText = Color(0xFFF1FBFF),
        )
        Vibe.HAPPY -> MoodPalette(
            label = "Happy",
            c1 = Color(0xFF24104A),
            c2 = Color(0xFF7E3FF2),
            c3 = Color(0xFFFFC857),
            c4 = Color(0xFFFF6B6B),
            accent = pick(
                listOf(
                    Color(0xFFFFC857),
                    Color(0xFF7E3FF2),
                    Color(0xFFFF6B6B),
                )
            ),
            onAccent = Color(0xFF1A0B2E),
            onTopText = Color(0xFFFFF7E6),
        )
        Vibe.SAD -> MoodPalette(
            label = "Sad",
            c1 = Color(0xFF050B17),
            c2 = Color(0xFF14213D),
            c3 = Color(0xFF2A4B7C),
            c4 = Color(0xFF3A86FF),
            accent = Color(0xFF7EA6FF),
            onAccent = Color(0xFF0A1020),
            onTopText = Color(0xFFEAF1FF),
        )
        Vibe.ANXIOUS -> MoodPalette(
            label = "Anxious",
            c1 = Color(0xFF12071F),
            c2 = Color(0xFF3A0CA3),
            c3 = Color(0xFF7209B7),
            c4 = Color(0xFFF72585),
            accent = Color(0xFFFF4D9D),
            onAccent = Color(0xFF190019),
            onTopText = Color(0xFFFFEEFA),
        )
        Vibe.ANGRY -> MoodPalette(
            label = "Angry",
            c1 = Color(0xFF120A0A),
            c2 = Color(0xFF3A0F0F),
            c3 = Color(0xFFB00020),
            c4 = Color(0xFFFF5A5F),
            accent = Color(0xFFFF5A5F),
            onAccent = Color(0xFF220007),
            onTopText = Color(0xFFFFF0F1),
        )
        Vibe.TIRED -> MoodPalette(
            label = "Tired",
            c1 = Color(0xFF0B0E1A),
            c2 = Color(0xFF1A1B2E),
            c3 = Color(0xFF3C3D5C),
            c4 = Color(0xFF8D99AE),
            accent = Color(0xFFBFC8D6),
            onAccent = Color(0xFF0B0E1A),
            onTopText = Color(0xFFF3F6FF),
        )
        Vibe.FOCUSED -> MoodPalette(
            label = "Focused",
            c1 = Color(0xFF051923),
            c2 = Color(0xFF003554),
            c3 = Color(0xFF006494),
            c4 = Color(0xFF00A6FB),
            accent = Color(0xFF00D1FF),
            onAccent = Color(0xFF00222F),
            onTopText = Color(0xFFEAF9FF),
        )
        Vibe.ROMANTIC -> MoodPalette(
            label = "Romantic",
            c1 = Color(0xFF2B0A1F),
            c2 = Color(0xFF6D214F),
            c3 = Color(0xFFC44569),
            c4 = Color(0xFFFFC1D6),
            accent = Color(0xFFFF7AAE),
            onAccent = Color(0xFF2B0A1F),
            onTopText = Color(0xFFFFF0F6),
        )
        Vibe.CONFIDENT -> MoodPalette(
            label = "Confident",
            c1 = Color(0xFF061A1A),
            c2 = Color(0xFF0B3D2E),
            c3 = Color(0xFF2D6A4F),
            c4 = Color(0xFFB7E4C7),
            accent = Color(0xFF3DDC97),
            onAccent = Color(0xFF002018),
            onTopText = Color(0xFFF1FFF9),
        )
    }
}

