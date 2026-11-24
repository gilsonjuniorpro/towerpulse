package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DailyRewardTest {
    @Test fun idAndEnabled() {
        assertEquals("daily_reward", DailyReward.ID)
        assertTrue(DailyReward.enabled())
    }
}
