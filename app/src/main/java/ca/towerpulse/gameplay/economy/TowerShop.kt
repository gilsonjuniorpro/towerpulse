package ca.towerpulse.gameplay.economy

import ca.towerpulse.gameplay.tower.TowerInstance
import ca.towerpulse.gameplay.tower.TowerKind

/**
 * Buy / upgrade / sell helpers against a [GoldWallet].
 */
object TowerShop {
    fun buy(wallet: GoldWallet, slotId: String, kind: TowerKind): TowerInstance? {
        if (!wallet.trySpend(kind.cost)) return null
        return TowerInstance(slotId, kind, spentGold = kind.cost)
    }

    fun upgradeCost(rank: Int): Int = 25 + rank * 15

    fun upgrade(wallet: GoldWallet, tower: TowerInstance): TowerInstance? {
        val cost = upgradeCost(tower.upgradeRank)
        if (!wallet.trySpend(cost)) return null
        return tower.withUpgrade(cost)
    }

    fun sell(wallet: GoldWallet, tower: TowerInstance): Int =
        SellRules.sell(wallet, tower.spentGold)
}
