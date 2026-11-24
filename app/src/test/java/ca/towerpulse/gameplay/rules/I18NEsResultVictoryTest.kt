package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEsResultVictoryTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_es_result_victory", I18NEsResultVictory.ID)
        assertTrue(I18NEsResultVictory.enabled())
    }
}
