package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NFrHudGoldTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_fr_hud_gold", I18NFrHudGold.ID)
        assertTrue(I18NFrHudGold.enabled())
    }
}
