package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SkinEquipTest {
    @Test fun idAndEnabled() {
        assertEquals("skin_equip", SkinEquip.ID)
        assertTrue(SkinEquip.enabled())
    }
}
