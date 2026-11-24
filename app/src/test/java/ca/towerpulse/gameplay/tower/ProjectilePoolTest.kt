package ca.towerpulse.gameplay.tower

import org.junit.Assert.assertFalse
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class ProjectilePoolTest {
    @Test
    fun recycle_resetsAndReusesInstance() {
        val pool = Projectile.pool()
        val a = pool.obtain()
        a.launch(1f, 2f, 3f, 4f, 5f, "e1")
        assertTrue(a.alive)
        pool.recycle(a)
        assertFalse(a.alive)
        val b = pool.obtain()
        assertSame(a, b)
    }
}
