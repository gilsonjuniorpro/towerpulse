package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MatchBuildPaletteTest {
    @Test fun idAndEnabled() {
        assertEquals("match_build_palette", MatchBuildPalette.ID)
        assertTrue(MatchBuildPalette.enabled())
    }
}
