package ca.towerpulse.gameplay.enemy

import org.junit.Assert.assertFalse
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class EnemyPoolTest {
    @Test
    fun recycle_onDeath() {
        val pool = EnemyActor.pool()
        val a = pool.obtain()
        a.spawn("e1", EnemyKind.FAST, 1f, 2f)
        assertTrue(a.alive)
        pool.recycle(a)
        assertFalse(a.alive)
        assertSame(a, pool.obtain())
    }
}
