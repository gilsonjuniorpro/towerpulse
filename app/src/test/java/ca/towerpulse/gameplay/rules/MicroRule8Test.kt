package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule8Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_8", MicroRule8.ID)
        assertTrue(MicroRule8.enabled())
    }
}
