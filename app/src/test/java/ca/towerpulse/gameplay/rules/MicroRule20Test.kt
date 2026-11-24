package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule20Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_20", MicroRule20.ID)
        assertTrue(MicroRule20.enabled())
    }
}
