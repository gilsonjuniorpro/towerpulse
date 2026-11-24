package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEnSettingsAudioTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_en_settings_audio", I18NEnSettingsAudio.ID)
        assertTrue(I18NEnSettingsAudio.enabled())
    }
}
