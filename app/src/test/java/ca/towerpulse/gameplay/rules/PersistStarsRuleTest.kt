package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PersistStarsRuleTest {
    @Test fun idAndEnabled() {
        assertEquals("persist_stars_rule", PersistStarsRule.ID)
        assertTrue(PersistStarsRule.enabled())
    }
}
