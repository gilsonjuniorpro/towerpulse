package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ComposeStartTest {
    @Test fun idAndEnabled() {
        assertEquals("compose_start", ComposeStart.ID)
        assertTrue(ComposeStart.enabled())
    }
}
