package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule31Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_31", MicroRule31.ID)
        assertTrue(MicroRule31.enabled())
    }
}
