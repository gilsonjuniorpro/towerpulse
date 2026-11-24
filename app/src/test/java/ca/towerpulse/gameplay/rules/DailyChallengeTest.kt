package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DailyChallengeTest {
    @Test fun idAndEnabled() {
        assertEquals("daily_challenge", DailyChallenge.ID)
        assertTrue(DailyChallenge.enabled())
    }
}
