package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEnResultVictoryTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_en_result_victory", I18NEnResultVictory.ID)
        assertTrue(I18NEnResultVictory.enabled())
    }
}
