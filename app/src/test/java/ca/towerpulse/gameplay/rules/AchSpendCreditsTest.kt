package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AchSpendCreditsTest {
    @Test fun idAndEnabled() {
        assertEquals("ach_spend_credits", AchSpendCredits.ID)
        assertTrue(AchSpendCredits.enabled())
    }
}
