package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NPtBrHudWaveTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_pt_br_hud_wave", I18NPtBrHudWave.ID)
        assertTrue(I18NPtBrHudWave.enabled())
    }
}
