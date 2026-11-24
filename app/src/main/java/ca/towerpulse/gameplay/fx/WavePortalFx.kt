package ca.towerpulse.gameplay.fx

/** Wave spawn portal life cycle. */
class WavePortalFx(var lifeSeconds: Float = 0.4f) {
    val alive: Boolean get() = lifeSeconds > 0f
    fun update(dt: Float) { if (lifeSeconds > 0f) lifeSeconds -= dt }
}
