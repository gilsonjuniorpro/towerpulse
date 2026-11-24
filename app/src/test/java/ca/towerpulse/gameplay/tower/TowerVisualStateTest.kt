package ca.towerpulse.gameplay.tower

import org.junit.Assert.assertEquals
import org.junit.Test

class TowerVisualStateTest {
    @Test
    fun hasIdleAttackUpgrade() {
        assertEquals(3, TowerVisualState.entries.size)
    }
}
