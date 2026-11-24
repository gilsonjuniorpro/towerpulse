package ca.towerpulse.gameplay.tower

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RangeRingTest {
    @Test
    fun forTower_usesKindRange() {
        val ring = RangeRing.forTower(10f, 20f, TowerKind.KINETIC)
        assertEquals(TowerKind.KINETIC.range, ring.radius, 0f)
        assertTrue(ring.visible)
    }
}
