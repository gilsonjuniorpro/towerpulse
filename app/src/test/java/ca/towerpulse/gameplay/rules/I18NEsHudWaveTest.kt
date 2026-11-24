package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEsHudWaveTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_es_hud_wave", I18NEsHudWave.ID)
        assertTrue(I18NEsHudWave.enabled())
    }
}
