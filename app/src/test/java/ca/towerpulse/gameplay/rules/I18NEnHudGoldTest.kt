package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEnHudGoldTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_en_hud_gold", I18NEnHudGold.ID)
        assertTrue(I18NEnHudGold.enabled())
    }
}
