package ca.towerpulse.match

import ca.towerpulse.gameplay.combat.AccuracyTracker
import ca.towerpulse.gameplay.combat.ProjectileHit
import ca.towerpulse.gameplay.economy.BaseLives
import ca.towerpulse.gameplay.economy.GoldWallet
import ca.towerpulse.gameplay.enemy.ArmorResist
import ca.towerpulse.gameplay.enemy.EnemyKind
import ca.towerpulse.gameplay.enemy.PathFollower
import ca.towerpulse.gameplay.grid.BuildSlotGrid
import ca.towerpulse.gameplay.meta.StarRating
import ca.towerpulse.gameplay.meta.VictoryCredits
import ca.towerpulse.gameplay.path.EnemyRoute
import ca.towerpulse.gameplay.tower.CombatMath
import ca.towerpulse.gameplay.tower.TargetCandidate
import ca.towerpulse.gameplay.tower.Targeting
import ca.towerpulse.gameplay.tower.TargetingMode
import ca.towerpulse.gameplay.tower.TowerKind
import ca.towerpulse.gameplay.wave.SpawnEvent
import ca.towerpulse.gameplay.wave.SpawnScheduler
import ca.towerpulse.gameplay.wave.WaveClock
import ca.towerpulse.pulse.Updatable
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.sin

/**
 * GL-thread tower defense simulation.
 *
 * Spawns enemies on [route], places towers on [slots], fires projectiles, and
 * reports win/lose. Compose must not mutate this state directly.
 */
class DefenseLoop(
    private val clock: WaveClock,
    private val scheduler: SpawnScheduler,
    private val lives: BaseLives,
    private val gold: GoldWallet,
    private val slots: BuildSlotGrid,
    private val route: EnemyRoute,
    private val startingLives: Int,
    private val totalWaves: Int = 1,
    private val callbacks: Callbacks,
) : Updatable {
    private val enemies = ArrayList<LiveEnemy>()
    private val towers = ArrayList<LiveTower>()
    private val shots = ArrayList<LiveShot>()
    private val accuracy = AccuracyTracker()
    private var nextEnemyId = 1
    private var wavesCleared = 0

    var enemiesAlive: Int = 0
        private set
    var isFinished: Boolean = false
        private set

    val goldBalance: Int get() = gold.balance
    val livesRemaining: Int get() = lives.remaining
    val elapsedSeconds: Float get() = clock.elapsedSeconds
    val placedTowers: Set<String> get() = towers.map { it.slotId }.toSet()
    val enemySnapshot: List<LiveEnemy> get() = enemies.toList()
    val towerSnapshot: List<LiveTower> get() = towers.toList()
    val shotSnapshot: List<LiveShot> get() = shots.filter { it.alive }
    val hud: HudSnapshot
        get() = HudSnapshot(
            gold = gold.balance,
            lives = lives.remaining,
            waveIndex = wavesCleared.coerceAtLeast(0) + if (scheduler.isExhausted) 0 else 1,
            waveCount = totalWaves,
            speed = clock.speed,
            paused = !clock.running,
        )

    fun tryPlaceTower(slotId: String, kind: TowerKind = TowerKind.KINETIC): Boolean {
        if (isFinished) return false
        val slot = slots.slot(slotId) ?: return false
        if (!slots.canPlace(slotId)) return false
        if (!gold.trySpend(kind.cost)) return false
        if (!slots.place(slotId)) {
            gold.refund(kind.cost)
            return false
        }
        towers += LiveTower(
            slotId = slotId,
            kind = kind,
            x = slot.centerX,
            y = slot.centerY,
        )
        callbacks.onTowerPlaced(slotId, kind)
        return true
    }

    /** Compatibility for older tests that pass a raw cost. */
    fun tryPlaceTower(slotId: String, cost: Int): Boolean {
        val kind = TowerKind.entries.firstOrNull { it.cost == cost } ?: TowerKind.KINETIC
        if (kind.cost != cost) {
            // Spend exact cost for legacy tests.
            if (isFinished) return false
            if (!slots.canPlace(slotId)) return false
            if (!gold.trySpend(cost)) return false
            if (!slots.place(slotId)) {
                gold.refund(cost)
                return false
            }
            val slot = slots.slot(slotId)!!
            towers += LiveTower(slotId, TowerKind.KINETIC, slot.centerX, slot.centerY)
            return true
        }
        return tryPlaceTower(slotId, kind)
    }

    override fun update(deltaSeconds: Float) {
        if (isFinished) return
        clock.advance()
        val dt = (1f / DefensePlayfield.TICKS_PER_SECOND) * clock.speed
        if (!clock.running) return

        for (event in scheduler.pollDue(clock.elapsedSeconds)) {
            spawn(event)
        }

        val iterator = enemies.iterator()
        while (iterator.hasNext()) {
            val enemy = iterator.next()
            val slow = if (clock.elapsedSeconds < enemy.slowUntil) 0.55f else 1f
            enemy.follower.speed = enemy.kind.speed * slow
            enemy.follower.update(dt)
            if (enemy.follower.reachedEnd) {
                iterator.remove()
                enemiesAlive = enemies.size
                lives.hit(1)
                callbacks.onEnemyLeaked(enemy)
                if (lives.isDefeated) {
                    finish(victory = false)
                    return
                }
            }
        }
        enemiesAlive = enemies.size

        for (tower in towers) {
            tower.cooldown = (tower.cooldown - dt).coerceAtLeast(0f)
            if (tower.cooldown > 0f) continue
            val candidates = enemies.map {
                TargetCandidate(
                    id = it.id,
                    x = it.follower.posX,
                    y = it.follower.posY,
                    pathProgress = it.follower.waypointIndex.toFloat(),
                    hp = it.hp,
                )
            }
            val target = Targeting.pick(
                TargetingMode.CLOSEST,
                tower.x,
                tower.y,
                tower.kind.range,
                candidates,
            ) ?: continue
            fire(tower, target.id)
            tower.cooldown = tower.kind.fireCooldownSeconds
        }

        val shotIt = shots.iterator()
        while (shotIt.hasNext()) {
            val shot = shotIt.next()
            if (!shot.alive) {
                shotIt.remove()
                continue
            }
            shot.x += shot.vx * dt
            shot.y += shot.vy * dt
            shot.life -= dt
            if (shot.life <= 0f || shot.x !in -40f..(DefensePlayfield.WIDTH + 40f)) {
                shot.alive = false
                shotIt.remove()
                continue
            }
            val hit = enemies.firstOrNull {
                ProjectileHit.overlaps(shot.x, shot.y, 6f, it.follower.posX, it.follower.posY, 14f)
            }
            if (hit != null) {
                accuracy.recordHit()
                applyHit(shot, hit)
                shot.alive = false
                shotIt.remove()
            }
        }

        if (scheduler.isExhausted && enemies.isEmpty() && shots.none { it.alive }) {
            wavesCleared = totalWaves
            finish(victory = true)
        }
    }

    fun setPaused(paused: Boolean) {
        clock.running = !paused
    }

    fun setSpeed(multiplier: Float) {
        clock.speed = multiplier
    }

    /** Test helper: force a leak of the first living enemy. */
    fun leakEnemy(damage: Int = 1) {
        if (isFinished || enemies.isEmpty()) {
            if (enemiesAlive > 0) {
                enemiesAlive -= 1
                lives.hit(damage)
                if (lives.isDefeated) finish(false)
            }
            return
        }
        val enemy = enemies.removeAt(0)
        enemiesAlive = enemies.size
        lives.hit(damage)
        callbacks.onEnemyLeaked(enemy)
        if (lives.isDefeated) finish(false)
    }

    /** Test helper: kill first enemy. */
    fun killEnemy(reward: Int = 0) {
        if (isFinished || enemies.isEmpty()) {
            if (enemiesAlive > 0) {
                enemiesAlive -= 1
                if (reward > 0) gold.earn(reward)
            }
            return
        }
        val enemy = enemies.removeAt(0)
        enemiesAlive = enemies.size
        gold.earn(if (reward > 0) reward else enemy.kind.reward)
        callbacks.onEnemyKilled(enemy)
    }

    private fun spawn(event: SpawnEvent) {
        val kind = EnemyKind.entries.firstOrNull { it.id == event.enemyKindId } ?: EnemyKind.FAST
        val enemy = LiveEnemy(
            id = "e${nextEnemyId++}",
            kind = kind,
            hp = kind.hp,
            follower = PathFollower(route, kind.speed),
        )
        enemies += enemy
        enemiesAlive = enemies.size
        callbacks.onSpawn(event)
        callbacks.onEnemySpawned(enemy)
    }

    private fun fire(tower: LiveTower, targetId: String) {
        val target = enemies.firstOrNull { it.id == targetId } ?: return
        val dx = target.follower.posX - tower.x
        val dy = target.follower.posY - tower.y
        val angle = atan2(dy, dx)
        val speed = 320f
        accuracy.recordShot()
        shots += LiveShot(
            x = tower.x,
            y = tower.y,
            vx = cos(angle) * speed,
            vy = sin(angle) * speed,
            damage = tower.kind.damage,
            splashRadius = tower.kind.splashRadius,
            slowFactor = tower.kind.slowFactor,
            isKinetic = tower.kind == TowerKind.KINETIC,
            life = 2f,
        )
        callbacks.onTowerFired(tower)
    }

    private fun applyHit(shot: LiveShot, primary: LiveEnemy) {
        val victims = if (shot.splashRadius > 0f) {
            enemies.filter {
                hypot(it.follower.posX - primary.follower.posX, it.follower.posY - primary.follower.posY) <=
                    shot.splashRadius
            }
        } else {
            listOf(primary)
        }
        for (enemy in victims) {
            val dist = hypot(enemy.follower.posX - primary.follower.posX, enemy.follower.posY - primary.follower.posY)
            val raw = if (shot.splashRadius > 0f) {
                CombatMath.splashDamageAtDistance(shot.damage, dist, shot.splashRadius)
            } else {
                shot.damage
            }
            val dmg = ArmorResist.apply(raw, enemy.kind.armor, shot.isKinetic)
            enemy.hp -= dmg
            if (shot.slowFactor < 1f) {
                enemy.slowUntil = clock.elapsedSeconds + 1.2f
            }
            if (enemy.hp <= 0f) {
                enemies.remove(enemy)
                enemiesAlive = enemies.size
                gold.earn(enemy.kind.reward)
                callbacks.onEnemyKilled(enemy)
            }
        }
    }

    private fun finish(victory: Boolean) {
        if (isFinished) return
        isFinished = true
        clock.running = false
        val stars = if (victory) {
            StarRating.rate(lives.remaining, startingLives, wavesCleared.coerceAtLeast(1), totalWaves)
        } else {
            0
        }
        val credits = if (victory) VictoryCredits.earn(wavesCleared.coerceAtLeast(1), stars) else 0
        val result = Result(
            victory = victory,
            livesRemaining = lives.remaining,
            gold = gold.balance,
            spawned = nextEnemyId - 1,
            elapsedSeconds = clock.elapsedSeconds,
            stars = stars,
            credits = credits,
            accuracy = accuracy.ratio,
            wavesCleared = if (victory) totalWaves else wavesCleared,
        )
        if (victory) callbacks.onVictory(result) else callbacks.onDefeat(result)
    }

    data class LiveEnemy(
        val id: String,
        val kind: EnemyKind,
        var hp: Float,
        val follower: PathFollower,
        var slowUntil: Float = 0f,
    )

    data class LiveTower(
        val slotId: String,
        val kind: TowerKind,
        val x: Float,
        val y: Float,
        var cooldown: Float = 0f,
    )

    data class LiveShot(
        var x: Float,
        var y: Float,
        var vx: Float,
        var vy: Float,
        val damage: Float,
        val splashRadius: Float,
        val slowFactor: Float,
        val isKinetic: Boolean,
        var life: Float,
        var alive: Boolean = true,
    )

    data class Result(
        val victory: Boolean,
        val livesRemaining: Int,
        val gold: Int,
        val spawned: Int,
        val elapsedSeconds: Float,
        val stars: Int = 0,
        val credits: Int = 0,
        val accuracy: Float = 0f,
        val wavesCleared: Int = 0,
    )

    interface Callbacks {
        fun onSpawn(event: SpawnEvent) {}
        fun onEnemySpawned(enemy: LiveEnemy) {}
        fun onEnemyKilled(enemy: LiveEnemy) {}
        fun onEnemyLeaked(enemy: LiveEnemy) {}
        fun onTowerPlaced(slotId: String, kind: TowerKind) {}
        fun onTowerFired(tower: LiveTower) {}
        fun onVictory(result: Result)
        fun onDefeat(result: Result)
    }
}
