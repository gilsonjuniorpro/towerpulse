package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ComposeLevelSelectTest {
    @Test fun idAndEnabled() {
        assertEquals("compose_level_select", ComposeLevelSelect.ID)
        assertTrue(ComposeLevelSelect.enabled())
    }
}
