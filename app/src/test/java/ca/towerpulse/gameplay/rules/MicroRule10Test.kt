package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule10Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_10", MicroRule10.ID)
        assertTrue(MicroRule10.enabled())
    }
}
