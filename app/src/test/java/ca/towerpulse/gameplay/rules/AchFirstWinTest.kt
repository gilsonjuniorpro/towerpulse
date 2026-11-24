package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AchFirstWinTest {
    @Test fun idAndEnabled() {
        assertEquals("ach_first_win", AchFirstWin.ID)
        assertTrue(AchFirstWin.enabled())
    }
}
