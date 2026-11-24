package ca.towerpulse.gameplay.meta

/** ★ rating from lives remaining and waves cleared. */
object StarRating {
    fun rate(livesRemaining: Int, startingLives: Int, wavesCleared: Int, totalWaves: Int): Int {
        if (wavesCleared < totalWaves || livesRemaining <= 0) return 0
        val lifeRatio = livesRemaining.toFloat() / startingLives.toFloat()
        return when {
            lifeRatio >= 0.8f -> 3
            lifeRatio >= 0.45f -> 2
            else -> 1
        }
    }
}
