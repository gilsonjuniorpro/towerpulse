package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEsLoadoutTitleTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_es_loadout_title", I18NEsLoadoutTitle.ID)
        assertTrue(I18NEsLoadoutTitle.enabled())
    }
}
