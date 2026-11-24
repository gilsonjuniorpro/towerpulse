package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DocsAcceptanceChecklistTest {
    @Test fun idAndEnabled() {
        assertEquals("docs_acceptance_checklist", DocsAcceptanceChecklist.ID)
        assertTrue(DocsAcceptanceChecklist.enabled())
    }
}
