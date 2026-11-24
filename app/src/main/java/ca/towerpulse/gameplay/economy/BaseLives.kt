package ca.towerpulse.gameplay.economy

/**
 * Base hit points for the defense match.
 *
 * Reaching zero is a loss. Mutate only from the defense loop.
 *
 * @param startingLives initial lives (must be > 0)
 */
class BaseLives(
    startingLives: Int,
) {
    init {
        require(startingLives > 0) { "startingLives must be positive" }
    }

    /** Current remaining lives. */
    var remaining: Int = startingLives
        private set

    /** True when the base has no lives left. */
    val isDefeated: Boolean get() = remaining <= 0

    /**
     * Applies [amount] damage (default 1).
     *
     * @return lives remaining after the hit
     */
    fun hit(amount: Int = 1): Int {
        require(amount > 0) { "amount must be positive" }
        if (isDefeated) return 0
        remaining = (remaining - amount).coerceAtLeast(0)
        return remaining
    }

    /** Restores [amount] lives without exceeding [max]. */
    fun heal(amount: Int, max: Int = remaining + amount): Int {
        require(amount > 0) { "amount must be positive" }
        remaining = (remaining + amount).coerceAtMost(max)
        return remaining
    }
}
