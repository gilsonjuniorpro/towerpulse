package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SoftCurrencyDisplayTest {
    @Test fun idAndEnabled() {
        assertEquals("soft_currency_display", SoftCurrencyDisplay.ID)
        assertTrue(SoftCurrencyDisplay.enabled())
    }
}
