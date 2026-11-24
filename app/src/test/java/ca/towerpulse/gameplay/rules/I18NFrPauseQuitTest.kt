package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NFrPauseQuitTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_fr_pause_quit", I18NFrPauseQuit.ID)
        assertTrue(I18NFrPauseQuit.enabled())
    }
}
