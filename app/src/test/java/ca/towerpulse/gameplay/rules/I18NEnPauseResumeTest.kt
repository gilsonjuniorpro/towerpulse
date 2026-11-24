package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEnPauseResumeTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_en_pause_resume", I18NEnPauseResume.ID)
        assertTrue(I18NEnPauseResume.enabled())
    }
}
