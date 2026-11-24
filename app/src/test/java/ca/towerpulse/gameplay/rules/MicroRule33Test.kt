package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule33Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_33", MicroRule33.ID)
        assertTrue(MicroRule33.enabled())
    }
}
