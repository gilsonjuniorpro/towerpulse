package ca.towerpulse.gameplay.enemy

import org.junit.Assert.assertEquals
import org.junit.Test

class ArmorResistTest {
    @Test fun kineticReduced() {
        assertEquals(5.5f, ArmorResist.apply(10f, 0.45f, true), 0.001f)
        assertEquals(10f, ArmorResist.apply(10f, 0.45f, false), 0.001f)
    }
}
