package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MatchEnemyLeakerTest {
    @Test fun idAndEnabled() {
        assertEquals("match_enemy_leaker", MatchEnemyLeaker.ID)
        assertTrue(MatchEnemyLeaker.enabled())
    }
}
