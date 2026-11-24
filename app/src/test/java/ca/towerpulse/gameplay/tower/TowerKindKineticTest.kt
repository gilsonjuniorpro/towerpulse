package ca.towerpulse.gameplay.tower

import org.junit.Assert.assertEquals
import org.junit.Test

class TowerKindKineticTest {
    @Test
    fun kinetic_hasSingleTargetStats() {
        val t = TowerKind.KINETIC
        assertEquals("kinetic", t.id)
        assertEquals(50, t.cost)
        assertEquals(120f, t.range, 0f)
        assertEquals(12f, t.damage, 0f)
        assertEquals(0f, t.splashRadius, 0f)
        assertEquals(1f, t.slowFactor, 0f)
    }
}
