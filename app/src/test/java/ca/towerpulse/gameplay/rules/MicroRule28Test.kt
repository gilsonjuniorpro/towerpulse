package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule28Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_28", MicroRule28.ID)
        assertTrue(MicroRule28.enabled())
    }
}
