package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule17Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_17", MicroRule17.ID)
        assertTrue(MicroRule17.enabled())
    }
}
