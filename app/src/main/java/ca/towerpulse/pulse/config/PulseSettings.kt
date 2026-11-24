/**
 * Pulse 2D engine.
 *
 * (c) 2026 Gilson Junior
 */
package ca.towerpulse.pulse.config

import ca.towerpulse.pulse.loop.Stepper
import ca.towerpulse.pulse.loop.VariableStep
import ca.towerpulse.pulse.view.Camera
import ca.towerpulse.pulse.view.Viewport

/**
 * Startup configuration for a [ca.towerpulse.pulse.Pulse] runtime.
 *
 * Build this in [ca.towerpulse.pulse.android.PulseActivity.onBoot] (or tests) and pass it to [Pulse].
 * [resolutionFit] letterboxes the GL viewport; set [viewport] when you want [Scaling] instead.
 *
 * Typical use:
 * ```
 * PulseSettings(
 *     camera = Camera(0f, 0f, 800f, 480f),
 *     resolutionFit = ResolutionFit.Letterbox(800f, 480f),
 *     layout = Layout.Landscape,
 *     stepper = VariableStep,
 * )
 * ```
 *
 * @property camera view into the world
 * @property resolutionFit how the design canvas maps onto the device surface
 * @property layout requested screen orientation
 * @property stepper how raw frame time is turned into simulation updates
 * @property viewport optional scaling camera; when set, [ca.towerpulse.pulse.Pulse.resize] uses it instead of [resolutionFit]
 * @property isAudioEnabled whether the mixer should be used
 * @property isFullscreen whether the host activity hides the status bar
 */
data class PulseSettings(
    val camera: Camera,
    val resolutionFit: ResolutionFit,
    val layout: Layout = Layout.Landscape,
    val stepper: Stepper = VariableStep,
    val viewport: Viewport? = null,
    val isAudioEnabled: Boolean = true,
    val isFullscreen: Boolean = true,
)
