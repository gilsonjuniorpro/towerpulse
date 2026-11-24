package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DocsAtlasReadmeTest {
    @Test fun idAndEnabled() {
        assertEquals("docs_atlas_readme", DocsAtlasReadme.ID)
        assertTrue(DocsAtlasReadme.enabled())
    }
}
