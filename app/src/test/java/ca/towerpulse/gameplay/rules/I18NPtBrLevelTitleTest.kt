package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NPtBrLevelTitleTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_pt_br_level_title", I18NPtBrLevelTitle.ID)
        assertTrue(I18NPtBrLevelTitle.enabled())
    }
}
