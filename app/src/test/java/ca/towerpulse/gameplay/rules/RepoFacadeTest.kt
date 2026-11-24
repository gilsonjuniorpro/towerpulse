package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RepoFacadeTest {
    @Test fun idAndEnabled() {
        assertEquals("repo_facade", RepoFacade.ID)
        assertTrue(RepoFacade.enabled())
    }
}
