package ca.towerpulse.gameplay.loadout

import ca.towerpulse.gameplay.tower.TowerKind
import org.junit.Assert.assertEquals
import org.junit.Test

class LoadoutFamilyBTest {
    @Test
    fun frost_usesSlow() {
        assertEquals(TowerKind.SLOW, LoadoutFamily.FROST.primary)
    }
}
