package ca.towerpulse.gameplay.fx

/**
 * One-shot upgrade ring expand (0..1 progress).
 */
class UpgradePulseMotion(
    private val durationSeconds: Float = 0.35f,
) {
    private var elapsed = 0f
    var active: Boolean = false
        private set

    /** 0 at start, 1 when finished. */
    val progress: Float
        get() = if (!active) 0f else (elapsed / durationSeconds).coerceIn(0f, 1f)

    fun start() {
        active = true
        elapsed = 0f
    }

    fun update(dt: Float) {
        if (!active) return
        elapsed += dt
        if (elapsed >= durationSeconds) active = false
    }
}
