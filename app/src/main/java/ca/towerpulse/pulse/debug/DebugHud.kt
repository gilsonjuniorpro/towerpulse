/**
 * Pulse 2D engine.
 *
 * (c) 2026 Gilson Junior
 */
package ca.towerpulse.pulse.debug

import ca.towerpulse.pulse.Updatable
import ca.towerpulse.pulse.gfx.DrawContext
import ca.towerpulse.pulse.math.BoundingBox
import ca.towerpulse.pulse.math.RgbaColor
import ca.towerpulse.pulse.view.Camera
import ca.towerpulse.pulse.world.Node

/**
 * FPS sample taken from [ca.towerpulse.pulse.Pulse.framesPerSecond].
 *
 * @param pulse runtime
 */
class FpsMeter(
    private val readFps: () -> Int,
) : Updatable {
    /** Last completed FPS window. */
    var fps: Int = 0
        private set

    override fun update(deltaSeconds: Float) {
        fps = readFps()
    }
}

/**
 * Draws an axis-aligned box in world space. Attach for hitbox debugging.
 *
 * @param width local width
 * @param height local height
 */
class HitboxGizmo(
    var width: Float,
    var height: Float,
    var tint: RgbaColor = RgbaColor(0.2f, 1f, 0.3f, 0.35f),
) : Node() {
    override fun onRender(drawContext: DrawContext, camera: Camera) {
        drawContext.setColor(tint)
        drawContext.strokeRectangle(0f, 0f, width, height, 1.5f)
    }

    fun box(): BoundingBox {
        val origin = worldPoint()
        return BoundingBox(origin.x, origin.y, width, height)
    }
}
