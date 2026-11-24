package ca.towerpulse.gameplay.wave

/**
 * Fixed-step match clock for wave timing.
 *
 * Advance only from the GL / defense loop. [speed] scales simulated time
 * (1 = realtime at [ticksPerSecond], 2 = double speed).
 *
 * @param ticksPerSecond simulation rate (Pulse uses 60)
 */
class WaveClock(
    private val ticksPerSecond: Int = 60,
) {
    init {
        require(ticksPerSecond > 0) { "ticksPerSecond must be positive" }
    }

    /** Elapsed simulation seconds since reset. */
    var elapsedSeconds: Float = 0f
        private set

    /** Total FixedStep ticks since reset. */
    var tickCount: Long = 0L
        private set

    /** When false, [advance] is a no-op (pause). */
    var running: Boolean = true

    /** Speed multiplier (x1 / x2). Must be > 0. */
    var speed: Float = 1f
        set(value) {
            require(value > 0f) { "speed must be positive" }
            field = value
        }

    private val secondsPerTick: Float get() = 1f / ticksPerSecond

    /** Advances one FixedStep tick when [running]. */
    fun advance() {
        if (!running) return
        tickCount += 1
        elapsedSeconds += secondsPerTick * speed
    }

    /** Clears elapsed time and tick count; does not change [running] or [speed]. */
    fun reset() {
        elapsedSeconds = 0f
        tickCount = 0L
    }
}

/**
 * One enemy spawn entry in a wave queue.
 *
 * @property enemyKindId catalog key
 * @property spawnAtSeconds simulation time when this spawn becomes due
 */
data class SpawnEvent(
    val enemyKindId: String,
    val spawnAtSeconds: Float,
)

/**
 * Ordered spawn queue driven by [WaveClock.elapsedSeconds].
 *
 * @param events must be sorted by [SpawnEvent.spawnAtSeconds] ascending
 */
class SpawnScheduler(
    events: List<SpawnEvent>,
) {
    private val queue = ArrayDeque(events.sortedBy { it.spawnAtSeconds })
    private val emitted = ArrayList<SpawnEvent>()

    /** Spawns not yet released. */
    val remaining: Int get() = queue.size

    /** Spawns already released. */
    val releasedCount: Int get() = emitted.size

    /** True when every scheduled spawn has been released. */
    val isExhausted: Boolean get() = queue.isEmpty()

    /**
     * Releases every event with `spawnAtSeconds <= elapsedSeconds`.
     *
     * @param elapsedSeconds from [WaveClock]
     * @return newly due events in schedule order
     */
    fun pollDue(elapsedSeconds: Float): List<SpawnEvent> {
        if (queue.isEmpty()) return emptyList()
        val due = ArrayList<SpawnEvent>()
        while (queue.isNotEmpty() && queue.first().spawnAtSeconds <= elapsedSeconds) {
            val event = queue.removeFirst()
            emitted += event
            due += event
        }
        return due
    }
}
