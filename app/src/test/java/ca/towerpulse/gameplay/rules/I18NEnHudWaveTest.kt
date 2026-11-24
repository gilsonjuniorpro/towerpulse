package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEnHudWaveTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_en_hud_wave", I18NEnHudWave.ID)
        assertTrue(I18NEnHudWave.enabled())
    }
}
