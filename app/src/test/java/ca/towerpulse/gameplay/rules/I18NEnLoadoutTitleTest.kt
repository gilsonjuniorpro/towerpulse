package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEnLoadoutTitleTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_en_loadout_title", I18NEnLoadoutTitle.ID)
        assertTrue(I18NEnLoadoutTitle.enabled())
    }
}
