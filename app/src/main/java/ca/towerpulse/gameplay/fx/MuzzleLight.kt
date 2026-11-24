package ca.towerpulse.gameplay.fx

/**
 * Point-light accent descriptor for muzzle / ultimate (fed to Pulse PointLight later).
 */
data class MuzzleLight(
    var x: Float,
    var y: Float,
    var radius: Float = DEFAULT_RADIUS,
    var intensity: Float = DEFAULT_INTENSITY,
    var lifeSeconds: Float = DEFAULT_LIFE,
) {
    val alive: Boolean get() = lifeSeconds > 0f
    fun update(dt: Float) {
        if (lifeSeconds <= 0f) return
        lifeSeconds -= dt
        intensity = (intensity * 0.85f).coerceAtLeast(0f)
    }
    companion object {
        const val DEFAULT_RADIUS = 48f
        const val DEFAULT_INTENSITY = 1f
        const val DEFAULT_LIFE = 0.1f
    }
}
