package ca.towerpulse.match

import android.graphics.Color as AndroidColor
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.util.TypedValue
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.animation.OvershootInterpolator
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
import ca.towerpulse.pulse.Updatable
import ca.towerpulse.pulse.android.PulseActivity
import ca.towerpulse.pulse.android.PulseView
import ca.towerpulse.pulse.config.Layout
import ca.towerpulse.pulse.config.PulseSettings
import ca.towerpulse.pulse.config.ResolutionFit
import ca.towerpulse.pulse.input.BoundingBoxHotspot
import ca.towerpulse.pulse.input.Pointer
import ca.towerpulse.pulse.loop.FixedStep
import ca.towerpulse.pulse.math.BoundingBox
import ca.towerpulse.pulse.view.Camera
import ca.towerpulse.pulse.world.Stage

/**
 * Playable Pulse host for tower defense matches.
 *
 * Letterboxed 800×480, FixedStep 60. [BattlefieldRenderer] draws the playfield; a floating
 * native HUD (stat pills, round controls, tower cards, result sheet) sits on top.
 */
class PulseDefenseActivity : PulseActivity() {
    private lateinit var loop: DefenseLoop
    private lateinit var stage: Stage
    private lateinit var renderer: BattlefieldRenderer
    private lateinit var root: FrameLayout
    private lateinit var hudGold: TextView
    private lateinit var hudLives: TextView
    private lateinit var hudWave: TextView
    private lateinit var hudHint: TextView
    private lateinit var btnPause: TextView
    private lateinit var btnSpeed: TextView
    private val paletteCards = LinkedHashMap<TowerKind, LinearLayout>()
    private var selectedKind: TowerKind = TowerKind.KINETIC
    private var paused = false
    private var speed = 1f
    private var lastHud: HudSnapshot? = null
    private var resultShown = false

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

    // ---- native HUD ----------------------------------------------------------------------

    override fun wrapContent(surface: PulseView): View {
        root = FrameLayout(this).apply { setBackgroundColor(Palette.Ink.argb) }
        root.addView(surface, matchParent())

        // Top bar: stats left, hint center, controls right. Fades into the playfield.
        val top = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(16), dp(10), dp(16), dp(18))
            background = GradientDrawable(
                GradientDrawable.Orientation.TOP_BOTTOM,
                intArrayOf(0xE6070A14.toInt(), 0x00070A14),
            )
        }
        hudGold = statPill(top, "◆", Palette.Amber.argb)
        top.addView(gap(8))
        hudLives = statPill(top, "\u2665\uFE0E", Palette.Danger.argb)
        top.addView(gap(8))
        hudWave = statPill(top, "≋", Palette.Cyan.argb)
        top.addView(flex())
        hudHint = TextView(this).apply {
            setTextColor(0xB39BB0C9.toInt())
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f)
            typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
            letterSpacing = 0.04f
        }
        top.addView(hudHint)
        top.addView(flex())
        btnSpeed = roundButton("1×") { cycleSpeed() }
        top.addView(btnSpeed)
        top.addView(gap(8))
        btnPause = roundButton("❚❚") { togglePause() }
        top.addView(btnPause)
        root.addView(top, FrameLayout.LayoutParams(-1, -2, Gravity.TOP))

        // Bottom dock: tower cards.
        val dockWrap = FrameLayout(this).apply {
            setPadding(0, dp(18), 0, dp(12))
            background = GradientDrawable(
                GradientDrawable.Orientation.BOTTOM_TOP,
                intArrayOf(0xE6070A14.toInt(), 0x00070A14),
            )
        }
        val dock = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(dp(8), dp(6), dp(8), dp(6))
            background = glass(radius = 22f)
        }
        TowerKind.entries.forEachIndexed { index, kind ->
            if (index > 0) dock.addView(gap(6))
            val card = towerCard(kind)
            paletteCards[kind] = card
            dock.addView(card)
        }
        dockWrap.addView(dock, FrameLayout.LayoutParams(-2, -2, Gravity.CENTER_HORIZONTAL))
        root.addView(dockWrap, FrameLayout.LayoutParams(-1, -2, Gravity.BOTTOM))
        // Keep HUD clear of system bars / gesture area / cutouts.
        root.setOnApplyWindowInsetsListener { _, insets ->
            val bars = androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(insets)
                .getInsets(
                    androidx.core.view.WindowInsetsCompat.Type.systemBars() or
                        androidx.core.view.WindowInsetsCompat.Type.displayCutout(),
                )
            top.setPadding(dp(16) + bars.left, dp(10) + bars.top, dp(16) + bars.right, dp(18))
            dockWrap.setPadding(0, dp(18), 0, dp(12) + bars.bottom)
            insets
        }

        updateHint()
        refreshPalette(force = true)
        return root
    }

    private fun statPill(parent: LinearLayout, glyph: String, accent: Int): TextView {
        val pill = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(6), dp(5), dp(14), dp(5))
            background = glass(radius = 999f)
        }
        val badge = TextView(this).apply {
            text = glyph
            gravity = Gravity.CENTER
            setTextColor(accent)
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f)
            background = GradientDrawable().apply {
                shape = GradientDrawable.OVAL
                setColor(withAlpha(accent, 0x2E))
            }
        }
        pill.addView(badge, LinearLayout.LayoutParams(dp(24), dp(24)))
        pill.addView(gap(8))
        val value = TextView(this).apply {
            setTextColor(AndroidColor.WHITE)
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f)
            typeface = Typeface.create("sans-serif", Typeface.BOLD)
            fontFeatureSettings = "tnum"
        }
        pill.addView(value)
        parent.addView(pill)
        return value
    }

    private fun roundButton(label: String, onClick: () -> Unit): TextView =
        TextView(this).apply {
            text = label
            gravity = Gravity.CENTER
            setTextColor(AndroidColor.WHITE)
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f)
            typeface = Typeface.create("sans-serif", Typeface.BOLD)
            background = glass(radius = 999f)
            layoutParams = LinearLayout.LayoutParams(dp(40), dp(40))
            pressable(this)
            setOnClickListener { onClick() }
        }

    private fun towerCard(kind: TowerKind): LinearLayout {
        val accent = Palette.tower(kind).argb
        return LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(8), dp(7), dp(14), dp(7))
            val dot = View(context).apply {
                background = GradientDrawable().apply {
                    shape = GradientDrawable.OVAL
                    setColor(accent)
                    setStroke(dp(3), withAlpha(accent, 0x55))
                }
            }
            addView(dot, LinearLayout.LayoutParams(dp(22), dp(22)))
            addView(gap(10))
            val texts = LinearLayout(context).apply { orientation = LinearLayout.VERTICAL }
            texts.addView(
                TextView(context).apply {
                    text = kind.displayName
                    setTextColor(AndroidColor.WHITE)
                    setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f)
                    typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
                },
            )
            texts.addView(
                TextView(context).apply {
                    text = "◆ ${kind.cost}"
                    setTextColor(Palette.Amber.argb)
                    setTextSize(TypedValue.COMPLEX_UNIT_SP, 11f)
                    typeface = Typeface.create("sans-serif", Typeface.BOLD)
                    fontFeatureSettings = "tnum"
                },
            )
            addView(texts)
            pressable(this)
            setOnClickListener {
                selectedKind = kind
                if (::renderer.isInitialized) renderer.selectedKind = kind
                refreshPalette(force = true)
                updateHint()
            }
        }
    }

    private fun refreshPalette(force: Boolean = false) {
        val gold = if (::loop.isInitialized) loop.goldBalance else Int.MAX_VALUE
        for ((kind, card) in paletteCards) {
            val selected = kind == selectedKind
            val affordable = gold >= kind.cost
            val targetAlpha = if (affordable) 1f else 0.42f
            if (!force && card.alpha == targetAlpha && card.isSelected == selected) continue
            card.isSelected = selected
            card.alpha = targetAlpha
            val accent = Palette.tower(kind).argb
            card.background = GradientDrawable().apply {
                cornerRadius = dp(16).toFloat()
                if (selected) {
                    setColor(withAlpha(accent, 0x26))
                    setStroke(dp(1), withAlpha(accent, 0xCC))
                } else {
                    setColor(0x00000000)
                    setStroke(dp(1), 0x00000000)
                }
            }
        }
    }

    private fun updateHint() {
        if (resultShown || !::hudHint.isInitialized) return
        hudHint.text = when {
            paused -> "Paused"
            else -> "Tap a pad to build ${selectedKind.displayName}"
        }
    }

    // ---- stage ---------------------------------------------------------------------------

    override fun onStage(): Stage {
        stage = Stage()
        val route = MatchBattlefield.route()
        val slots = MatchBattlefield.slots()
        renderer = BattlefieldRenderer(
            route = route,
            slots = slots.all,
            baseX = MatchBattlefield.BASE_X,
            baseY = MatchBattlefield.PATH_Y,
        ).also { it.selectedKind = selectedKind }
        stage += renderer

        for (slot in slots.all) {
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
        val clock = WaveClock(DefensePlayfield.TICKS_PER_SECOND)
        val startingLives = 20
        loop = DefenseLoop(
            clock = clock,
            scheduler = SpawnScheduler(levelSchedule(level)),
            lives = BaseLives(startingLives),
            gold = GoldWallet(150),
            slots = slots,
            route = route,
            startingLives = startingLives,
            totalWaves = 1,
            callbacks = object : DefenseLoop.Callbacks {
                override fun onEnemyKilled(enemy: DefenseLoop.LiveEnemy) {
                    renderer.onEnemyKilled(enemy)
                }

                override fun onEnemyLeaked(enemy: DefenseLoop.LiveEnemy) {
                    renderer.onEnemyLeaked()
                }

                override fun onTowerPlaced(slotId: String, kind: TowerKind) {
                    val slot = slots.slot(slotId) ?: return
                    renderer.onTowerPlaced(slotId, kind, slot.centerX, slot.centerY)
                }

                override fun onTowerFired(tower: DefenseLoop.LiveTower) {
                    renderer.onTowerFired(tower.slotId)
                }

                override fun onVictory(result: DefenseLoop.Result) {
                    runOnUiThread {
                        setResult(
                            RESULT_OK,
                            intent.putExtra(EXTRA_VICTORY, true)
                                .putExtra(EXTRA_STARS, result.stars)
                                .putExtra(EXTRA_CREDITS, result.credits)
                                .putExtra(EXTRA_LEVEL, level),
                        )
                        showResult(result, level)
                    }
                }

                override fun onDefeat(result: DefenseLoop.Result) {
                    runOnUiThread {
                        setResult(
                            RESULT_CANCELED,
                            intent.putExtra(EXTRA_VICTORY, false)
                                .putExtra(EXTRA_STARS, 0)
                                .putExtra(EXTRA_CREDITS, 0)
                                .putExtra(EXTRA_LEVEL, level),
                        )
                        showResult(result, level)
                    }
                }
            },
        )
        renderer.loop = loop
        pulse.addSystem(Updatable { runOnUiThread { refreshHud() } })
        pulse.addSystem(loop)
        return stage
    }

    private fun refreshHud() {
        if (!::loop.isInitialized) return
        val h = loop.hud.copy(speed = speed, paused = paused)
        if (h == lastHud) return
        lastHud = h
        hudGold.text = h.gold.toString()
        hudLives.text = h.lives.toString()
        hudWave.text = "${h.waveIndex}/${h.waveCount}"
        btnPause.text = if (paused) "▶" else "❚❚"
        btnSpeed.text = "${speed.toInt()}×"
        btnSpeed.setTextColor(if (speed > 1f) Palette.Cyan.argb else AndroidColor.WHITE)
        refreshPalette()
    }

    private fun togglePause() {
        if (!::loop.isInitialized || loop.isFinished) return
        paused = !paused
        loop.setPaused(paused)
        updateHint()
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

    // ---- result sheet --------------------------------------------------------------------

    private fun showResult(result: DefenseLoop.Result, level: Int) {
        if (resultShown) return
        resultShown = true
        hudHint.text = ""
        val accent = if (result.victory) Palette.Cyan.argb else Palette.Danger.argb

        val scrim = FrameLayout(this).apply {
            setBackgroundColor(0xB3050710.toInt())
            alpha = 0f
            isClickable = true
        }
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(32), dp(24), dp(32), dp(22))
            background = GradientDrawable(
                GradientDrawable.Orientation.TOP_BOTTOM,
                intArrayOf(0xF2172238.toInt(), 0xF20C1222.toInt()),
            ).apply {
                cornerRadius = dp(24).toFloat()
                setStroke(dp(1), withAlpha(accent, 0x66))
            }
            elevation = dp(16).toFloat()
        }
        card.addView(
            label("SECTOR ${level.toString().padStart(2, '0')}", 11f, 0xFF8193AD.toInt(), bold = true).apply {
                letterSpacing = 0.25f
            },
        )
        card.addView(vgap(6))
        card.addView(
            label(if (result.victory) "Sector secured" else "Core breached", 26f, AndroidColor.WHITE, bold = true),
        )
        card.addView(vgap(10))
        if (result.victory) {
            val stars = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
            for (i in 1..3) {
                val lit = i <= result.stars
                stars.addView(
                    label("★", 30f, if (lit) Palette.Amber.argb else 0x33FFFFFF, bold = false).apply {
                        setPadding(dp(4), 0, dp(4), 0)
                        scaleX = 0f
                        scaleY = 0f
                        animate().scaleX(1f).scaleY(1f).setStartDelay(250L + i * 140L)
                            .setDuration(380L).setInterpolator(OvershootInterpolator(2.4f)).start()
                    },
                )
            }
            card.addView(stars)
            card.addView(vgap(12))
        }
        val stats = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
        }
        stats.addView(statBlock("\u2665\uFE0E ${result.livesRemaining}", "LIVES"))
        stats.addView(gap(24))
        stats.addView(statBlock("${(result.accuracy * 100).toInt()}%", "ACCURACY"))
        if (result.victory) {
            stats.addView(gap(24))
            stats.addView(statBlock("+${result.credits}", "CREDITS"))
        }
        card.addView(stats)
        card.addView(vgap(18))
        val cta = label(if (result.victory) "Continue" else "Back to sectors", 14f, Palette.Ink.argb, bold = true).apply {
            gravity = Gravity.CENTER
            setPadding(dp(28), dp(12), dp(28), dp(12))
            background = GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                if (result.victory) {
                    intArrayOf(Palette.Cyan.argb, Palette.Violet.argb)
                } else {
                    intArrayOf(0xFFFF8A9B.toInt(), Palette.Danger.argb)
                },
            ).apply { cornerRadius = dp(999).toFloat() }
            pressable(this)
            setOnClickListener { finish() }
        }
        card.addView(cta)
        // Children default to MATCH_PARENT, which a WRAP_CONTENT LinearLayout ignores when
        // sizing itself (the 1px spacer would win). Make every child wrap and center instead.
        for (i in 0 until card.childCount) {
            val child = card.getChildAt(i)
            val fixedWidth = child.layoutParams?.width?.takeIf { it >= 0 }
            child.layoutParams = LinearLayout.LayoutParams(
                fixedWidth ?: LinearLayout.LayoutParams.WRAP_CONTENT,
                child.layoutParams?.height ?: LinearLayout.LayoutParams.WRAP_CONTENT,
            ).apply { gravity = Gravity.CENTER_HORIZONTAL }
        }

        scrim.addView(card, FrameLayout.LayoutParams(-2, -2, Gravity.CENTER))
        root.addView(scrim, matchParent())
        card.translationY = dp(24).toFloat()
        card.scaleX = 0.94f
        card.scaleY = 0.94f
        scrim.animate().alpha(1f).setDuration(220L).start()
        card.animate().translationY(0f).scaleX(1f).scaleY(1f).setDuration(320L)
            .setInterpolator(OvershootInterpolator(1.2f)).start()
        // Auto-return so the flow never stalls.
        scrim.postDelayed({ if (!isFinishing) finish() }, 6000L)
    }

    private fun statBlock(value: String, caption: String): LinearLayout =
        LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            addView(label(value, 17f, AndroidColor.WHITE, bold = true))
            addView(label(caption, 10f, 0xFF6E8199.toInt(), bold = true).apply { letterSpacing = 0.18f })
        }

    // ---- view helpers --------------------------------------------------------------------

    private fun glass(radius: Float): GradientDrawable =
        GradientDrawable().apply {
            cornerRadius = if (radius >= 999f) dp(999).toFloat() else dp(radius.toInt()).toFloat()
            setColor(0xB3121A2E.toInt())
            setStroke(dp(1), 0x1FFFFFFF)
        }

    private fun label(text: String, sp: Float, color: Int, bold: Boolean): TextView =
        TextView(this).apply {
            this.text = text
            setTextColor(color)
            setTextSize(TypedValue.COMPLEX_UNIT_SP, sp)
            typeface = Typeface.create("sans-serif", if (bold) Typeface.BOLD else Typeface.NORMAL)
            fontFeatureSettings = "tnum"
        }

    /** Springy press feedback for any tappable view. */
    private fun pressable(view: View) {
        view.isClickable = true
        view.setOnTouchListener { v, event ->
            when (event.actionMasked) {
                MotionEvent.ACTION_DOWN -> v.animate().scaleX(0.93f).scaleY(0.93f).setDuration(90L).start()
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL ->
                    v.animate().scaleX(1f).scaleY(1f).setDuration(180L)
                        .setInterpolator(OvershootInterpolator(3f)).start()
            }
            false
        }
    }

    private fun withAlpha(color: Int, alpha: Int): Int = (color and 0x00FFFFFF) or (alpha shl 24)

    private fun matchParent() = FrameLayout.LayoutParams(-1, -1)

    private fun gap(widthDp: Int): View =
        View(this).apply { layoutParams = LinearLayout.LayoutParams(dp(widthDp), 1) }

    private fun vgap(heightDp: Int): View =
        View(this).apply { layoutParams = LinearLayout.LayoutParams(0, dp(heightDp)) }

    private fun flex(): View =
        View(this).apply { layoutParams = LinearLayout.LayoutParams(0, 1, 1f) }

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
