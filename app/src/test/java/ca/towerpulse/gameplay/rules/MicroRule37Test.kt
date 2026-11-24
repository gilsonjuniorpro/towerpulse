package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule37Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_37", MicroRule37.ID)
        assertTrue(MicroRule37.enabled())
    }
}
