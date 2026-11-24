package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule11Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_11", MicroRule11.ID)
        assertTrue(MicroRule11.enabled())
    }
}
