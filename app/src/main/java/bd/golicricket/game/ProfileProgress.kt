package bd.golicricket.game

import android.content.Context

data class PlayerProgress(
    val totalXp: Int,
    val level: Int,
    val xpInLevel: Int,
    val progressFraction: Float
)

object ProfileProgress {
    const val XP_PER_LEVEL = 100
    private const val PREFS = "goli_player_profile"
    private const val KEY_XP = "total_xp"

    fun load(context: Context): PlayerProgress {
        val total = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getInt(KEY_XP, 0).coerceAtLeast(0)
        val level = total / XP_PER_LEVEL
        val intoLevel = total % XP_PER_LEVEL
        return PlayerProgress(total, level, intoLevel, intoLevel.toFloat() / XP_PER_LEVEL)
    }

    fun awardMatchXp(context: Context, earnedXp: Int): PlayerProgress {
        require(earnedXp >= 0) { "Match XP cannot be negative" }
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val updatedTotal = prefs.getInt(KEY_XP, 0).coerceAtLeast(0) + earnedXp
        prefs.edit().putInt(KEY_XP, updatedTotal).apply()
        return load(context)
    }
}
