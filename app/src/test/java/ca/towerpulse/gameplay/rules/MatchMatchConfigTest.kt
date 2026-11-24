package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MatchMatchConfigTest {
    @Test fun idAndEnabled() {
        assertEquals("match_match_config", MatchMatchConfig.ID)
        assertTrue(MatchMatchConfig.enabled())
    }
}
