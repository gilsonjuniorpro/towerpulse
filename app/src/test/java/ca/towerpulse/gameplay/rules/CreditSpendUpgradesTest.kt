package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CreditSpendUpgradesTest {
    @Test fun idAndEnabled() {
        assertEquals("credit_spend_upgrades", CreditSpendUpgrades.ID)
        assertTrue(CreditSpendUpgrades.enabled())
    }
}
