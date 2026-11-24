package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MatchChromeLayoutTest {
    @Test fun idAndEnabled() {
        assertEquals("match_chrome_layout", MatchChromeLayout.ID)
        assertTrue(MatchChromeLayout.enabled())
    }
}
