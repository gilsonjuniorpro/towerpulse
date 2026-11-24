package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ComposeCreditsBankTest {
    @Test fun idAndEnabled() {
        assertEquals("compose_credits_bank", ComposeCreditsBank.ID)
        assertTrue(ComposeCreditsBank.enabled())
    }
}
