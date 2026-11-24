package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule29Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_29", MicroRule29.ID)
        assertTrue(MicroRule29.enabled())
    }
}
