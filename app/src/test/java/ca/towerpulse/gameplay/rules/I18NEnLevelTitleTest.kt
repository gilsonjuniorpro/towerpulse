package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEnLevelTitleTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_en_level_title", I18NEnLevelTitle.ID)
        assertTrue(I18NEnLevelTitle.enabled())
    }
}
