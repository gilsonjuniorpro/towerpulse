package ca.towerpulse.gameplay.atlas

import org.junit.Assert.assertEquals
import org.junit.Test

class TowerAtlas_slowTest {
    @Test fun hasThreeFrames() {
        assertEquals(3, TowerAtlas_slow.ALL.size)
    }
}
