package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule12Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_12", MicroRule12.ID)
        assertTrue(MicroRule12.enabled())
    }
}
