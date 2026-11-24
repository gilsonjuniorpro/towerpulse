package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NFrStartSettingsTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_fr_start_settings", I18NFrStartSettings.ID)
        assertTrue(I18NFrStartSettings.enabled())
    }
}
