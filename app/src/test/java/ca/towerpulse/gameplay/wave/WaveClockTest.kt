package ca.towerpulse.gameplay.wave

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WaveClockTest {
    @Test
    fun advance_atSixtyHz_accumulatesOneSecond() {
        val clock = WaveClock(ticksPerSecond = 60)
        repeat(60) { clock.advance() }
        assertEquals(60L, clock.tickCount)
        assertEquals(1f, clock.elapsedSeconds, 0.0001f)
    }

    @Test
    fun pause_freezesElapsed() {
        val clock = WaveClock(ticksPerSecond = 60)
        clock.advance()
        clock.running = false
        val frozen = clock.elapsedSeconds
        repeat(30) { clock.advance() }
        assertEquals(frozen, clock.elapsedSeconds, 0f)
        assertEquals(1L, clock.tickCount)
    }

    @Test
    fun speedTwo_doublesSimTime() {
        val clock = WaveClock(ticksPerSecond = 60)
        clock.speed = 2f
        repeat(60) { clock.advance() }
        assertEquals(2f, clock.elapsedSeconds, 0.0001f)
    }

    @Test
    fun reset_clearsCounters() {
        val clock = WaveClock()
        repeat(10) { clock.advance() }
        clock.reset()
        assertEquals(0L, clock.tickCount)
        assertEquals(0f, clock.elapsedSeconds, 0f)
        assertTrue(clock.running)
    }
}

class SpawnSchedulerTest {
    @Test
    fun pollDue_releasesInOrderAtFixedTimes() {
        val scheduler = SpawnScheduler(
            listOf(
                SpawnEvent("fast", 0.5f),
                SpawnEvent("tank", 1.0f),
                SpawnEvent("swarm", 1.0f),
            ),
        )
        assertEquals(emptyList<SpawnEvent>(), scheduler.pollDue(0.4f))
        assertEquals(3, scheduler.remaining)

        val first = scheduler.pollDue(0.5f)
        assertEquals(listOf("fast"), first.map { it.enemyKindId })
        assertEquals(2, scheduler.remaining)

        val second = scheduler.pollDue(1.0f)
        assertEquals(listOf("tank", "swarm"), second.map { it.enemyKindId })
        assertTrue(scheduler.isExhausted)
        assertEquals(3, scheduler.releasedCount)
        assertEquals(emptyList<SpawnEvent>(), scheduler.pollDue(99f))
    }

    @Test
    fun unsortedInput_isSortedByTime() {
        val scheduler = SpawnScheduler(
            listOf(
                SpawnEvent("late", 2f),
                SpawnEvent("early", 0.1f),
            ),
        )
        val due = scheduler.pollDue(2f)
        assertEquals(listOf("early", "late"), due.map { it.enemyKindId })
        assertFalse(scheduler.remaining > 0)
    }
}
