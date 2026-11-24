package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule1Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_1", MicroRule1.ID)
        assertTrue(MicroRule1.enabled())
    }
}
