package ca.towerpulse.gameplay.tower

import org.junit.Assert.assertEquals
import org.junit.Test

class TowerInstanceTest {
    @Test
    fun withUpgrade_bumpsRankAndSpent() {
        val tower = TowerInstance("a", TowerKind.KINETIC)
        val upgraded = tower.withUpgrade(25)
        assertEquals(1, upgraded.upgradeRank)
        assertEquals(TowerKind.KINETIC.cost + 25, upgraded.spentGold)
    }
}
