package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule22Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_22", MicroRule22.ID)
        assertTrue(MicroRule22.enabled())
    }
}
