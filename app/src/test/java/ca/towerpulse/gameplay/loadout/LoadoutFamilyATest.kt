package ca.towerpulse.gameplay.loadout

import ca.towerpulse.gameplay.tower.TowerKind
import org.junit.Assert.assertEquals
import org.junit.Test

class LoadoutFamilyATest {
    @Test
    fun aegis_usesKinetic() {
        assertEquals("aegis", LoadoutFamily.AEGIS.id)
        assertEquals(TowerKind.KINETIC, LoadoutFamily.AEGIS.primary)
    }
}
