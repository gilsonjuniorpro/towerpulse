package ca.towerpulse.gameplay.tower

import ca.towerpulse.pulse.pool.Pool
import ca.towerpulse.pulse.pool.Poolable

/** Flying shot recycled through Pulse [Pool]. */
class Projectile : Poolable {
    var x: Float = 0f
    var y: Float = 0f
    var vx: Float = 0f
    var vy: Float = 0f
    var damage: Float = 0f
    var alive: Boolean = false
    var targetId: String? = null

    fun launch(x: Float, y: Float, vx: Float, vy: Float, damage: Float, targetId: String?) {
        this.x = x
        this.y = y
        this.vx = vx
        this.vy = vy
        this.damage = damage
        this.targetId = targetId
        alive = true
    }

    override fun reset() {
        x = 0f; y = 0f; vx = 0f; vy = 0f; damage = 0f; alive = false; targetId = null
    }

    companion object {
        fun pool(): Pool<Projectile> = Pool(factory = { Projectile() })
    }
}
