package ca.towerpulse.match

import ca.towerpulse.gameplay.economy.BaseLives
import ca.towerpulse.gameplay.economy.GoldWallet
import ca.towerpulse.gameplay.grid.BuildSlotGrid
import ca.towerpulse.gameplay.path.EnemyRoute
import ca.towerpulse.gameplay.path.Waypoint
import ca.towerpulse.gameplay.wave.SpawnEvent
import ca.towerpulse.gameplay.wave.SpawnScheduler
import ca.towerpulse.gameplay.wave.WaveClock
import ca.towerpulse.pulse.path.GridCell
import org.junit.Assert.assertEquals
import org.junit.Test

class LeakEnemyLivesTest {
    private fun testRoute() = EnemyRoute(
        cells = listOf(GridCell(0, 0), GridCell(1, 0)),
        waypoints = listOf(Waypoint(0f, 0f), Waypoint(100f, 0f)),
    )

    @Test
    fun leak_decrementsLivesEachEnemy() {
        val defense = DefenseLoop(
            clock = WaveClock(60),
            scheduler = SpawnScheduler(listOf(SpawnEvent("fast", 0f), SpawnEvent("tank", 0f))),
            lives = BaseLives(3),
            gold = GoldWallet(0),
            slots = BuildSlotGrid(emptyList()),
            route = testRoute(),
            startingLives = 3,
            callbacks = object : DefenseLoop.Callbacks {
                override fun onVictory(result: DefenseLoop.Result) {}
                override fun onDefeat(result: DefenseLoop.Result) {}
            },
        )
        defense.update(1f / 60f)
        assertEquals(2, defense.enemiesAlive)
        defense.leakEnemy()
        assertEquals(2, defense.livesRemaining)
        defense.leakEnemy()
        assertEquals(1, defense.livesRemaining)
        assertEquals(0, defense.enemiesAlive)
    }
}
