package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class HighScoreRulesTest {
    @Test fun idAndEnabled() {
        assertEquals("high_score_rules", HighScoreRules.ID)
        assertTrue(HighScoreRules.enabled())
    }
}
