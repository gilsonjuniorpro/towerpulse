package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEsStartSettingsTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_es_start_settings", I18NEsStartSettings.ID)
        assertTrue(I18NEsStartSettings.enabled())
    }
}
