package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule15Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_15", MicroRule15.ID)
        assertTrue(MicroRule15.enabled())
    }
}
