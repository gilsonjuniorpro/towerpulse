package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule2Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_2", MicroRule2.ID)
        assertTrue(MicroRule2.enabled())
    }
}
