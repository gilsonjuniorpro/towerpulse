package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NPtBrResultDefeatTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_pt_br_result_defeat", I18NPtBrResultDefeat.ID)
        assertTrue(I18NPtBrResultDefeat.enabled())
    }
}
