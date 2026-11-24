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
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DefenseLoopTest {
    private class RecordingCallbacks : DefenseLoop.Callbacks {
        var victories = 0
        var defeats = 0
        val spawns = ArrayList<SpawnEvent>()

        override fun onSpawn(event: SpawnEvent) {
            spawns += event
        }

        override fun onVictory(result: DefenseLoop.Result) {
            victories += 1
        }

        override fun onDefeat(result: DefenseLoop.Result) {
            defeats += 1
        }
    }

    private fun testRoute() = EnemyRoute(
        cells = listOf(GridCell(0, 0), GridCell(1, 0)),
        waypoints = listOf(Waypoint(0f, 0f), Waypoint(200f, 0f)),
    )

    private fun loop(
        events: List<SpawnEvent>,
        lives: Int = 3,
        gold: Int = 50,
        callbacks: RecordingCallbacks = RecordingCallbacks(),
    ): Pair<DefenseLoop, RecordingCallbacks> {
        val cb = callbacks
        val defense = DefenseLoop(
            clock = WaveClock(60),
            scheduler = SpawnScheduler(events),
            lives = BaseLives(lives),
            gold = GoldWallet(gold),
            slots = BuildSlotGrid(emptyList()),
            route = testRoute(),
            startingLives = lives,
            callbacks = cb,
        )
        return defense to cb
    }

    @Test
    fun spawns_releaseAfterElapsedTime() {
        val (defense, cb) = loop(listOf(SpawnEvent("fast", 0.5f)))
        repeat(29) { defense.update(1f / 60f) }
        assertEquals(0, cb.spawns.size)
        defense.update(1f / 60f)
        assertEquals(1, cb.spawns.size)
        assertEquals(1, defense.enemiesAlive)
    }

    @Test
    fun leak_toZero_defeats() {
        val (defense, cb) = loop(listOf(SpawnEvent("tank", 0f)), lives = 1)
        defense.update(1f / 60f)
        assertEquals(1, defense.enemiesAlive)
        defense.leakEnemy()
        assertTrue(defense.isFinished)
        assertEquals(1, cb.defeats)
        assertEquals(0, cb.victories)
    }

    @Test
    fun clearAll_wins() {
        val (defense, cb) = loop(listOf(SpawnEvent("swarm", 0f)))
        defense.update(1f / 60f)
        defense.killEnemy(reward = 10)
        assertEquals(0, defense.enemiesAlive)
        defense.update(1f / 60f)
        assertTrue(defense.isFinished)
        assertEquals(1, cb.victories)
        assertEquals(60, defense.goldBalance)
    }

    @Test
    fun pause_doesNotAdvanceSpawns() {
        val (defense, cb) = loop(listOf(SpawnEvent("fast", 0.1f)))
        defense.setPaused(true)
        repeat(120) { defense.update(1f / 60f) }
        assertEquals(0, cb.spawns.size)
        assertEquals(0f, defense.elapsedSeconds, 0f)
        assertFalse(defense.isFinished)
    }
}
