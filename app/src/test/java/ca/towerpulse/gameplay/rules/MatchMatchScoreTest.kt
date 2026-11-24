package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MatchMatchScoreTest {
    @Test fun idAndEnabled() {
        assertEquals("match_match_score", MatchMatchScore.ID)
        assertTrue(MatchMatchScore.enabled())
    }
}
