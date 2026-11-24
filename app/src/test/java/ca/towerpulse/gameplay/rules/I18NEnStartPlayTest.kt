package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class I18NEnStartPlayTest {
    @Test fun idAndEnabled() {
        assertEquals("i18n_en_start_play", I18NEnStartPlay.ID)
        assertTrue(I18NEnStartPlay.enabled())
    }
}
