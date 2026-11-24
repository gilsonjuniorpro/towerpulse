package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule9Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_9", MicroRule9.ID)
        assertTrue(MicroRule9.enabled())
    }
}
