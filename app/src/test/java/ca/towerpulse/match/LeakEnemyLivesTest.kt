package ca.towerpulse.match

import ca.towerpulse.gameplay.economy.BaseLives
import ca.towerpulse.gameplay.economy.GoldWallet
import ca.towerpulse.gameplay.wave.SpawnEvent
import ca.towerpulse.gameplay.wave.SpawnScheduler
import ca.towerpulse.gameplay.wave.WaveClock
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LeakEnemyLivesTest {
    @Test
    fun leak_decrementsLivesEachEnemy() {
        val defense = DefenseLoop(
            clock = WaveClock(60),
            scheduler = SpawnScheduler(listOf(SpawnEvent("a", 0f), SpawnEvent("b", 0f))),
            lives = BaseLives(3),
            gold = GoldWallet(0),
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
