package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEnPauseQuitTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_en_pause_quit", I18NEnPauseQuit.ID)
        assertTrue(I18NEnPauseQuit.enabled())
    }
}
