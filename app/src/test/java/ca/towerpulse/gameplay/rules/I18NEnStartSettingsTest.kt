package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEnStartSettingsTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_en_start_settings", I18NEnStartSettings.ID)
        assertTrue(I18NEnStartSettings.enabled())
    }
}
