package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule7Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_7", MicroRule7.ID)
        assertTrue(MicroRule7.enabled())
    }
}
