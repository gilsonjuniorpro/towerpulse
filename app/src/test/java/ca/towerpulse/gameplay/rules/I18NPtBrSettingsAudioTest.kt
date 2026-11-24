package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NPtBrSettingsAudioTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_pt_br_settings_audio", I18NPtBrSettingsAudio.ID)
        assertTrue(I18NPtBrSettingsAudio.enabled())
    }
}
