package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UpgradeRankStatsTest {
    @Test fun idAndEnabled() {
        assertEquals("upgrade_rank_stats", UpgradeRankStats.ID)
        assertTrue(UpgradeRankStats.enabled())
    }
}
