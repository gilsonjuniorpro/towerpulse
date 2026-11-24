package ca.towerpulse.gameplay.tower

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TowerKindSlowTest {
    @Test
    fun slow_reducesMoveFactor() {
        val t = TowerKind.SLOW
        assertEquals("slow", t.id)
        assertEquals(65, t.cost)
        assertTrue(t.slowFactor < 1f)
        assertEquals(0.55f, t.slowFactor, 0f)
    }
}
