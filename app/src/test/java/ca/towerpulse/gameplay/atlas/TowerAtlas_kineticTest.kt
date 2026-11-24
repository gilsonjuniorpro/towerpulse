package ca.towerpulse.gameplay.atlas

import org.junit.Assert.assertEquals
import org.junit.Test

class TowerAtlas_kineticTest {
    @Test fun hasThreeFrames() {
        assertEquals(3, TowerAtlas_kinetic.ALL.size)
    }
}
