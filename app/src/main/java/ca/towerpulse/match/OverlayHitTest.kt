package ca.towerpulse.match

/**
 * Axis-aligned hit test in camera overlay / playfield units.
 *
 * Letterbox bars are outside [playWidth]×[playHeight]; callers pass
 * already-remapped world coordinates from Pulse.
 */
object OverlayHitTest {
    fun contains(
        pointerX: Float,
        pointerY: Float,
        left: Float,
        top: Float,
        width: Float,
        height: Float,
    ): Boolean =
        pointerX >= left &&
            pointerX <= left + width &&
            pointerY >= top &&
            pointerY <= top + height
}
