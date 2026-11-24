package ca.towerpulse.match

/**
 * Deterministic seed for fixture matches and instrumented tests.
 */
data class MatchSeed(
    val value: Long,
) {
    companion object {
        val FIXTURE = MatchSeed(42L)
    }
}
