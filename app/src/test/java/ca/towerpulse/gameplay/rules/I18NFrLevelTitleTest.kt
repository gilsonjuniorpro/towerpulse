package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NFrLevelTitleTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_fr_level_title", I18NFrLevelTitle.ID)
        assertTrue(I18NFrLevelTitle.enabled())
    }
}
