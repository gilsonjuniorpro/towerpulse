package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MatchMatchPauseBridgeTest {
    @Test fun idAndEnabled() {
        assertEquals("match_match_pause_bridge", MatchMatchPauseBridge.ID)
        assertTrue(MatchMatchPauseBridge.enabled())
    }
}
