package ca.towerpulse.match

/**
 * Visual-only shake intensity after a base hit.
 *
 * Does not move HUD hit-test origins — apply only to camera projection.
 */
object BaseHitShake {
    const val DEFAULT_MAGNITUDE = 6f
    const val DEFAULT_DURATION = 0.18f

    data class Pulse(val magnitude: Float, val durationSeconds: Float)

    fun onLeak(magnitude: Float = DEFAULT_MAGNITUDE, durationSeconds: Float = DEFAULT_DURATION): Pulse =
        Pulse(magnitude, durationSeconds)
}
