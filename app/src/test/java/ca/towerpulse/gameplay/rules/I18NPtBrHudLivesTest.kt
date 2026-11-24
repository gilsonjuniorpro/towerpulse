package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NPtBrHudLivesTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_pt_br_hud_lives", I18NPtBrHudLives.ID)
        assertTrue(I18NPtBrHudLives.enabled())
    }
}
