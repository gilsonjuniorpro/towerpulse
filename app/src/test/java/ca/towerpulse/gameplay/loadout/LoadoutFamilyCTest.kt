package ca.towerpulse.gameplay.loadout

import ca.towerpulse.gameplay.tower.TowerKind
import org.junit.Assert.assertEquals
import org.junit.Test

class LoadoutFamilyCTest {
    @Test
    fun breach_usesSplash() {
        assertEquals(3, LoadoutFamily.entries.size)
        assertEquals(TowerKind.SPLASH, LoadoutFamily.BREACH.primary)
    }
}
