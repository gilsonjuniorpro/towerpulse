package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ComposeAchievementsTest {
    @Test fun idAndEnabled() {
        assertEquals("compose_achievements", ComposeAchievements.ID)
        assertTrue(ComposeAchievements.enabled())
    }
}
