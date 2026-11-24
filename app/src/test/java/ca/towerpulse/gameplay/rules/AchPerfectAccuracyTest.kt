package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AchPerfectAccuracyTest {
    @Test fun idAndEnabled() {
        assertEquals("ach_perfect_accuracy", AchPerfectAccuracy.ID)
        assertTrue(AchPerfectAccuracy.enabled())
    }
}
