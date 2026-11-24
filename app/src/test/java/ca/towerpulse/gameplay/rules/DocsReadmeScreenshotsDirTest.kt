package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DocsReadmeScreenshotsDirTest {
    @Test fun idAndEnabled() {
        assertEquals("docs_readme_screenshots_dir", DocsReadmeScreenshotsDir.ID)
        assertTrue(DocsReadmeScreenshotsDir.enabled())
    }
}
