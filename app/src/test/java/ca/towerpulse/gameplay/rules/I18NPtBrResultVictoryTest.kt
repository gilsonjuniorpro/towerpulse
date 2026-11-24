package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NPtBrResultVictoryTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_pt_br_result_victory", I18NPtBrResultVictory.ID)
        assertTrue(I18NPtBrResultVictory.enabled())
    }
}
