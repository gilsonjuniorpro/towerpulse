package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NPtBrHudGoldTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_pt_br_hud_gold", I18NPtBrHudGold.ID)
        assertTrue(I18NPtBrHudGold.enabled())
    }
}
