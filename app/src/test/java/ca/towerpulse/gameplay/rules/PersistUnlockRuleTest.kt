package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PersistUnlockRuleTest {
    @Test fun idAndEnabled() {
        assertEquals("persist_unlock_rule", PersistUnlockRule.ID)
        assertTrue(PersistUnlockRule.enabled())
    }
}
