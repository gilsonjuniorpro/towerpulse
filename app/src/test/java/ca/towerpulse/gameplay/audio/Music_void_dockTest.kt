package ca.towerpulse.gameplay.audio

import org.junit.Assert.assertTrue
import org.junit.Test

class Music_void_dockTest {
    @Test fun songKey() { assertTrue(Music_void_dock.SONG.startsWith("music_")) }
}
