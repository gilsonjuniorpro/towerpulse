package ca.towerpulse.gameplay.wave

/**
 * Campaign match victory: all waves cleared with lives remaining.
 */
object MatchVictory {
    fun isVictory(
        wavesCleared: Int,
        totalWaves: Int,
        livesRemaining: Int,
        enemiesAlive: Int,
    ): Boolean =
        totalWaves > 0 &&
            wavesCleared >= totalWaves &&
            livesRemaining > 0 &&
            enemiesAlive <= 0
}
