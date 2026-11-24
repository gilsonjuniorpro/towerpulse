package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule18Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_18", MicroRule18.ID)
        assertTrue(MicroRule18.enabled())
    }
}
