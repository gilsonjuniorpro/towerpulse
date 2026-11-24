package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule4Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_4", MicroRule4.ID)
        assertTrue(MicroRule4.enabled())
    }
}
