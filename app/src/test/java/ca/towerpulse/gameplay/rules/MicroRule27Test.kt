package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule27Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_27", MicroRule27.ID)
        assertTrue(MicroRule27.enabled())
    }
}
