package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule32Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_32", MicroRule32.ID)
        assertTrue(MicroRule32.enabled())
    }
}
