package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AchClearSectorTest {
    @Test fun idAndEnabled() {
        assertEquals("ach_clear_sector", AchClearSector.ID)
        assertTrue(AchClearSector.enabled())
    }
}
