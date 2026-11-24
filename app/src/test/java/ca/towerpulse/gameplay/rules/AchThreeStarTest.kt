package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AchThreeStarTest {
    @Test fun idAndEnabled() {
        assertEquals("ach_three_star", AchThreeStar.ID)
        assertTrue(AchThreeStar.enabled())
    }
}
