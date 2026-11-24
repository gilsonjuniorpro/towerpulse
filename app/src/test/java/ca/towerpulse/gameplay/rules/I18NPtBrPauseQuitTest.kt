package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NPtBrPauseQuitTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_pt_br_pause_quit", I18NPtBrPauseQuit.ID)
        assertTrue(I18NPtBrPauseQuit.enabled())
    }
}
