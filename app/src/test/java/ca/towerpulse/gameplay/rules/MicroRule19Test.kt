package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MicroRule19Test {
    @Test fun idAndEnabled() {
        assertEquals("micro_rule_19", MicroRule19.ID)
        assertTrue(MicroRule19.enabled())
    }
}
