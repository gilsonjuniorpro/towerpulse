package ca.towerpulse.gameplay.economy

import org.junit.Assert.assertEquals
import org.junit.Test

class SellRulesTest {
    @Test
    fun refundAmount_appliesDefaultRate() {
        assertEquals(70, SellRules.refundAmount(100))
        assertEquals(0, SellRules.refundAmount(0))
        assertEquals(35, SellRules.refundAmount(50))
    }

    @Test
    fun sell_creditsWallet() {
        val wallet = GoldWallet(10)
        val credited = SellRules.sell(wallet, spentGold = 100)
        assertEquals(70, credited)
        assertEquals(80, wallet.balance)
    }
}
