package ca.towerpulse.match

import ca.towerpulse.gameplay.grid.BuildSlot
import ca.towerpulse.gameplay.grid.BuildSlotGrid
import ca.towerpulse.gameplay.path.EnemyRoute
import ca.towerpulse.gameplay.path.Waypoint
import ca.towerpulse.pulse.path.GridCell

/**
 * Level-1 hero battlefield: left→right path with fixed build pads.
 */
object MatchBattlefield {
    val PATH_Y = 240f
    val BASE_X = 760f
    val SPAWN_X = 40f

    fun route(): EnemyRoute {
        val waypoints = listOf(
            Waypoint(SPAWN_X, PATH_Y),
            Waypoint(200f, PATH_Y),
            Waypoint(400f, PATH_Y - 40f),
            Waypoint(560f, PATH_Y + 20f),
            Waypoint(BASE_X, PATH_Y),
        )
        val cells = waypoints.mapIndexed { i, _ -> GridCell(i, 0) }
        return EnemyRoute(cells, waypoints)
    }

    fun slots(): BuildSlotGrid {
        val pads = listOf(
            BuildSlot("s1", 2, 1, 160f, 140f, 48f, 48f),
            BuildSlot("s2", 4, 1, 280f, 140f, 48f, 48f),
            BuildSlot("s3", 6, 1, 400f, 140f, 48f, 48f),
            BuildSlot("s4", 8, 1, 520f, 140f, 48f, 48f),
            BuildSlot("s5", 3, 3, 220f, 300f, 48f, 48f),
            BuildSlot("s6", 5, 3, 340f, 300f, 48f, 48f),
            BuildSlot("s7", 7, 3, 460f, 300f, 48f, 48f),
            BuildSlot("s8", 9, 3, 580f, 300f, 48f, 48f),
        )
        return BuildSlotGrid(pads)
    }
}
