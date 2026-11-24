package ca.towerpulse.gameplay.economy

import ca.towerpulse.gameplay.tower.TowerKind
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class TowerShopTest {
    @Test
    fun buyUpgradeSell_roundTrip() {
        val wallet = GoldWallet(200)
        val bought = TowerShop.buy(wallet, "a", TowerKind.KINETIC)
        assertNotNull(bought)
        assertEquals(150, wallet.balance)
        val upgraded = TowerShop.upgrade(wallet, bought!!)
        assertNotNull(upgraded)
        assertEquals(1, upgraded!!.upgradeRank)
        val refund = TowerShop.sell(wallet, upgraded)
        assertEquals(SellRules.refundAmount(upgraded.spentGold), refund)
    }

    @Test
    fun buy_failsWhenBroke() {
        assertNull(TowerShop.buy(GoldWallet(10), "a", TowerKind.SPLASH))
    }
}
