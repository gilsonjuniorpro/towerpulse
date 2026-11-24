package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ComposeResultTest {
    @Test fun idAndEnabled() {
        assertEquals("compose_result", ComposeResult.ID)
        assertTrue(ComposeResult.enabled())
    }
}
