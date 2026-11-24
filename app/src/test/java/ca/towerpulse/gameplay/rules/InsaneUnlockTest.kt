package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class InsaneUnlockTest {
    @Test fun idAndEnabled() {
        assertEquals("insane_unlock", InsaneUnlock.ID)
        assertTrue(InsaneUnlock.enabled())
    }
}
