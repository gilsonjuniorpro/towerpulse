package ca.towerpulse.gameplay.tower

import org.junit.Assert.assertEquals
import org.junit.Test

class SplashDamageTest {
    @Test
    fun falloff_byDistance() {
        assertEquals(8f, CombatMath.splashDamageAtDistance(8f, 0f, 40f), 0.001f)
        assertEquals(4f, CombatMath.splashDamageAtDistance(8f, 20f, 40f), 0.001f)
        assertEquals(0f, CombatMath.splashDamageAtDistance(8f, 50f, 40f), 0.001f)
    }
}
