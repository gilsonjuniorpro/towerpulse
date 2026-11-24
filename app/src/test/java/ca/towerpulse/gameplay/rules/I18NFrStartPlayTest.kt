package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NFrStartPlayTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_fr_start_play", I18NFrStartPlay.ID)
        assertTrue(I18NFrStartPlay.enabled())
    }
}
