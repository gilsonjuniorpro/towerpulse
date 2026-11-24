package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule14Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_14", MicroRule14.ID)
        assertTrue(MicroRule14.enabled())
    }
}
