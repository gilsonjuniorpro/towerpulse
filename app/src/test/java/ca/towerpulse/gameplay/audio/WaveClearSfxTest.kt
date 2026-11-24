package ca.towerpulse.gameplay.audio

import org.junit.Assert.assertEquals
import org.junit.Test

class WaveClearSfxTest {
    @Test fun usesWaveClearCue() {
        assertEquals(SfxCue.WAVE_CLEAR, WaveClearSfx.CUE)
    }
}
