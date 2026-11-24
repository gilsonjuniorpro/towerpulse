package ca.towerpulse.gameplay.level

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class LevelsSector2Test {
    @Before fun reset() { LevelCatalog.clearForTests() }
    @Test fun registersIceRail() {
        LevelsSector2.register()
        assertEquals(3, LevelCatalog.all().size)
        assertEquals(Biome.ICE_RAIL, LevelCatalog.get(5)?.biome)
    }
}
