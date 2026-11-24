package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule38Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_38", MicroRule38.ID)
        assertTrue(MicroRule38.enabled())
    }
}
