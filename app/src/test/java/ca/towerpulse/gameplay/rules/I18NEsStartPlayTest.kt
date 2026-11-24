package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEsStartPlayTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_es_start_play", I18NEsStartPlay.ID)
        assertTrue(I18NEsStartPlay.enabled())
    }
}
