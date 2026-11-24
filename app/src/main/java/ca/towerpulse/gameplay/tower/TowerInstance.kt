package ca.towerpulse.gameplay.tower

/**
 * Placed tower with upgrade rank and spent gold tracking.
 */
data class TowerInstance(
    val slotId: String,
    val kind: TowerKind,
    val upgradeRank: Int = 0,
    val spentGold: Int = kind.cost,
) {
    init {
        require(upgradeRank >= 0) { "upgradeRank must be non-negative" }
        require(spentGold >= 0) { "spentGold must be non-negative" }
    }

    fun withUpgrade(extraCost: Int): TowerInstance =
        copy(upgradeRank = upgradeRank + 1, spentGold = spentGold + extraCost)
}
