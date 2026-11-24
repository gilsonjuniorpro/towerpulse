package ca.towerpulse.data

import ca.towerpulse.ui.menu.LevelCatalog

data class ProgressSnapshot(
    val credits: Int,
    val highestUnlocked: Int,
    val starsByLevel: Map<Int, Int>,
)

class ProgressRepository(
    private val dao: ProgressDao,
) {
    suspend fun snapshot(): ProgressSnapshot {
        ensurePlayer()
        val player = dao.player() ?: PlayerStateEntity()
        val stars = dao.allLevels().associate { it.levelId to it.stars }
        return ProgressSnapshot(
            credits = player.credits,
            highestUnlocked = player.highestUnlocked.coerceIn(1, LevelCatalog.COUNT),
            starsByLevel = stars,
        )
    }

    suspend fun recordVictory(levelId: Int, stars: Int, credits: Int) {
        ensurePlayer()
        dao.applyVictory(
            levelId = levelId,
            stars = stars,
            creditsEarned = credits,
            maxLevel = LevelCatalog.COUNT,
        )
    }

    private suspend fun ensurePlayer() {
        if (dao.player() == null) {
            dao.upsertPlayer(PlayerStateEntity())
        }
    }
}
