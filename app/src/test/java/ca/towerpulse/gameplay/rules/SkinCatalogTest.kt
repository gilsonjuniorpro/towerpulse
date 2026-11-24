package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SkinCatalogTest {
    @Test fun idAndEnabled() {
        assertEquals("skin_catalog", SkinCatalog.ID)
        assertTrue(SkinCatalog.enabled())
    }
}
