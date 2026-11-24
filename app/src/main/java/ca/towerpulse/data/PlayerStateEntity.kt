package ca.towerpulse.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "player_state")
data class PlayerStateEntity(
    @PrimaryKey val id: Int = SINGLETON_ID,
    val credits: Int = 0,
    val highestUnlocked: Int = 1,
) {
    companion object {
        const val SINGLETON_ID = 1
    }
}
