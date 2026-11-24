package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule36Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_36", MicroRule36.ID)
        assertTrue(MicroRule36.enabled())
    }
}
