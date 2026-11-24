package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MatchHudBinderTest {
    @Test fun idAndEnabled() {
        assertEquals("match_hud_binder", MatchHudBinder.ID)
        assertTrue(MatchHudBinder.enabled())
    }
}
