package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NFrHudWaveTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_fr_hud_wave", I18NFrHudWave.ID)
        assertTrue(I18NFrHudWave.enabled())
    }
}
