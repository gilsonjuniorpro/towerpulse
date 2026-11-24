package ca.towerpulse.gameplay.level

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class LevelsSector3Test {
    @Before fun reset() { LevelCatalog.clearForTests() }
    @Test fun registersSlagBasin() {
        LevelsSector3.register()
        assertEquals(3, LevelCatalog.all().size)
        assertEquals(Biome.SLAG_BASIN, LevelCatalog.get(7)?.biome)
    }
}
