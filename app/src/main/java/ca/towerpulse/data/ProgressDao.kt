package ca.towerpulse.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction

@Dao
interface ProgressDao {
    @Query("SELECT * FROM player_state WHERE id = 1 LIMIT 1")
    suspend fun player(): PlayerStateEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertPlayer(state: PlayerStateEntity)

    @Query("SELECT * FROM level_progress")
    suspend fun allLevels(): List<LevelProgressEntity>

    @Query("SELECT * FROM level_progress WHERE levelId = :levelId LIMIT 1")
    suspend fun level(levelId: Int): LevelProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLevel(progress: LevelProgressEntity)

    @Transaction
    suspend fun applyVictory(levelId: Int, stars: Int, creditsEarned: Int, maxLevel: Int) {
        val prior = level(levelId)
        val bestStars = maxOf(prior?.stars ?: 0, stars.coerceIn(0, 3))
        upsertLevel(
            LevelProgressEntity(
                levelId = levelId,
                stars = bestStars,
                cleared = true,
            ),
        )
        val player = player() ?: PlayerStateEntity()
        val unlock = (levelId + 1).coerceAtMost(maxLevel)
        upsertPlayer(
            player.copy(
                credits = player.credits + creditsEarned.coerceAtLeast(0),
                highestUnlocked = maxOf(player.highestUnlocked, unlock, 1),
            ),
        )
    }
}
