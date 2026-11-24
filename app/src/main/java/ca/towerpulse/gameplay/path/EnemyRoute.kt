package ca.towerpulse.gameplay.path

import ca.towerpulse.pulse.path.AStar
import ca.towerpulse.pulse.path.BooleanGrid
import ca.towerpulse.pulse.path.GridCell
import ca.towerpulse.pulse.path.Manhattan
import ca.towerpulse.pulse.path.toWaypoints

/**
 * World-space waypoint along an enemy path.
 *
 * @property x playfield X
 * @property y playfield Y
 */
data class Waypoint(
    val x: Float,
    val y: Float,
)

/**
 * Grid path plus world waypoints for enemy marching.
 *
 * @property cells A* cells from spawn to base (inclusive)
 * @property waypoints cell centers in playfield units
 */
data class EnemyRoute(
    val cells: List<GridCell>,
    val waypoints: List<Waypoint>,
) {
    /** True when A* found a usable path. */
    val isValid: Boolean get() = cells.isNotEmpty() && waypoints.size == cells.size
}

/**
 * Builds an [EnemyRoute] with Pulse [AStar] on a [BooleanGrid] walk map.
 *
 * @param walkable true = enemy may step
 * @param tileWidth cell width in playfield units
 * @param tileHeight cell height in playfield units
 * @param originX world X of column 0
 * @param originY world Y of row 0
 * @param allowDiagonal when true, A* may cut corners
 */
class EnemyRouteBuilder(
    private val walkable: BooleanGrid,
    private val tileWidth: Float,
    private val tileHeight: Float,
    private val originX: Float = 0f,
    private val originY: Float = 0f,
    private val allowDiagonal: Boolean = false,
) {
    /**
     * Finds a route from [start] to [goal].
     *
     * @return empty [EnemyRoute] when no path exists
     */
    fun build(start: GridCell, goal: GridCell): EnemyRoute {
        val cells = AStar(walkable, Manhattan, allowDiagonal).find(start, goal)
        if (cells.isEmpty()) return EnemyRoute(emptyList(), emptyList())
        val points = cells.toWaypoints(tileWidth, tileHeight, originX, originY).map { (x, y) ->
            Waypoint(x, y)
        }
        return EnemyRoute(cells, points)
    }
}
