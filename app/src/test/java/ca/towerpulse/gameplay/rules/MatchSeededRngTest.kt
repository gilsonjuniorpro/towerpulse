package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MatchSeededRngTest {
    @Test fun idAndEnabled() {
        assertEquals("match_seeded_rng", MatchSeededRng.ID)
        assertTrue(MatchSeededRng.enabled())
    }
}
