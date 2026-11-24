package ca.towerpulse.gameplay.enemy

import org.junit.Assert.assertEquals
import org.junit.Test

class SwarmPackTest {
    @Test fun spreadsAlongX() {
        assertEquals(3, SwarmPack.offsets(3).size)
        assertEquals(24f, SwarmPack.offsets(3)[2].first, 0f)
    }
}
