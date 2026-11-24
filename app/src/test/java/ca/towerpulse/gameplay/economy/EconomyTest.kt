package ca.towerpulse.gameplay.economy

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BaseLivesTest {
    @Test
    fun hit_toZero_marksDefeated() {
        val lives = BaseLives(3)
        assertEquals(2, lives.hit())
        assertEquals(1, lives.hit())
        assertEquals(0, lives.hit())
        assertTrue(lives.isDefeated)
        assertEquals(0, lives.hit())
    }

    @Test
    fun heal_raisesRemaining() {
        val lives = BaseLives(2)
        lives.hit()
        assertEquals(2, lives.heal(1, max = 5))
        assertFalse(lives.isDefeated)
    }
}

class GoldWalletTest {
    @Test
    fun trySpend_rejectsInsufficientGold() {
        val wallet = GoldWallet(50)
        assertFalse(wallet.canAfford(75))
        assertFalse(wallet.trySpend(75))
        assertEquals(50, wallet.balance)
    }

    @Test
    fun trySpend_andRefund_roundTrip() {
        val wallet = GoldWallet(100)
        assertTrue(wallet.trySpend(40))
        assertEquals(60, wallet.balance)
        wallet.refund(20)
        assertEquals(80, wallet.balance)
        wallet.earn(5)
        assertEquals(85, wallet.balance)
    }
}
