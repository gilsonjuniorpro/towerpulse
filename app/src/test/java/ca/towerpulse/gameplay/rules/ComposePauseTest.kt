package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ComposePauseTest {
    @Test fun idAndEnabled() {
        assertEquals("compose_pause", ComposePause.ID)
        assertTrue(ComposePause.enabled())
    }
}
