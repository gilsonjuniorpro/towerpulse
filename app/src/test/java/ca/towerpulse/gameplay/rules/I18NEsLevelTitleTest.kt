package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEsLevelTitleTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_es_level_title", I18NEsLevelTitle.ID)
        assertTrue(I18NEsLevelTitle.enabled())
    }
}
