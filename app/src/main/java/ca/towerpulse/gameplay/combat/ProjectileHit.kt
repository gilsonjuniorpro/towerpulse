package ca.towerpulse.gameplay.combat

import kotlin.math.hypot

/** Circle vs circle hit test for projectiles and enemies. */
object ProjectileHit {
    fun overlaps(
        ax: Float, ay: Float, ar: Float,
        bx: Float, by: Float, br: Float,
    ): Boolean = hypot(ax - bx, ay - by) <= (ar + br)
}
