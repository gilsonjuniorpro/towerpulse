package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule34Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_34", MicroRule34.ID)
        assertTrue(MicroRule34.enabled())
    }
}
