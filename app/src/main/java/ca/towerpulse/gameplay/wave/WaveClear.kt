package ca.towerpulse.gameplay.wave

/**
 * Pure wave-clear rule: queue exhausted and no living enemies.
 */
object WaveClear {
    fun isCleared(schedulerExhausted: Boolean, enemiesAlive: Int): Boolean =
        schedulerExhausted && enemiesAlive <= 0
}
