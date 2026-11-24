package ca.towerpulse.gameplay.level

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TmxLevel4Test {
    @Test fun assetPath() {
        assertEquals(4, TmxLevel4.LEVEL_NUMBER)
        assertTrue(TmxLevel4.ASSET.endsWith(".tmx"))
    }
}
