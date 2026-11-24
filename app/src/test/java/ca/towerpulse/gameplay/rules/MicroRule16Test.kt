package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule16Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_16", MicroRule16.ID)
        assertTrue(MicroRule16.enabled())
    }
}
