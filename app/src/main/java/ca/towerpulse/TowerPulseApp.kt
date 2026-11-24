package ca.towerpulse

import android.app.Application
import ca.towerpulse.data.ProgressRepository
import ca.towerpulse.data.TowerPulseDatabase

/** Application entry for Tower Pulse. */
class TowerPulseApp : Application() {
    lateinit var database: TowerPulseDatabase
        private set
    lateinit var progress: ProgressRepository
        private set

    override fun onCreate() {
        super.onCreate()
        database = TowerPulseDatabase.build(this)
        progress = ProgressRepository(database.progressDao())
    }
}
