package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AudioPrefsTest {
    @Test fun idAndEnabled() {
        assertEquals("audio_prefs", AudioPrefs.ID)
        assertTrue(AudioPrefs.enabled())
    }
}
