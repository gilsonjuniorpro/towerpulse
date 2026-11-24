package ca.towerpulse.gameplay.enemy

import org.junit.Assert.assertTrue
import org.junit.Test

class BossBehaviorTest {
    @Test fun threatPositive() {
        assertTrue(BossBehavior.threatScore(400f, 22f) > 0f)
    }
}
