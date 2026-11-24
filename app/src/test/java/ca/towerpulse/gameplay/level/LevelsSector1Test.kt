package ca.towerpulse.gameplay.level

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class LevelsSector1Test {
    @Before
    fun reset() { LevelCatalog.clearForTests() }

    @Test
    fun registersThreeForgeYardLevels() {
        LevelsSector1.register()
        assertEquals(3, LevelCatalog.all().size)
        assertEquals(Biome.FORGE_YARD, LevelCatalog.get(1)?.biome)
        assertEquals(3, LevelCatalog.get(1)?.waveCount)
    }
}
