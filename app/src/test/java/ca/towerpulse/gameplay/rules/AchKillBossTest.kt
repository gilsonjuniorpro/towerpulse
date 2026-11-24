package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AchKillBossTest {
    @Test fun idAndEnabled() {
        assertEquals("ach_kill_boss", AchKillBoss.ID)
        assertTrue(AchKillBoss.enabled())
    }
}
