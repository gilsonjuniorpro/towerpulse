package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NFrHudLivesTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_fr_hud_lives", I18NFrHudLives.ID)
        assertTrue(I18NFrHudLives.enabled())
    }
}
