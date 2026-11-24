package ca.towerpulse.gameplay.audio

import org.junit.Assert.assertTrue
import org.junit.Test

class Music_signal_meshTest {
    @Test fun songKey() { assertTrue(Music_signal_mesh.SONG.startsWith("music_")) }
}
