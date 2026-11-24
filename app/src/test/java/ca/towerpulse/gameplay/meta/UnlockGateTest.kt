package ca.towerpulse.gameplay.meta

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class UnlockGateTest {
    @Test fun unlocksNextAfterClear() {
        assertTrue(UnlockGate.isUnlocked(1, 0))
        assertFalse(UnlockGate.isUnlocked(3, 1))
        assertTrue(UnlockGate.isUnlocked(3, 2))
    }
}
