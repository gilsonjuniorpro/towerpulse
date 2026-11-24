package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEsPauseQuitTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_es_pause_quit", I18NEsPauseQuit.ID)
        assertTrue(I18NEsPauseQuit.enabled())
    }
}
