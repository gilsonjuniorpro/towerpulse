package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEsResultDefeatTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_es_result_defeat", I18NEsResultDefeat.ID)
        assertTrue(I18NEsResultDefeat.enabled())
    }
}
