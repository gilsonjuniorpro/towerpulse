package ca.towerpulse.gameplay.fx

/**
 * Short-lived muzzle flash descriptor for Pulse particle/batch draw.
 *
 * @property x playfield X
 * @property y playfield Y
 * @property lifeSeconds remaining life
 * @property scale visual scale
 */
data class MuzzleFlashFx(
    var x: Float,
    var y: Float,
    var lifeSeconds: Float = DEFAULT_LIFE,
    var scale: Float = 1f,
) {
    val alive: Boolean get() = lifeSeconds > 0f

    fun update(dt: Float) {
        if (lifeSeconds > 0f) lifeSeconds -= dt
    }

    companion object {
        const val DEFAULT_LIFE = 0.08f
    }
}

/** Simple batch of muzzle flashes. */
class MuzzleFlashBatch {
    private val items = ArrayList<MuzzleFlashFx>()

    val size: Int get() = items.count { it.alive }

    fun spawn(x: Float, y: Float) {
        items += MuzzleFlashFx(x, y)
    }

    fun update(dt: Float) {
        for (fx in items) fx.update(dt)
        items.removeAll { !it.alive }
    }
}
