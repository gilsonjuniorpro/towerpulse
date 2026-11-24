package ca.towerpulse.gameplay.fx

/** Impact spark at projectile hit. */
data class ImpactSparkFx(
    var x: Float,
    var y: Float,
    var lifeSeconds: Float = DEFAULT_LIFE,
) {
    val alive: Boolean get() = lifeSeconds > 0f
    fun update(dt: Float) { if (lifeSeconds > 0f) lifeSeconds -= dt }
    companion object { const val DEFAULT_LIFE = 0.12f }
}

class ImpactSparkBatch {
    private val items = ArrayList<ImpactSparkFx>()
    val size: Int get() = items.count { it.alive }
    fun spawn(x: Float, y: Float) { items += ImpactSparkFx(x, y) }
    fun update(dt: Float) {
        for (fx in items) fx.update(dt)
        items.removeAll { !it.alive }
    }
}
