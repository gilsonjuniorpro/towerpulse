package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NFrPauseResumeTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_fr_pause_resume", I18NFrPauseResume.ID)
        assertTrue(I18NFrPauseResume.enabled())
    }
}
