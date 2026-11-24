package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LoadoutPrefsTest {
    @Test fun idAndEnabled() {
        assertEquals("loadout_prefs", LoadoutPrefs.ID)
        assertTrue(LoadoutPrefs.enabled())
    }
}
