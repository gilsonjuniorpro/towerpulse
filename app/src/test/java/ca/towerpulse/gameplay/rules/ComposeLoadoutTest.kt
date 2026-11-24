package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ComposeLoadoutTest {
    @Test fun idAndEnabled() {
        assertEquals("compose_loadout", ComposeLoadout.ID)
        assertTrue(ComposeLoadout.enabled())
    }
}
