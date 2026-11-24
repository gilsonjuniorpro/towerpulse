package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AchDailyCompleteTest {
    @Test fun idAndEnabled() {
        assertEquals("ach_daily_complete", AchDailyComplete.ID)
        assertTrue(AchDailyComplete.enabled())
    }
}
