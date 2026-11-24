package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEnResultDefeatTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_en_result_defeat", I18NEnResultDefeat.ID)
        assertTrue(I18NEnResultDefeat.enabled())
    }
}
