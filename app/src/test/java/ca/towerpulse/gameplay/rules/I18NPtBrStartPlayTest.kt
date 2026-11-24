package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NPtBrStartPlayTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_pt_br_start_play", I18NPtBrStartPlay.ID)
        assertTrue(I18NPtBrStartPlay.enabled())
    }
}
