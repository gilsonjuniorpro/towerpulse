package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AchSpeedRunTest {
    @Test fun idAndEnabled() {
        assertEquals("ach_speed_run", AchSpeedRun.ID)
        assertTrue(AchSpeedRun.enabled())
    }
}
