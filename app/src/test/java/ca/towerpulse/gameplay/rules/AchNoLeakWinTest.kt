package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AchNoLeakWinTest {
    @Test fun idAndEnabled() {
        assertEquals("ach_no_leak_win", AchNoLeakWin.ID)
        assertTrue(AchNoLeakWin.enabled())
    }
}
