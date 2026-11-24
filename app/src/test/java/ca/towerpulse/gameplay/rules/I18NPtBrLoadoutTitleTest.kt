package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NPtBrLoadoutTitleTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_pt_br_loadout_title", I18NPtBrLoadoutTitle.ID)
        assertTrue(I18NPtBrLoadoutTitle.enabled())
    }
}
