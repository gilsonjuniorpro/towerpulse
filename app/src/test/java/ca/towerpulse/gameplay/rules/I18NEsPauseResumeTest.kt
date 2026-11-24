package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEsPauseResumeTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_es_pause_resume", I18NEsPauseResume.ID)
        assertTrue(I18NEsPauseResume.enabled())
    }
}
