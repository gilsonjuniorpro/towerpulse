package ca.towerpulse.gameplay.wave

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MatchVictoryTest {
    @Test
    fun victory_requiresAllWavesAndLives() {
        assertFalse(MatchVictory.isVictory(2, 3, 5, 0))
        assertFalse(MatchVictory.isVictory(3, 3, 0, 0))
        assertFalse(MatchVictory.isVictory(3, 3, 2, 1))
        assertTrue(MatchVictory.isVictory(3, 3, 2, 0))
    }
}
