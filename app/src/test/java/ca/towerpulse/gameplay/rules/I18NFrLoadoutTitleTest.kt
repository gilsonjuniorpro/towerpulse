package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NFrLoadoutTitleTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_fr_loadout_title", I18NFrLoadoutTitle.ID)
        assertTrue(I18NFrLoadoutTitle.enabled())
    }
}
