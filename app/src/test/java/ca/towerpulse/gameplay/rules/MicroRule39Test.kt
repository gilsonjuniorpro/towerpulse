package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule39Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_39", MicroRule39.ID)
        assertTrue(MicroRule39.enabled())
    }
}
