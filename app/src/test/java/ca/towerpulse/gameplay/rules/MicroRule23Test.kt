package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule23Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_23", MicroRule23.ID)
        assertTrue(MicroRule23.enabled())
    }
}
