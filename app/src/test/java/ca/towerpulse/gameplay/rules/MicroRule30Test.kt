package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule30Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_30", MicroRule30.ID)
        assertTrue(MicroRule30.enabled())
    }
}
