package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEsSettingsAudioTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_es_settings_audio", I18NEsSettingsAudio.ID)
        assertTrue(I18NEsSettingsAudio.enabled())
    }
}
