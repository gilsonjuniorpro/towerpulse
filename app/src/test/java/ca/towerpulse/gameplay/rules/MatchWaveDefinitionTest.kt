package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MatchWaveDefinitionTest {
    @Test fun idAndEnabled() {
        assertEquals("match_wave_definition", MatchWaveDefinition.ID)
        assertTrue(MatchWaveDefinition.enabled())
    }
}
