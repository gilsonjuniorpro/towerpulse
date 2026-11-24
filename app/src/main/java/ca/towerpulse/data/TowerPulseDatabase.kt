package ca.towerpulse.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [LevelProgressEntity::class, PlayerStateEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class TowerPulseDatabase : RoomDatabase() {
    abstract fun progressDao(): ProgressDao

    companion object {
        fun build(context: Context): TowerPulseDatabase =
            Room.databaseBuilder(
                context.applicationContext,
                TowerPulseDatabase::class.java,
                "tower_pulse.db",
            ).build()
    }
}
