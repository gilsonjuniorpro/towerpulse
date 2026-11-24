package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule25Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_25", MicroRule25.ID)
        assertTrue(MicroRule25.enabled())
    }
}
