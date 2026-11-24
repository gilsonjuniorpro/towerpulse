package ca.towerpulse.gameplay.enemy

import ca.towerpulse.gameplay.path.EnemyRoute
import ca.towerpulse.gameplay.path.Waypoint
import kotlin.math.hypot

/**
 * Moves an enemy along [route] waypoints at [speed] units per second.
 *
 * @param route A* world path
 * @param speed playfield units / second
 */
class PathFollower(
    private val route: EnemyRoute,
    var speed: Float,
) {
    private var segment = 0
    private var x: Float = route.waypoints.firstOrNull()?.x ?: 0f
    private var y: Float = route.waypoints.firstOrNull()?.y ?: 0f

    /** Current X. */
    val posX: Float get() = x

    /** Current Y. */
    val posY: Float get() = y

    /** True after the last waypoint is reached. */
    var reachedEnd: Boolean = route.waypoints.size <= 1
        private set

    /** Progress index into [EnemyRoute.waypoints]. */
    val waypointIndex: Int get() = segment.coerceAtMost(route.waypoints.lastIndex.coerceAtLeast(0))

    /**
     * Advances along the path.
     *
     * @param deltaSeconds simulation dt
     */
    fun update(deltaSeconds: Float) {
        if (reachedEnd || route.waypoints.size < 2) {
            reachedEnd = true
            return
        }
        var remaining = speed * deltaSeconds
        while (remaining > 0f && segment < route.waypoints.lastIndex) {
            val target = route.waypoints[segment + 1]
            val dx = target.x - x
            val dy = target.y - y
            val dist = hypot(dx, dy)
            if (dist <= remaining || dist == 0f) {
                x = target.x
                y = target.y
                remaining -= dist
                segment += 1
            } else {
                val t = remaining / dist
                x += dx * t
                y += dy * t
                remaining = 0f
            }
        }
        if (segment >= route.waypoints.lastIndex) reachedEnd = true
    }
}
