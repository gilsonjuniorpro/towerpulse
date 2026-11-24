package ca.towerpulse.gameplay.level

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CampaignLevelsTest {
    @Test
    fun registersFifteenLevelsWithWaves() {
        CampaignLevels.registerAll()
        assertEquals(15, LevelCatalog.all().size)
        for (n in 1..15) {
            val level = LevelCatalog.get(n)!!
            assertTrue(level.waveCount >= 3)
        }
    }
}
