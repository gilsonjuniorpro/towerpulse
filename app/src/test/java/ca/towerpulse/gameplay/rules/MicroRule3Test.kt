package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule3Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_3", MicroRule3.ID)
        assertTrue(MicroRule3.enabled())
    }
}
