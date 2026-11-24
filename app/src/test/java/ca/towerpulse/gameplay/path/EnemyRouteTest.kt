package ca.towerpulse.gameplay.path

import ca.towerpulse.pulse.path.AStar
import ca.towerpulse.pulse.path.BooleanGrid
import ca.towerpulse.pulse.path.GridCell
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AStarOpenGridTest {
    @Test
    fun openGrid_reachesGoalInManhattanSteps() {
        val path = AStar(BooleanGrid.open(5, 5)).find(GridCell(0, 0), GridCell(4, 0))
        assertEquals(5, path.size)
        assertEquals(GridCell(0, 0), path.first())
        assertEquals(GridCell(4, 0), path.last())
    }
}

class AStarBlockedAlternateTest {
    @Test
    fun blockedCorridor_takesAlternateLane() {
        // Wall blocks the top row between start and goal; path must go via row 1.
        val blocked = setOf(GridCell(1, 0), GridCell(2, 0), GridCell(3, 0))
        val path = AStar(BooleanGrid.open(5, 2, blocked)).find(GridCell(0, 0), GridCell(4, 0))
        assertTrue(path.isNotEmpty())
        assertFalse(path.any { it in blocked })
        assertTrue(path.any { it.row == 1 })
        assertEquals(GridCell(4, 0), path.last())
    }

    @Test
    fun fullyBlocked_returnsEmpty() {
        val blocked = setOf(GridCell(1, 0))
        val path = AStar(BooleanGrid.open(3, 1, blocked)).find(GridCell(0, 0), GridCell(2, 0))
        assertTrue(path.isEmpty())
    }
}

class EnemyRouteBuilderTest {
    @Test
    fun build_mapsCellsToWorldCenters() {
        val builder = EnemyRouteBuilder(
            walkable = BooleanGrid.open(3, 1),
            tileWidth = 40f,
            tileHeight = 20f,
        )
        val route = builder.build(GridCell(0, 0), GridCell(2, 0))
        assertTrue(route.isValid)
        assertEquals(3, route.cells.size)
        assertEquals(Waypoint(20f, 10f), route.waypoints[0])
        assertEquals(Waypoint(60f, 10f), route.waypoints[1])
        assertEquals(Waypoint(100f, 10f), route.waypoints[2])
    }

    @Test
    fun build_emptyWhenNoPath() {
        val blocked = setOf(GridCell(1, 0))
        val route = EnemyRouteBuilder(
            walkable = BooleanGrid.open(3, 1, blocked),
            tileWidth = 16f,
            tileHeight = 16f,
        ).build(GridCell(0, 0), GridCell(2, 0))
        assertFalse(route.isValid)
        assertTrue(route.cells.isEmpty())
        assertTrue(route.waypoints.isEmpty())
    }
}
