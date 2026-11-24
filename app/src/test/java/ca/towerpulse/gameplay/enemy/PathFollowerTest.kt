package ca.towerpulse.gameplay.enemy

import ca.towerpulse.gameplay.path.EnemyRoute
import ca.towerpulse.gameplay.path.Waypoint
import ca.towerpulse.pulse.path.GridCell
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PathFollowerTest {
    @Test
    fun marches_toEndAlongWaypoints() {
        val route = EnemyRoute(
            cells = listOf(GridCell(0, 0), GridCell(1, 0), GridCell(2, 0)),
            waypoints = listOf(Waypoint(0f, 0f), Waypoint(100f, 0f), Waypoint(200f, 0f)),
        )
        val follower = PathFollower(route, speed = 100f)
        follower.update(1f) // to 100
        assertEquals(100f, follower.posX, 0.01f)
        follower.update(1f) // to 200
        assertEquals(200f, follower.posX, 0.01f)
        assertTrue(follower.reachedEnd)
    }
}
