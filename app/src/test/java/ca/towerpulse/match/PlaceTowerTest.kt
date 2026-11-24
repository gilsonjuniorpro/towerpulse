package ca.towerpulse.match

import ca.towerpulse.gameplay.economy.BaseLives
import ca.towerpulse.gameplay.economy.GoldWallet
import ca.towerpulse.gameplay.grid.BuildSlot
import ca.towerpulse.gameplay.grid.BuildSlotGrid
import ca.towerpulse.gameplay.wave.SpawnScheduler
import ca.towerpulse.gameplay.wave.WaveClock
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PlaceTowerTest {
    private fun loop(gold: Int = 100): DefenseLoop {
        val slots = BuildSlotGrid(
            listOf(BuildSlot("a", 0, 0, 0f, 0f, 32f, 32f)),
        )
        return DefenseLoop(
            clock = WaveClock(60),
            scheduler = SpawnScheduler(emptyList()),
            lives = BaseLives(5),
            gold = GoldWallet(gold),
            slots = slots,
            callbacks = object : DefenseLoop.Callbacks {
                override fun onVictory(result: DefenseLoop.Result) {}
                override fun onDefeat(result: DefenseLoop.Result) {}
            },
        )
    }

    @Test
    fun place_onValidSlot_spendsGold() {
        val defense = loop(100)
        assertTrue(defense.tryPlaceTower("a", 40))
        assertEquals(60, defense.goldBalance)
        assertTrue(defense.placedTowers.contains("a"))
    }
}
