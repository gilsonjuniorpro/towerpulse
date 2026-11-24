package ca.towerpulse.gameplay.level

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SectorMapFixtureTest {
    @Test
    fun sector1Empty_matchesPlayfieldGrid() {
        val map = SectorMapFixture.sector1Empty()
        assertEquals(1, map.layers.size)
        assertEquals(25, map.layers[0].columns)
        assertEquals(15, map.layers[0].rows)
        assertEquals(0, map.layers[0].gid(0, 0))
        assertEquals(800f, map.pixelWidth, 0.01f)
        assertEquals(480f, map.pixelHeight, 0.01f)
        assertTrue(SectorMapFixture.fitsPlayfield(map))
    }
}
