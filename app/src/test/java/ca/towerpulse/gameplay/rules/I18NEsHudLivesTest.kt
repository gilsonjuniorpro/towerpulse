package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEsHudLivesTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_es_hud_lives", I18NEsHudLives.ID)
        assertTrue(I18NEsHudLives.enabled())
    }
}
