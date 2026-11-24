package ca.towerpulse.gameplay.tower

import org.junit.Assert.assertEquals
import org.junit.Test

class KineticDamageTest {
    @Test
    fun scalesWithUpgradeRank() {
        assertEquals(12f, CombatMath.kineticDamage(12f, 0), 0.001f)
        assertEquals(13.8f, CombatMath.kineticDamage(12f, 1), 0.001f)
    }
}
