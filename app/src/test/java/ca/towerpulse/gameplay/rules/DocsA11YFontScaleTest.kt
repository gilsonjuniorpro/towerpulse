package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DocsA11YFontScaleTest {
    @Test fun idAndEnabled() {
        assertEquals("docs_a11y_font_scale", DocsA11YFontScale.ID)
        assertTrue(DocsA11YFontScale.enabled())
    }
}
