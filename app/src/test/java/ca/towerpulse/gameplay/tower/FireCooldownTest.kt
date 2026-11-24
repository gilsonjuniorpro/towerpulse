package ca.towerpulse.gameplay.tower

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FireCooldownTest {
    @Test
    fun fireReady_whenCooldownElapsed() {
        assertTrue(CombatMath.fireReady(0f))
        assertTrue(CombatMath.fireReady(-0.1f))
        assertFalse(CombatMath.fireReady(0.2f))
    }
}
