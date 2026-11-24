package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NFrResultDefeatTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_fr_result_defeat", I18NFrResultDefeat.ID)
        assertTrue(I18NFrResultDefeat.enabled())
    }
}
