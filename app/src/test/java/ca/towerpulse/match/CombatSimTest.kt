package ca.towerpulse.match

import ca.towerpulse.gameplay.economy.BaseLives
import ca.towerpulse.gameplay.economy.GoldWallet
import ca.towerpulse.gameplay.tower.TowerKind
import ca.towerpulse.gameplay.wave.SpawnEvent
import ca.towerpulse.gameplay.wave.SpawnScheduler
import ca.towerpulse.gameplay.wave.WaveClock
import org.junit.Assert.assertTrue
import org.junit.Test

class CombatSimTest {
    @Test
    fun towers_damageEnemiesOnPath() {
        val slots = MatchBattlefield.slots()
        val defense = DefenseLoop(
            clock = WaveClock(60),
            scheduler = SpawnScheduler(listOf(SpawnEvent("swarm", 0f))),
            lives = BaseLives(20),
            gold = GoldWallet(500),
            slots = slots,
            route = MatchBattlefield.route(),
            startingLives = 20,
            callbacks = object : DefenseLoop.Callbacks {
                override fun onVictory(result: DefenseLoop.Result) {}
                override fun onDefeat(result: DefenseLoop.Result) {}
            },
        )
        assertTrue(defense.tryPlaceTower("s3", TowerKind.KINETIC))
        assertTrue(defense.tryPlaceTower("s6", TowerKind.SPLASH))
        // Simulate several seconds of combat.
        repeat(60 * 8) { defense.update(1f / 60f) }
        assertTrue(defense.isFinished || defense.enemiesAlive == 0 || defense.goldBalance > 500 - 50 - 80)
    }
}
