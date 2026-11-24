package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEnHudLivesTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_en_hud_lives", I18NEnHudLives.ID)
        assertTrue(I18NEnHudLives.enabled())
    }
}
