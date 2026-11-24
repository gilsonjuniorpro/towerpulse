package ca.towerpulse.gameplay.tower

import org.junit.Assert.assertEquals
import org.junit.Test

class SlowFactorTest {
    @Test
    fun applySlow_multipliesSpeed() {
        assertEquals(55f, CombatMath.applySlow(100f, 0.55f), 0.001f)
        assertEquals(5f, CombatMath.applySlow(100f, 0.01f), 0.001f) // clamped
    }
}
