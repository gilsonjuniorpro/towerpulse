package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class InsaneModifiersTest {
    @Test fun idAndEnabled() {
        assertEquals("insane_modifiers", InsaneModifiers.ID)
        assertTrue(InsaneModifiers.enabled())
    }
}
