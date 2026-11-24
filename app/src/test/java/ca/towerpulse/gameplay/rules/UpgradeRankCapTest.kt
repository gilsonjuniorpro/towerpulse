package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UpgradeRankCapTest {
    @Test fun idAndEnabled() {
        assertEquals("upgrade_rank_cap", UpgradeRankCap.ID)
        assertTrue(UpgradeRankCap.enabled())
    }
}
