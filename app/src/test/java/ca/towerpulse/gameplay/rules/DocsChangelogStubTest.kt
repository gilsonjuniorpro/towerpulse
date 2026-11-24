package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DocsChangelogStubTest {
    @Test fun idAndEnabled() {
        assertEquals("docs_changelog_stub", DocsChangelogStub.ID)
        assertTrue(DocsChangelogStub.enabled())
    }
}
