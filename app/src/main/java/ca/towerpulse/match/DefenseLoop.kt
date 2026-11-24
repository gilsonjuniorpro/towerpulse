package ca.towerpulse.match

import ca.towerpulse.gameplay.economy.BaseLives
import ca.towerpulse.gameplay.economy.GoldWallet
import ca.towerpulse.gameplay.grid.BuildSlotGrid
import ca.towerpulse.gameplay.wave.SpawnEvent
import ca.towerpulse.gameplay.wave.SpawnScheduler
import ca.towerpulse.gameplay.wave.WaveClock
import ca.towerpulse.pulse.Updatable

/**
 * GL-thread defense simulation stub.
 *
 * Advances [clock], releases spawns, and tracks win/lose. Later slices add
 * enemies, towers, and projectiles here — Compose must not mutate this state.
 *
 * @param clock FixedStep-driven match clock
 * @param scheduler wave spawn queue
 * @param lives base hit points
 * @param gold match wallet
 * @param callbacks host activity
 */
class DefenseLoop(
    private val clock: WaveClock,
    private val scheduler: SpawnScheduler,
    private val lives: BaseLives,
    private val gold: GoldWallet,
    private val slots: BuildSlotGrid = BuildSlotGrid(emptyList()),
    private val callbacks: Callbacks,
) : Updatable {
    /** Released spawn events this match (for tests / HUD). */
    private val spawned = ArrayList<SpawnEvent>()

    /** Enemies still alive on the path (stub count). */
    var enemiesAlive: Int = 0
        private set

    /** True after victory or defeat is reported. */
    var isFinished: Boolean = false
        private set


    private val towerSlots = linkedSetOf<String>()

    /** Slot ids that currently hold a tower. */
    val placedTowers: Set<String> get() = towerSlots.toSet()

    /**
     * Places a tower on [slotId] if free and [cost] is affordable.
     *
     * @return false when invalid, occupied, or insufficient gold
     */
    fun tryPlaceTower(slotId: String, cost: Int): Boolean {
        if (isFinished) return false
        if (!slots.canPlace(slotId)) return false
        if (!gold.trySpend(cost)) return false
        if (!slots.place(slotId)) {
            gold.refund(cost)
            return false
        }
        towerSlots += slotId
        return true
    }

    /** Snapshot for HUD / tests. */
    val goldBalance: Int get() = gold.balance

    /** Snapshot for HUD / tests. */
    val livesRemaining: Int get() = lives.remaining

    /** Simulation seconds. */
    val elapsedSeconds: Float get() = clock.elapsedSeconds

    override fun update(deltaSeconds: Float) {
        if (isFinished) return
        clock.advance()
        val due = scheduler.pollDue(clock.elapsedSeconds)
        for (event in due) {
            spawned += event
            enemiesAlive += 1
            callbacks.onSpawn(event)
        }
        if (lives.isDefeated) {
            finish(victory = false)
            return
        }
        if (scheduler.isExhausted && enemiesAlive == 0 && spawned.isNotEmpty()) {
            finish(victory = true)
        }
    }

    /**
     * Stub: an enemy reached the base.
     *
     * @param damage lives to remove
     */
    fun leakEnemy(damage: Int = 1) {
        if (isFinished || enemiesAlive <= 0) return
        enemiesAlive -= 1
        lives.hit(damage)
        if (lives.isDefeated) finish(victory = false)
    }

    /**
     * Stub: an enemy was destroyed for [reward] gold.
     *
     * @param reward gold earned
     */
    fun killEnemy(reward: Int = 0) {
        if (isFinished || enemiesAlive <= 0) return
        enemiesAlive -= 1
        if (reward > 0) gold.earn(reward)
    }

    /** Pause / resume simulation clock (HUD speed stays). */
    fun setPaused(paused: Boolean) {
        clock.running = !paused
    }

    /** Sets clock speed multiplier (1 or 2). */
    fun setSpeed(multiplier: Float) {
        clock.speed = multiplier
    }

    private fun finish(victory: Boolean) {
        if (isFinished) return
        isFinished = true
        clock.running = false
        val result = Result(
            victory = victory,
            livesRemaining = lives.remaining,
            gold = gold.balance,
            spawned = spawned.size,
            elapsedSeconds = clock.elapsedSeconds,
        )
        if (victory) callbacks.onVictory(result) else callbacks.onDefeat(result)
    }

    /** Match end payload. */
    data class Result(
        val victory: Boolean,
        val livesRemaining: Int,
        val gold: Int,
        val spawned: Int,
        val elapsedSeconds: Float,
    )

    /** Host hooks. */
    interface Callbacks {
        /** A spawn event became due. */
        fun onSpawn(event: SpawnEvent) {}

        /** All waves cleared with lives left. */
        fun onVictory(result: Result)

        /** Base lives reached zero. */
        fun onDefeat(result: Result)
    }
}
