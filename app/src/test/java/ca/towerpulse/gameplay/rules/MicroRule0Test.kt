package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule0Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_0", MicroRule0.ID)
        assertTrue(MicroRule0.enabled())
    }
}
