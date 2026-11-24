package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule6Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_6", MicroRule6.ID)
        assertTrue(MicroRule6.enabled())
    }
}
