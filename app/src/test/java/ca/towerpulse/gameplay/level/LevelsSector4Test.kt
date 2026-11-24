package ca.towerpulse.gameplay.level

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class LevelsSector4Test {
    @Before fun reset() { LevelCatalog.clearForTests() }
    @Test fun registersSignalMesh() {
        LevelsSector4.register()
        assertEquals(3, LevelCatalog.all().size)
        assertEquals(Biome.SIGNAL_MESH, LevelCatalog.get(12)?.biome)
    }
}
