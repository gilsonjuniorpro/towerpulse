package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule26Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_26", MicroRule26.ID)
        assertTrue(MicroRule26.enabled())
    }
}
