package ca.towerpulse.match

import android.graphics.Color as AndroidColor
import android.graphics.Typeface
import android.util.TypedValue
import android.view.Gravity
import android.view.View
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import ca.towerpulse.gameplay.economy.BaseLives
import ca.towerpulse.gameplay.economy.GoldWallet
import ca.towerpulse.gameplay.tower.TowerKind
import ca.towerpulse.gameplay.wave.SpawnEvent
import ca.towerpulse.gameplay.wave.SpawnScheduler
import ca.towerpulse.gameplay.wave.WaveClock
import ca.towerpulse.pulse.Pulse
import ca.towerpulse.pulse.android.PulseActivity
import ca.towerpulse.pulse.android.PulseView
import ca.towerpulse.pulse.config.Layout
import ca.towerpulse.pulse.config.PulseSettings
import ca.towerpulse.pulse.config.ResolutionFit
import ca.towerpulse.pulse.input.BoundingBoxHotspot
import ca.towerpulse.pulse.input.Pointer
import ca.towerpulse.pulse.loop.FixedStep
import ca.towerpulse.pulse.math.BoundingBox
import ca.towerpulse.pulse.math.RgbaColor
import ca.towerpulse.pulse.view.Camera
import ca.towerpulse.pulse.world.Rectangle
import ca.towerpulse.pulse.world.Stage

/**
 * Playable Pulse host for tower defense matches.
 *
 * Letterboxed 800×480, FixedStep 60, palette to pick tower kind, tap pads to build.
 */
class PulseDefenseActivity : PulseActivity() {
    private lateinit var loop: DefenseLoop
    private lateinit var stage: Stage
    private lateinit var hudGold: TextView
    private lateinit var hudLives: TextView
    private lateinit var hudWave: TextView
    private lateinit var hudHint: TextView
    private lateinit var btnPause: TextView
    private lateinit var btnSpeed: TextView
    private val paletteButtons = LinkedHashMap<TowerKind, TextView>()
    private val enemyNodes = HashMap<String, Rectangle>()
    private val towerNodes = HashMap<String, Rectangle>()
    private val shotNodes = ArrayList<Rectangle>()
    private var selectedKind: TowerKind = TowerKind.KINETIC
    private var paused = false
    private var speed = 1f

    override fun onBoot(): Pulse =
        Pulse(
            PulseSettings(
                camera = Camera(0f, 0f, DefensePlayfield.WIDTH, DefensePlayfield.HEIGHT),
                resolutionFit = ResolutionFit.Letterbox(
                    DefensePlayfield.WIDTH,
                    DefensePlayfield.HEIGHT,
                ),
                layout = Layout.Landscape,
                stepper = FixedStep(DefensePlayfield.TICKS_PER_SECOND),
            ),
        )

    override fun wrapContent(surface: PulseView): View {
        val root = FrameLayout(this)
        root.addView(
            surface,
            FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT,
            ),
        )
        val hud = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(14), dp(10), dp(14), dp(10))
            setBackgroundColor(0xE6080D18.toInt())
        }
        hudGold = metricChip("GOLD 0", "#FFB020")
        hudLives = metricChip("LIVES 20", "#FF4D6A")
        hudWave = metricChip("WAVE 1", "#3DDCFF")
        hudHint = hudLabel("TAP PADS · KINETIC").apply {
            setTextColor(AndroidColor.parseColor("#9BB0C9"))
        }
        btnPause = actionChip("PAUSE") { togglePause() }
        btnSpeed = actionChip("1x") { cycleSpeed() }
        hud.addView(hudGold)
        hud.addView(chipGap())
        hud.addView(hudLives)
        hud.addView(chipGap())
        hud.addView(hudWave)
        hud.addView(space())
        hud.addView(hudHint)
        hud.addView(chipGap())
        hud.addView(btnPause)
        hud.addView(chipGap())
        hud.addView(btnSpeed)
        root.addView(
            hud,
            FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.WRAP_CONTENT,
                Gravity.TOP,
            ),
        )

        val palette = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(dp(14), dp(12), dp(14), dp(14))
            setBackgroundColor(0xF0080D18.toInt())
            gravity = Gravity.CENTER
        }
        for (kind in TowerKind.entries) {
            val chip = actionChip("${kind.displayName.uppercase()}  ·  ${kind.cost}") {
                selectedKind = kind
                refreshPalette()
                hudHint.text = "TAP PADS · ${kind.displayName.uppercase()}"
            }
            paletteButtons[kind] = chip
            palette.addView(chip)
            palette.addView(chipGap())
        }
        refreshPalette()
        root.addView(
            palette,
            FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.WRAP_CONTENT,
                Gravity.BOTTOM,
            ),
        )
        return root
    }

    override fun onStage(): Stage {
        stage = Stage()
        // Playfield ink
        stage += Rectangle(
            DefensePlayfield.WIDTH,
            DefensePlayfield.HEIGHT,
            RgbaColor(0.04f, 0.07f, 0.12f, 1f),
        )
        // Path ribbon
        val route = MatchBattlefield.route()
        for (i in 0 until route.waypoints.lastIndex) {
            val a = route.waypoints[i]
            val b = route.waypoints[i + 1]
            val midX = (a.x + b.x) * 0.5f
            val midY = (a.y + b.y) * 0.5f
            val w = kotlin.math.hypot(b.x - a.x, b.y - a.y).coerceAtLeast(24f)
            val ribbon = Rectangle(w, 28f, RgbaColor(0.12f, 0.18f, 0.28f, 1f))
            ribbon.setPosition(midX - w * 0.5f, midY - 14f)
            stage += ribbon
        }
        // Base portal
        val base = Rectangle(36f, 72f, RgbaColor(1f, 0.69f, 0.13f, 1f))
        base.setPosition(MatchBattlefield.BASE_X - 18f, MatchBattlefield.PATH_Y - 36f)
        stage += base

        val slots = MatchBattlefield.slots()
        for (slot in slots.all) {
            val pad = Rectangle(slot.width, slot.height, RgbaColor(0.18f, 0.28f, 0.38f, 1f))
            pad.setPosition(slot.worldX, slot.worldY)
            stage += pad
            stage.addHotspot(
                BoundingBoxHotspot(
                    BoundingBox(slot.worldX, slot.worldY, slot.width, slot.height),
                ) { pointer ->
                    if (pointer.kind == Pointer.Kind.Down) {
                        loop.tryPlaceTower(slot.id, selectedKind)
                        true
                    } else {
                        false
                    }
                },
            )
        }

        val level = intent?.getIntExtra(EXTRA_LEVEL, 1) ?: 1
        val schedule = levelSchedule(level)
        val clock = WaveClock(DefensePlayfield.TICKS_PER_SECOND)
        val startingLives = 20
        loop = DefenseLoop(
            clock = clock,
            scheduler = SpawnScheduler(schedule),
            lives = BaseLives(startingLives),
            gold = GoldWallet(150),
            slots = slots,
            route = route,
            startingLives = startingLives,
            totalWaves = 1,
            callbacks = object : DefenseLoop.Callbacks {
                override fun onEnemySpawned(enemy: DefenseLoop.LiveEnemy) {
                    val node = Rectangle(22f, 22f, colorFor(enemy.kind.id))
                    node.setPosition(enemy.follower.posX - 11f, enemy.follower.posY - 11f)
                    enemyNodes[enemy.id] = node
                    stage += node
                }

                override fun onEnemyKilled(enemy: DefenseLoop.LiveEnemy) {
                    enemyNodes.remove(enemy.id)?.let { stage.detach(it) }
                }

                override fun onEnemyLeaked(enemy: DefenseLoop.LiveEnemy) {
                    enemyNodes.remove(enemy.id)?.let { stage.detach(it) }
                }

                override fun onTowerPlaced(slotId: String, kind: TowerKind) {
                    val slot = slots.slot(slotId) ?: return
                    val node = Rectangle(36f, 36f, colorForTower(kind))
                    node.setPosition(slot.centerX - 18f, slot.centerY - 18f)
                    towerNodes[slotId] = node
                    stage += node
                    refreshHud()
                }

                override fun onVictory(result: DefenseLoop.Result) {
                    runOnUiThread {
                        hudHint.text = "VICTORY ★${result.stars} +${result.credits}"
                        setResult(
                            RESULT_OK,
                            intent.putExtra(EXTRA_VICTORY, true)
                                .putExtra(EXTRA_STARS, result.stars)
                                .putExtra(EXTRA_CREDITS, result.credits)
                                .putExtra(EXTRA_LEVEL, level),
                        )
                        hudHint.postDelayed({ finish() }, 1600L)
                    }
                }

                override fun onDefeat(result: DefenseLoop.Result) {
                    runOnUiThread {
                        hudHint.text = "DEFEAT"
                        setResult(
                            RESULT_CANCELED,
                            intent.putExtra(EXTRA_VICTORY, false)
                                .putExtra(EXTRA_STARS, 0)
                                .putExtra(EXTRA_CREDITS, 0)
                                .putExtra(EXTRA_LEVEL, level),
                        )
                        hudHint.postDelayed({ finish() }, 1600L)
                    }
                }
            },
        )
        pulse.addSystem(
            ca.towerpulse.pulse.Updatable {
                syncVisuals()
                runOnUiThread { refreshHud() }
            },
        )
        pulse.addSystem(loop)
        return stage
    }

    private fun syncVisuals() {
        if (!::loop.isInitialized) return
        for (enemy in loop.enemySnapshot) {
            enemyNodes[enemy.id]?.setPosition(enemy.follower.posX - 11f, enemy.follower.posY - 11f)
        }
        // Clear stale enemy nodes
        val liveIds = loop.enemySnapshot.map { it.id }.toSet()
        val stale = enemyNodes.keys.filter { it !in liveIds }
        for (id in stale) {
            enemyNodes.remove(id)?.let { stage.detach(it) }
        }
        // Shots: rebuild simple markers
        for (node in shotNodes) stage.detach(node)
        shotNodes.clear()
        for (shot in loop.shotSnapshot) {
            val node = Rectangle(8f, 8f, RgbaColor(0.24f, 0.86f, 1f, 1f))
            node.setPosition(shot.x - 4f, shot.y - 4f)
            shotNodes += node
            stage += node
        }
    }

    private fun refreshHud() {
        if (!::loop.isInitialized) return
        val h = loop.hud
        hudGold.text = "GOLD ${h.gold}"
        hudLives.text = "LIVES ${h.lives}"
        hudWave.text = "WAVE ${h.waveIndex}/${h.waveCount}"
        if (::btnPause.isInitialized) {
            btnPause.text = if (paused) "RESUME" else "PAUSE"
        }
        if (::btnSpeed.isInitialized) {
            btnSpeed.text = "${speed.toInt()}x"
        }
    }

    private fun togglePause() {
        if (!::loop.isInitialized || loop.isFinished) return
        paused = !paused
        loop.setPaused(paused)
        refreshHud()
    }

    private fun cycleSpeed() {
        if (!::loop.isInitialized || loop.isFinished) return
        speed = when (speed) {
            1f -> 2f
            2f -> 3f
            else -> 1f
        }
        loop.setSpeed(speed)
        refreshHud()
    }

    private fun refreshPalette() {
        for ((kind, chip) in paletteButtons) {
            val selected = kind == selectedKind
            chip.setBackgroundColor(if (selected) 0xFF163447.toInt() else 0xFF101A2C.toInt())
            chip.setTextColor(
                AndroidColor.parseColor(if (selected) "#3DDCFF" else "#9BB0C9"),
            )
            chip.alpha = if (selected) 1f else 0.82f
        }
    }

    private fun actionChip(label: String, onClick: () -> Unit): TextView =
        hudLabel(label).apply {
            setPadding(dp(14), dp(8), dp(14), dp(8))
            setBackgroundColor(0xFF101A2C.toInt())
            setOnClickListener { onClick() }
        }

    private fun metricChip(label: String, colorHex: String): TextView =
        hudLabel(label).apply {
            setTextColor(AndroidColor.parseColor(colorHex))
            setPadding(dp(10), dp(4), dp(10), dp(4))
            setBackgroundColor(0xFF101A2C.toInt())
        }

    private fun chipGap(): View =
        View(this).apply {
            layoutParams = LinearLayout.LayoutParams(dp(8), 1)
        }

    private fun levelSchedule(level: Int): List<SpawnEvent> {
        val events = ArrayList<SpawnEvent>()
        var t = 0.8f
        val packs = when {
            level <= 3 -> listOf("fast", "swarm", "fast", "tank", "swarm", "fast", "armored")
            level <= 8 -> listOf("fast", "swarm", "tank", "swarm", "armored", "fast", "tank", "swarm", "boss")
            else -> listOf("swarm", "fast", "tank", "armored", "swarm", "fast", "tank", "armored", "boss", "swarm")
        }
        for (id in packs) {
            events += SpawnEvent(id, t)
            t += if (id == "boss") 2.2f else 1.1f
        }
        return events
    }

    private fun colorFor(kindId: String): RgbaColor = when (kindId) {
        "tank" -> RgbaColor(0.75f, 0.35f, 0.2f, 1f)
        "fast" -> RgbaColor(0.3f, 0.85f, 0.55f, 1f)
        "swarm" -> RgbaColor(0.55f, 0.7f, 0.2f, 1f)
        "armored" -> RgbaColor(0.55f, 0.55f, 0.7f, 1f)
        "boss" -> RgbaColor(0.9f, 0.2f, 0.35f, 1f)
        else -> RgbaColor(0.8f, 0.8f, 0.8f, 1f)
    }

    private fun colorForTower(kind: TowerKind): RgbaColor = when (kind) {
        TowerKind.KINETIC -> RgbaColor(0.24f, 0.86f, 1f, 1f)
        TowerKind.SLOW -> RgbaColor(0.45f, 0.7f, 1f, 1f)
        TowerKind.SPLASH -> RgbaColor(1f, 0.55f, 0.2f, 1f)
    }

    private fun hudLabel(text: String): TextView =
        TextView(this).apply {
            this.text = text
            setTextColor(AndroidColor.parseColor("#3DDCFF"))
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f)
            typeface = Typeface.MONOSPACE
            setPadding(dp(8), 0, dp(8), 0)
        }

    private fun space(): View =
        View(this).apply {
            layoutParams = LinearLayout.LayoutParams(0, 1, 1f)
        }

    private fun dp(value: Int): Int =
        TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            value.toFloat(),
            resources.displayMetrics,
        ).toInt()

    companion object {
        const val EXTRA_LEVEL = "level"
        const val EXTRA_VICTORY = "victory"
        const val EXTRA_STARS = "stars"
        const val EXTRA_CREDITS = "credits"
    }
}
