package ca.towerpulse.match

import ca.towerpulse.gameplay.enemy.EnemyKind
import ca.towerpulse.gameplay.grid.BuildSlot
import ca.towerpulse.gameplay.path.EnemyRoute
import ca.towerpulse.gameplay.tower.TowerKind
import ca.towerpulse.pulse.gfx.BlendMode
import ca.towerpulse.pulse.gfx.DrawContext
import ca.towerpulse.pulse.math.AffineMatrix
import ca.towerpulse.pulse.math.RgbaColor
import ca.towerpulse.pulse.view.Camera
import ca.towerpulse.pulse.world.Node
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.sin

/**
 * Immediate-mode renderer for the match playfield.
 *
 * Reads [DefenseLoop] snapshots every frame and draws a neon, glassy battlefield:
 * glowing lane, portal, pulsing core, rounded build pads, turrets that track targets,
 * enemies with HP bars, projectile trails, and short-lived FX bursts.
 *
 * Purely visual — never mutates simulation state.
 */
class BattlefieldRenderer(
    private val route: EnemyRoute,
    private val slots: Collection<BuildSlot>,
    private val baseX: Float,
    private val baseY: Float,
) : Node() {
    var loop: DefenseLoop? = null
    var selectedKind: TowerKind = TowerKind.KINETIC

    private val scratch = RgbaColor()
    private val tmpMatrix = AffineMatrix()
    private var time = 0f
    private var baseHitFlash = 0f
    private val turretAngles = HashMap<String, Float>()
    private val muzzleFlash = HashMap<String, Float>()
    private val placedAt = HashMap<String, Float>()
    private val bursts = ArrayList<Burst>()

    private class Burst(
        val x: Float,
        val y: Float,
        val color: Palette.Tone,
        val maxRadius: Float,
        val duration: Float,
        var age: Float = 0f,
    )

    // ---- events from the simulation -------------------------------------------------------

    fun onEnemyKilled(enemy: DefenseLoop.LiveEnemy) {
        bursts += Burst(enemy.follower.posX, enemy.follower.posY, Palette.enemy(enemy.kind), radiusFor(enemy.kind) * 2.6f, 0.45f)
    }

    fun onEnemyLeaked() {
        baseHitFlash = 1f
        bursts += Burst(baseX, baseY, Palette.Danger, 64f, 0.5f)
    }

    fun onTowerPlaced(slotId: String, kind: TowerKind, x: Float, y: Float) {
        placedAt[slotId] = time
        bursts += Burst(x, y, Palette.tower(kind), 46f, 0.55f)
    }

    fun onTowerFired(slotId: String) {
        muzzleFlash[slotId] = 1f
    }

    // ---- frame ---------------------------------------------------------------------------

    override fun onUpdate(deltaSeconds: Float) {
        time += deltaSeconds
        baseHitFlash = (baseHitFlash - deltaSeconds * 2.2f).coerceAtLeast(0f)
        val flashIt = muzzleFlash.entries.iterator()
        while (flashIt.hasNext()) {
            val e = flashIt.next()
            e.setValue(e.value - deltaSeconds * 9f)
            if (e.value <= 0f) flashIt.remove()
        }
        val it = bursts.iterator()
        while (it.hasNext()) {
            val b = it.next()
            b.age += deltaSeconds
            if (b.age >= b.duration) it.remove()
        }
    }

    override fun onRender(drawContext: DrawContext, camera: Camera) {
        val d = drawContext
        drawBackdrop(d)
        drawLane(d)
        drawPortal(d)
        drawBase(d)
        val sim = loop
        drawPads(d, sim)
        if (sim != null) {
            drawTowers(d, sim)
            drawEnemies(d, sim)
            drawShots(d, sim)
        }
        drawBursts(d)
        d.setBlend(BlendMode.Alpha)
    }

    // ---- layers -------------------------------------------------------------------------

    private fun drawBackdrop(d: DrawContext) {
        val w = DefensePlayfield.WIDTH
        val h = DefensePlayfield.HEIGHT
        d.setBlend(BlendMode.Alpha)
        fill(d, Palette.Ink, 1f)
        d.fillRectangle(0f, 0f, w, h)

        // Soft colored washes (aurora) behind the lane.
        d.setBlend(BlendMode.Add)
        val drift = sin(time * 0.25f) * 30f
        glow(d, 180f + drift, 120f, 240f, Palette.Violet, 0.05f)
        glow(d, 620f - drift, 380f, 260f, Palette.Cyan, 0.045f)
        glow(d, baseX, baseY, 170f, Palette.Amber, 0.04f)

        // Fine grid.
        d.setBlend(BlendMode.Alpha)
        fill(d, Palette.Cyan, 0.035f)
        var x = 0f
        while (x <= w) {
            d.strokeLine(x, 0f, x, h, 1f)
            x += 40f
        }
        var y = 0f
        while (y <= h) {
            d.strokeLine(0f, y, w, y, 1f)
            y += 40f
        }
        // Grid intersections.
        fill(d, Palette.Cyan, 0.09f)
        x = 40f
        while (x < w) {
            y = 40f
            while (y < h) {
                d.fillRectangle(x - 1f, y - 1f, 2f, 2f)
                y += 80f
            }
            x += 80f
        }

        // Drifting motes.
        d.setBlend(BlendMode.Add)
        for (i in 0 until 26) {
            val seed = i * 97.31f
            val px = ((seed * 7.3f + time * (6f + i % 5 * 3f)) % (w + 40f)) - 20f
            val py = (seed * 3.17f % h) + sin(time * 0.6f + i) * 6f
            val a = 0.08f + 0.08f * (0.5f + 0.5f * sin(time * 1.3f + i * 1.7f))
            fill(d, if (i % 3 == 0) Palette.Violet else Palette.Cyan, a)
            d.fillCircle(px, py, 1.2f + (i % 3) * 0.5f, 8)
        }

        // Vignette: darken the edges with stacked translucent bands.
        d.setBlend(BlendMode.Alpha)
        for (band in 0 until 6) {
            val inset = band * 10f
            val a = 0.09f
            fill(d, Palette.Ink, a)
            d.fillRectangle(0f, inset, w, 10f)
            d.fillRectangle(0f, h - inset - 10f, w, 10f)
            d.fillRectangle(inset, 0f, 10f, h)
            d.fillRectangle(w - inset - 10f, 0f, 10f, h)
        }
    }

    private fun drawLane(d: DrawContext) {
        val pts = route.waypoints
        // Outer glow.
        d.setBlend(BlendMode.Add)
        polyline(d, Palette.Cyan, 0.035f, 64f, joints = false)
        polyline(d, Palette.Cyan, 0.05f, 46f, joints = false)
        // Edge + body.
        d.setBlend(BlendMode.Alpha)
        polyline(d, Palette.LaneEdge, 1f, 38f)
        polyline(d, Palette.Lane, 1f, 34f)
        polyline(d, Palette.LaneInner, 1f, 18f)

        // Flowing chevrons along the lane (direction of travel).
        d.setBlend(BlendMode.Add)
        val spacing = 34f
        val offset = (time * 28f) % spacing
        var carried = offset
        for (i in 0 until pts.lastIndex) {
            val a = pts[i]
            val b = pts[i + 1]
            val len = hypot(b.x - a.x, b.y - a.y)
            if (len <= 0f) continue
            val ux = (b.x - a.x) / len
            val uy = (b.y - a.y) / len
            var s = carried
            while (s < len) {
                val cx = a.x + ux * s
                val cy = a.y + uy * s
                val progress = (i + s / len) / pts.lastIndex
                val alpha = 0.10f + 0.22f * progress
                chevron(d, cx, cy, ux, uy, 5f, if (progress > 0.75f) Palette.Amber else Palette.Cyan, alpha)
                s += spacing
            }
            carried = s - len
        }
    }

    private fun drawPortal(d: DrawContext) {
        val p = route.waypoints.first()
        val pulse = 0.5f + 0.5f * sin(time * 3f)
        d.setBlend(BlendMode.Add)
        glow(d, p.x, p.y, 46f, Palette.Violet, 0.10f + 0.05f * pulse)
        d.setBlend(BlendMode.Alpha)
        fill(d, Palette.Ink, 1f)
        d.fillCircle(p.x, p.y, 17f, 32)
        d.setBlend(BlendMode.Add)
        ring(d, p.x, p.y, 17f, 2f, Palette.Violet, 0.9f)
        arcRing(d, p.x, p.y, 23f, 2f, time * 1.6f, Palette.Violet, 0.55f)
        arcRing(d, p.x, p.y, 29f, 1.5f, -time * 1.1f, Palette.Cyan, 0.35f)
        fill(d, Palette.Violet, 0.35f + 0.25f * pulse)
        d.fillCircle(p.x, p.y, 8f + 2f * pulse, 24)
    }

    private fun drawBase(d: DrawContext) {
        val pulse = 0.5f + 0.5f * sin(time * 2.4f)
        val tone = if (baseHitFlash > 0f) Palette.Danger else Palette.Amber
        val heat = baseHitFlash
        d.setBlend(BlendMode.Add)
        glow(d, baseX, baseY, 58f + 8f * heat, tone, 0.12f + 0.06f * pulse + 0.15f * heat)
        d.setBlend(BlendMode.Alpha)
        fill(d, Palette.Ink, 1f)
        hexagon(d, baseX, baseY, 26f, 0f)
        d.setBlend(BlendMode.Add)
        hexRing(d, baseX, baseY, 26f, 2.5f, 0f, tone, 0.95f)
        hexRing(d, baseX, baseY, 33f + 2f * pulse, 1.5f, time * 0.5f, tone, 0.35f)
        d.setBlend(BlendMode.Alpha)
        fill(d, tone, 1f)
        hexagon(d, baseX, baseY, 12f + 2f * pulse, -time * 0.8f)
        d.setBlend(BlendMode.Add)
        glow(d, baseX, baseY, 18f, tone, 0.25f + 0.2f * pulse)
        fill(d, Palette.White, 0.6f)
        d.fillCircle(baseX, baseY, 3.5f, 16)
    }

    private fun drawPads(d: DrawContext, sim: DefenseLoop?) {
        val occupied = sim?.placedTowers ?: emptySet()
        val affordable = (sim?.goldBalance ?: Int.MAX_VALUE) >= selectedKind.cost
        val breathe = 0.5f + 0.5f * sin(time * 2.6f)
        val accent = Palette.tower(selectedKind)
        for (slot in slots) {
            val cx = slot.centerX
            val cy = slot.centerY
            val half = slot.width * 0.5f
            d.setBlend(BlendMode.Alpha)
            // Drop shadow.
            fill(d, Palette.Shadow, 0.5f)
            roundRect(d, cx - half + 2f, cy - half + 4f, slot.width, slot.height, 10f)
            // Plate.
            fill(d, Palette.PadEdge, 1f)
            roundRect(d, cx - half, cy - half, slot.width, slot.height, 10f)
            fill(d, Palette.Pad, 1f)
            roundRect(d, cx - half + 1.5f, cy - half + 1.5f, slot.width - 3f, slot.height - 3f, 9f)
            // Top highlight.
            fill(d, Palette.White, 0.05f)
            d.fillRectangle(cx - half + 8f, cy - half + 3f, slot.width - 16f, 1.5f)

            if (slot.id !in occupied) {
                d.setBlend(BlendMode.Add)
                val a = if (affordable) 0.22f + 0.3f * breathe else 0.10f
                val tone = if (affordable) accent else Palette.Mist
                cornerTicks(d, cx, cy, half - 4f, 7f, tone, a + 0.1f)
                fill(d, tone, a)
                d.fillRectangle(cx - 7f, cy - 1f, 14f, 2f)
                d.fillRectangle(cx - 1f, cy - 7f, 2f, 14f)
            }
        }
    }

    private fun drawTowers(d: DrawContext, sim: DefenseLoop) {
        val enemies = sim.enemySnapshot
        for (tower in sim.towerSnapshot) {
            val tone = Palette.tower(tower.kind)
            val cx = tower.x
            val cy = tower.y

            // Aim at the closest enemy in range; ease the turret toward it.
            var bestDist = Float.MAX_VALUE
            var aim: Float? = null
            for (e in enemies) {
                val dist = hypot(e.follower.posX - cx, e.follower.posY - cy)
                if (dist <= tower.kind.range && dist < bestDist) {
                    bestDist = dist
                    aim = atan2(e.follower.posY - cy, e.follower.posX - cx)
                }
            }
            val current = turretAngles[tower.slotId] ?: (-PI.toFloat() / 2f)
            val target = aim ?: (current + 0.004f)
            val next = current + shortestAngle(current, target) * 0.25f
            turretAngles[tower.slotId] = next

            // Fresh placement: show the range ring briefly.
            val since = time - (placedAt[tower.slotId] ?: -10f)
            if (since < 2.2f) {
                val fade = 1f - since / 2.2f
                d.setBlend(BlendMode.Add)
                fill(d, tone, 0.05f * fade)
                d.fillCircle(cx, cy, tower.kind.range, 48)
                ring(d, cx, cy, tower.kind.range, 1.5f, tone, 0.45f * fade)
            }
            val active = aim != null

            d.setBlend(BlendMode.Add)
            glow(d, cx, cy, 30f, tone, if (active) 0.16f else 0.08f)

            d.setBlend(BlendMode.Alpha)
            fill(d, Palette.TowerBody, 1f)
            d.fillCircle(cx, cy, 16f, 32)
            d.setBlend(BlendMode.Add)
            ring(d, cx, cy, 16f, 2f, tone, 0.85f)

            when (tower.kind) {
                TowerKind.KINETIC -> {
                    barrel(d, cx, cy, next, 0f, 20f, 5f, tone)
                }
                TowerKind.SLOW -> {
                    val spin = time * 1.8f
                    for (k in 0 until 3) {
                        val ang = spin + k * (2f * PI.toFloat() / 3f)
                        fill(d, tone, 0.85f)
                        d.fillCircle(cx + cos(ang) * 9f, cy + sin(ang) * 9f, 2.6f, 12)
                    }
                    barrel(d, cx, cy, next, 0f, 15f, 3f, tone)
                }
                TowerKind.SPLASH -> {
                    val px = -sin(next) * 3.2f
                    val py = cos(next) * 3.2f
                    barrel(d, cx + px, cy + py, next, 0f, 17f, 3.5f, tone)
                    barrel(d, cx - px, cy - py, next, 0f, 17f, 3.5f, tone)
                }
            }
            // Core.
            d.setBlend(BlendMode.Alpha)
            fill(d, tone, 1f)
            d.fillCircle(cx, cy, 6.5f, 20)
            fill(d, Palette.White, 0.7f)
            d.fillCircle(cx - 1.5f, cy - 1.5f, 2.2f, 12)

            val flash = muzzleFlash[tower.slotId] ?: 0f
            if (flash > 0f) {
                d.setBlend(BlendMode.Add)
                val mx = cx + cos(next) * 22f
                val my = cy + sin(next) * 22f
                glow(d, mx, my, 12f * flash + 4f, tone, 0.5f * flash)
                fill(d, Palette.White, 0.8f * flash)
                d.fillCircle(mx, my, 3f * flash + 1f, 12)
            }
        }
    }

    private fun drawEnemies(d: DrawContext, sim: DefenseLoop) {
        val now = sim.elapsedSeconds
        for (e in sim.enemySnapshot) {
            val x = e.follower.posX
            val y = e.follower.posY
            val r = radiusFor(e.kind)
            val tone = Palette.enemy(e.kind)
            val bob = sin(time * 8f + x * 0.05f) * 0.8f

            d.setBlend(BlendMode.Alpha)
            fill(d, Palette.Shadow, 0.55f)
            d.fillCircle(x + 1.5f, y + r * 0.7f + 2f, r * 0.85f, 16)

            d.setBlend(BlendMode.Add)
            glow(d, x, y + bob, r * 2.3f, tone, 0.14f)

            d.setBlend(BlendMode.Alpha)
            when (e.kind) {
                EnemyKind.FAST -> {
                    // Arrowhead pointing along travel.
                    fill(d, tone, 1f)
                    diamond(d, x, y + bob, r, 1.45f)
                    fill(d, Palette.White, 0.45f)
                    d.fillCircle(x + 1f, y + bob, r * 0.32f, 10)
                }
                EnemyKind.SWARM -> {
                    fill(d, tone, 1f)
                    d.fillCircle(x, y + bob, r, 14)
                    fill(d, Palette.Ink, 0.55f)
                    d.fillCircle(x, y + bob, r * 0.45f, 10)
                }
                EnemyKind.TANK -> {
                    fill(d, tone, 1f)
                    roundRect(d, x - r, y - r * 0.85f + bob, r * 2f, r * 1.7f, 4f)
                    fill(d, Palette.TowerBody, 1f)
                    roundRect(d, x - r * 0.55f, y - r * 0.45f + bob, r * 1.1f, r * 0.9f, 3f)
                }
                EnemyKind.ARMORED -> {
                    fill(d, tone, 1f)
                    hexagon(d, x, y + bob, r, PI.toFloat() / 6f)
                    fill(d, Palette.TowerBody, 1f)
                    hexagon(d, x, y + bob, r * 0.55f, PI.toFloat() / 6f)
                    d.setBlend(BlendMode.Add)
                    hexRing(d, x, y + bob, r + 2.5f, 1.2f, PI.toFloat() / 6f, Palette.White, 0.35f)
                }
                EnemyKind.BOSS -> {
                    d.setBlend(BlendMode.Add)
                    for (k in 0 until 8) {
                        val ang = time * 1.4f + k * (PI.toFloat() / 4f)
                        fill(d, tone, 0.7f)
                        d.strokeLine(x + cos(ang) * r, y + sin(ang) * r, x + cos(ang) * (r + 6f), y + sin(ang) * (r + 6f), 3f)
                    }
                    d.setBlend(BlendMode.Alpha)
                    fill(d, tone, 1f)
                    d.fillCircle(x, y, r, 32)
                    fill(d, Palette.Ink, 0.6f)
                    d.fillCircle(x, y, r * 0.6f, 24)
                    fill(d, tone, 0.6f + 0.4f * sin(time * 6f))
                    d.fillCircle(x, y, r * 0.3f, 16)
                }
            }

            if (now < e.slowUntil) {
                d.setBlend(BlendMode.Add)
                ring(d, x, y + bob, r + 4f, 1.6f, Palette.Ice, 0.75f)
                fill(d, Palette.Ice, 0.12f)
                d.fillCircle(x, y + bob, r + 4f, 20)
            }

            // HP bar (only when damaged).
            val frac = (e.hp / e.kind.hp).coerceIn(0f, 1f)
            if (frac < 0.999f) {
                d.setBlend(BlendMode.Alpha)
                val bw = (r * 2.4f).coerceAtLeast(18f)
                val bx = x - bw / 2f
                val by = y - r - 9f
                fill(d, Palette.Ink, 0.85f)
                roundRect(d, bx - 1f, by - 1f, bw + 2f, 5f, 2.5f)
                val hpTone = when {
                    frac > 0.6f -> Palette.Success
                    frac > 0.3f -> Palette.Amber
                    else -> Palette.Danger
                }
                fill(d, hpTone, 1f)
                roundRect(d, bx, by, (bw * frac).coerceAtLeast(3f), 3f, 1.5f)
            }
        }
    }

    private fun drawShots(d: DrawContext, sim: DefenseLoop) {
        d.setBlend(BlendMode.Add)
        for (s in sim.shotSnapshot) {
            val tone = when {
                s.splashRadius > 0f -> Palette.Orange
                s.slowFactor < 1f -> Palette.Ice
                else -> Palette.Cyan
            }
            val tail = 0.05f
            fill(d, tone, 0.35f)
            d.strokeLine(s.x - s.vx * tail, s.y - s.vy * tail, s.x, s.y, 3f)
            fill(d, tone, 0.18f)
            d.fillCircle(s.x, s.y, 7f, 12)
            fill(d, Palette.White, 0.95f)
            d.fillCircle(s.x, s.y, 2.4f, 10)
        }
    }

    private fun drawBursts(d: DrawContext) {
        d.setBlend(BlendMode.Add)
        for (b in bursts) {
            val t = (b.age / b.duration).coerceIn(0f, 1f)
            val ease = 1f - (1f - t) * (1f - t)
            val alpha = 1f - t
            ring(d, b.x, b.y, b.maxRadius * ease, 2.5f * alpha + 0.5f, b.color, 0.8f * alpha)
            fill(d, b.color, 0.25f * alpha)
            d.fillCircle(b.x, b.y, b.maxRadius * 0.45f * (1f - ease * 0.6f), 16)
            for (k in 0 until 8) {
                val ang = k * (PI.toFloat() / 4f) + b.x * 0.1f
                val r0 = b.maxRadius * 0.3f * ease
                val r1 = b.maxRadius * 0.8f * ease
                fill(d, b.color, 0.6f * alpha)
                d.strokeLine(b.x + cos(ang) * r0, b.y + sin(ang) * r0, b.x + cos(ang) * r1, b.y + sin(ang) * r1, 1.6f)
            }
        }
    }

    // ---- primitives ----------------------------------------------------------------------

    private fun fill(d: DrawContext, tone: Palette.Tone, alpha: Float) {
        scratch.set(tone.r, tone.g, tone.b, alpha.coerceIn(0f, 1f))
        d.setColor(scratch)
    }

    private fun glow(d: DrawContext, x: Float, y: Float, radius: Float, tone: Palette.Tone, alpha: Float) {
        // Stacked discs approximate a radial falloff under additive blending.
        val steps = 5
        for (i in steps downTo 1) {
            val f = i / steps.toFloat()
            fill(d, tone, alpha / steps)
            d.fillCircle(x, y, radius * f, 32)
        }
    }

    private fun ring(d: DrawContext, x: Float, y: Float, radius: Float, thickness: Float, tone: Palette.Tone, alpha: Float) {
        fill(d, tone, alpha)
        val segments = (radius * 0.6f).toInt().coerceIn(16, 64)
        var px = x + radius
        var py = y
        for (i in 1..segments) {
            val a = i * (2.0 * PI / segments)
            val nx = x + (cos(a) * radius).toFloat()
            val ny = y + (sin(a) * radius).toFloat()
            d.strokeLine(px, py, nx, ny, thickness)
            px = nx
            py = ny
        }
    }

    private fun arcRing(d: DrawContext, x: Float, y: Float, radius: Float, thickness: Float, phase: Float, tone: Palette.Tone, alpha: Float) {
        fill(d, tone, alpha)
        val arcs = 3
        val segPerArc = 8
        val arcSpan = (2.0 * PI / arcs) * 0.6
        for (k in 0 until arcs) {
            val start = phase + k * (2.0 * PI / arcs)
            var px = x + (cos(start) * radius).toFloat()
            var py = y + (sin(start) * radius).toFloat()
            for (i in 1..segPerArc) {
                val a = start + arcSpan * i / segPerArc
                val nx = x + (cos(a) * radius).toFloat()
                val ny = y + (sin(a) * radius).toFloat()
                d.strokeLine(px, py, nx, ny, thickness)
                px = nx
                py = ny
            }
        }
    }

    private fun polyline(d: DrawContext, tone: Palette.Tone, alpha: Float, width: Float, joints: Boolean = true) {
        val pts = route.waypoints
        fill(d, tone, alpha)
        for (i in 0 until pts.lastIndex) {
            d.strokeLine(pts[i].x, pts[i].y, pts[i + 1].x, pts[i + 1].y, width)
        }
        // Round joints and caps.
        if (joints) for (p in pts) d.fillCircle(p.x, p.y, width / 2f, 24)
    }

    private fun roundRect(d: DrawContext, x: Float, y: Float, w: Float, h: Float, radius: Float) {
        val r = radius.coerceAtMost(minOf(w, h) / 2f)
        d.fillRectangle(x + r, y, w - 2 * r, h)
        d.fillRectangle(x, y + r, r, h - 2 * r)
        d.fillRectangle(x + w - r, y + r, r, h - 2 * r)
        d.fillCircle(x + r, y + r, r, 12)
        d.fillCircle(x + w - r, y + r, r, 12)
        d.fillCircle(x + r, y + h - r, r, 12)
        d.fillCircle(x + w - r, y + h - r, r, 12)
    }

    private fun cornerTicks(d: DrawContext, cx: Float, cy: Float, half: Float, len: Float, tone: Palette.Tone, alpha: Float) {
        fill(d, tone, alpha)
        val l = cx - half
        val r = cx + half
        val t = cy - half
        val b = cy + half
        d.strokeLine(l, t, l + len, t, 1.5f); d.strokeLine(l, t, l, t + len, 1.5f)
        d.strokeLine(r, t, r - len, t, 1.5f); d.strokeLine(r, t, r, t + len, 1.5f)
        d.strokeLine(l, b, l + len, b, 1.5f); d.strokeLine(l, b, l, b - len, 1.5f)
        d.strokeLine(r, b, r - len, b, 1.5f); d.strokeLine(r, b, r, b - len, 1.5f)
    }

    private fun barrel(d: DrawContext, cx: Float, cy: Float, angle: Float, from: Float, to: Float, width: Float, tone: Palette.Tone) {
        val c = cos(angle)
        val s = sin(angle)
        d.setBlend(BlendMode.Alpha)
        fill(d, Palette.TowerBarrel, 1f)
        d.strokeLine(cx + c * from, cy + s * from, cx + c * to, cy + s * to, width + 2f)
        fill(d, tone, 0.9f)
        d.strokeLine(cx + c * (to - 4f), cy + s * (to - 4f), cx + c * to, cy + s * to, width + 2f)
    }

    private fun chevron(d: DrawContext, cx: Float, cy: Float, ux: Float, uy: Float, size: Float, tone: Palette.Tone, alpha: Float) {
        fill(d, tone, alpha)
        val px = -uy
        val py = ux
        val tipX = cx + ux * size
        val tipY = cy + uy * size
        d.strokeLine(cx - ux * size + px * size, cy - uy * size + py * size, tipX, tipY, 2f)
        d.strokeLine(cx - ux * size - px * size, cy - uy * size - py * size, tipX, tipY, 2f)
    }

    /** Regular hexagon = union of three rotated rectangles (draw opaque to hide overlaps). */
    private fun hexagon(d: DrawContext, cx: Float, cy: Float, radius: Float, rotation: Float) {
        val w = radius
        val h = radius * 1.7320508f
        for (k in 0 until 3) {
            d.pushTransform()
            tmpMatrix.identity().translate(cx, cy).rotate(Math.toDegrees((rotation + k * PI / 3.0)).toFloat())
            d.applyTransform(tmpMatrix)
            d.fillRectangle(-w / 2f, -h / 2f, w, h)
            d.popTransform()
        }
    }

    private fun hexRing(d: DrawContext, cx: Float, cy: Float, radius: Float, thickness: Float, rotation: Float, tone: Palette.Tone, alpha: Float) {
        fill(d, tone, alpha)
        for (i in 0 until 6) {
            val a0 = rotation + i * (PI.toFloat() / 3f)
            val a1 = a0 + PI.toFloat() / 3f
            d.strokeLine(cx + cos(a0) * radius, cy + sin(a0) * radius, cx + cos(a1) * radius, cy + sin(a1) * radius, thickness)
        }
    }

    /** Elongated diamond pointing along +X (direction of travel). */
    private fun diamond(d: DrawContext, cx: Float, cy: Float, radius: Float, stretch: Float) {
        val side = radius * 1.4142135f
        d.pushTransform()
        tmpMatrix.identity().translate(cx, cy).scale(stretch, 1f).rotate(45f)
        d.applyTransform(tmpMatrix)
        d.fillRectangle(-side / 2f, -side / 2f, side, side)
        d.popTransform()
    }

    private fun shortestAngle(from: Float, to: Float): Float {
        var diff = (to - from) % (2f * PI.toFloat())
        if (diff > PI) diff -= 2f * PI.toFloat()
        if (diff < -PI) diff += 2f * PI.toFloat()
        return diff
    }

    private fun radiusFor(kind: EnemyKind): Float = when (kind) {
        EnemyKind.SWARM -> 6.5f
        EnemyKind.FAST -> 8f
        EnemyKind.TANK -> 11f
        EnemyKind.ARMORED -> 10.5f
        EnemyKind.BOSS -> 16f
    }
}

/** Match palette (linear 0..1 floats) shared with the native HUD. */
object Palette {
    class Tone(val r: Float, val g: Float, val b: Float) {
        val argb: Int
            get() = (0xFF shl 24) or ((r * 255).toInt() shl 16) or ((g * 255).toInt() shl 8) or (b * 255).toInt()
    }

    private fun hex(v: Int) = Tone(((v shr 16) and 0xFF) / 255f, ((v shr 8) and 0xFF) / 255f, (v and 0xFF) / 255f)

    val Ink = hex(0x070A14)
    val Shadow = hex(0x000000)
    val White = hex(0xFFFFFF)
    val Mist = hex(0x9BB0C9)
    val Lane = hex(0x10182B)
    val LaneInner = hex(0x141E35)
    val LaneEdge = hex(0x26406A)
    val Pad = hex(0x131C30)
    val PadEdge = hex(0x2A3A5C)
    val TowerBody = hex(0x0E1526)
    val TowerBarrel = hex(0x22304C)

    val Cyan = hex(0x3DDCFF)
    val Violet = hex(0x9B7BFF)
    val Ice = hex(0x8FB8FF)
    val Orange = hex(0xFF8A3D)
    val Amber = hex(0xFFB020)
    val Danger = hex(0xFF4D6A)
    val Success = hex(0x4ADE80)

    fun tower(kind: TowerKind): Tone = when (kind) {
        TowerKind.KINETIC -> Cyan
        TowerKind.SLOW -> Ice
        TowerKind.SPLASH -> Orange
    }

    fun enemy(kind: EnemyKind): Tone = when (kind) {
        EnemyKind.FAST -> hex(0x4ADE80)
        EnemyKind.SWARM -> hex(0xC6F432)
        EnemyKind.TANK -> hex(0xFF7A45)
        EnemyKind.ARMORED -> hex(0xA5B4FC)
        EnemyKind.BOSS -> hex(0xFF3D71)
    }
}
