package ca.towerpulse.gameplay.audio

import org.junit.Assert.assertTrue
import org.junit.Test

class Music_forge_yardTest {
    @Test fun songKey() { assertTrue(Music_forge_yard.SONG.startsWith("music_")) }
}
