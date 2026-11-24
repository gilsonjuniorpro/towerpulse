package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NPtBrStartSettingsTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_pt_br_start_settings", I18NPtBrStartSettings.ID)
        assertTrue(I18NPtBrStartSettings.enabled())
    }
}
