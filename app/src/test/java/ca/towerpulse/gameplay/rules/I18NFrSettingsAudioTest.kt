package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NFrSettingsAudioTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_fr_settings_audio", I18NFrSettingsAudio.ID)
        assertTrue(I18NFrSettingsAudio.enabled())
    }
}
