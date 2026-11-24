package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule21Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_21", MicroRule21.ID)
        assertTrue(MicroRule21.enabled())
    }
}
