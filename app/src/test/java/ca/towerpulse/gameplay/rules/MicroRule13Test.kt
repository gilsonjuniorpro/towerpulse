package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule13Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_13", MicroRule13.ID)
        assertTrue(MicroRule13.enabled())
    }
}
