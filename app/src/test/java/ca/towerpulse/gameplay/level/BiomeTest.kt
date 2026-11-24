package ca.towerpulse.gameplay.level

import org.junit.Assert.assertEquals
import org.junit.Test

class BiomeTest {
    @Test
    fun hasFiveBiomes() {
        assertEquals(5, Biome.entries.size)
        assertEquals("forge_yard", Biome.FORGE_YARD.id)
    }
}
