package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NFrResultVictoryTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_fr_result_victory", I18NFrResultVictory.ID)
        assertTrue(I18NFrResultVictory.enabled())
    }
}
