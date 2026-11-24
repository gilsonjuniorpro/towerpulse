package ca.towerpulse.match

import ca.towerpulse.gameplay.economy.BaseLives
import ca.towerpulse.gameplay.economy.GoldWallet
import ca.towerpulse.gameplay.wave.SpawnEvent
import ca.towerpulse.gameplay.wave.SpawnScheduler
import ca.towerpulse.gameplay.wave.WaveClock
import ca.towerpulse.pulse.Pulse
import ca.towerpulse.pulse.android.PulseActivity
import ca.towerpulse.pulse.config.Layout
import ca.towerpulse.pulse.config.PulseSettings
import ca.towerpulse.pulse.config.ResolutionFit
import ca.towerpulse.pulse.loop.FixedStep
import ca.towerpulse.pulse.math.RgbaColor
import ca.towerpulse.pulse.view.Camera
import ca.towerpulse.pulse.world.Rectangle
import ca.towerpulse.pulse.world.Stage

/**
 * Pulse host for tower defense matches.
 *
 * Boots a letterboxed 800×480 playfield at FixedStep 60 and attaches [DefenseLoop].
 * Later slices add TileMap, towers, and overlay chrome.
 */
class PulseDefenseActivity : PulseActivity() {
    private lateinit var loop: DefenseLoop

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

    override fun onStage(): Stage {
        val stage = Stage()
        // Placeholder playfield panel until TileMap sectors land.
        stage += Rectangle(
            DefensePlayfield.WIDTH,
            DefensePlayfield.HEIGHT,
            RgbaColor(0.05f, 0.08f, 0.12f, 1f),
        )
        val clock = WaveClock(DefensePlayfield.TICKS_PER_SECOND)
        val scheduler = SpawnScheduler(
            listOf(
                SpawnEvent("fast", 1f),
                SpawnEvent("tank", 2f),
            ),
        )
        loop = DefenseLoop(
            clock = clock,
            scheduler = scheduler,
            lives = BaseLives(20),
            gold = GoldWallet(100),
            callbacks = object : DefenseLoop.Callbacks {
                override fun onVictory(result: DefenseLoop.Result) {
                    finish()
                }

                override fun onDefeat(result: DefenseLoop.Result) {
                    finish()
                }
            },
        )
        pulse.addSystem(loop)
        return stage
    }
}
