package ca.towerpulse.gameplay.tower

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RangeCheckTest {
    @Test
    fun inRange_usesSquaredDistance() {
        assertTrue(CombatMath.inRange(30f, 40f, 50f)) // 3-4-5
        assertFalse(CombatMath.inRange(30f, 40f, 49f))
    }
}
