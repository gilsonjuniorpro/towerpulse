package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class EndlessScoringTest {
    @Test fun idAndEnabled() {
        assertEquals("endless_scoring", EndlessScoring.ID)
        assertTrue(EndlessScoring.enabled())
    }
}
