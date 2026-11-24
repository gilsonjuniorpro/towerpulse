package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LocalLeaderboardTest {
    @Test fun idAndEnabled() {
        assertEquals("local_leaderboard", LocalLeaderboard.ID)
        assertTrue(LocalLeaderboard.enabled())
    }
}
