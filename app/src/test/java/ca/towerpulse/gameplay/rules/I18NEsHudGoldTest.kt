package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEsHudGoldTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_es_hud_gold", I18NEsHudGold.ID)
        assertTrue(I18NEsHudGold.enabled())
    }
}
