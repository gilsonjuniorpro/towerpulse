package ca.towerpulse.match

/**
 * Immutable HUD values read by overlay chrome / Compose.
 *
 * Built on the GL thread; Compose only observes copies.
 */
data class HudSnapshot(
    val gold: Int,
    val lives: Int,
    val waveIndex: Int,
    val waveCount: Int,
    val speed: Float,
    val paused: Boolean,
)
