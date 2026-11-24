package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DocsA11YContrastTest {
    @Test fun idAndEnabled() {
        assertEquals("docs_a11y_contrast", DocsA11YContrast.ID)
        assertTrue(DocsA11YContrast.enabled())
    }
}
