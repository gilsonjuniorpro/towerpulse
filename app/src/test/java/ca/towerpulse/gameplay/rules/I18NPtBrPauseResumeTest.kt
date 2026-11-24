package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NPtBrPauseResumeTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_pt_br_pause_resume", I18NPtBrPauseResume.ID)
        assertTrue(I18NPtBrPauseResume.enabled())
    }
}
