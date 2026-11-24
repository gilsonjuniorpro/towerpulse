package ca.towerpulse.gameplay.level

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class LevelsSector5Test {
    @Before fun reset() { LevelCatalog.clearForTests() }
    @Test fun registersVoidDock() {
        LevelsSector5.register()
        assertEquals(3, LevelCatalog.all().size)
        assertEquals(10, LevelCatalog.get(15)?.waveCount)
    }
}
