package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DocsHowToPlayCopyTest {
    @Test fun idAndEnabled() {
        assertEquals("docs_how_to_play_copy", DocsHowToPlayCopy.ID)
        assertTrue(DocsHowToPlayCopy.enabled())
    }
}
