package ca.towerpulse.ui.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import ca.towerpulse.match.PulseDefenseActivity
import ca.towerpulse.ui.menu.AppDestination
import ca.towerpulse.ui.menu.LevelCatalog
import ca.towerpulse.ui.menu.LevelSelectScreen
import ca.towerpulse.ui.menu.StartScreen

/**
 * Compose shell: Start → Level Select → Pulse match host.
 * Landscape is locked in the manifest.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                var destination by remember { mutableStateOf<AppDestination>(AppDestination.Start) }
                when (destination) {
                    AppDestination.Start -> StartScreen(
                        onPlay = { destination = AppDestination.LevelSelect },
                    )
                    AppDestination.LevelSelect -> LevelSelectScreen(
                        levels = LevelCatalog.cards(highestUnlocked = 3),
                        onBack = { destination = AppDestination.Start },
                        onSelect = { levelId -> launchMatch(levelId) },
                    )
                }
            }
        }
    }

    private fun launchMatch(levelId: Int) {
        startActivity(
            Intent(this, PulseDefenseActivity::class.java).putExtra(
                PulseDefenseActivity.EXTRA_LEVEL,
                levelId,
            ),
        )
    }
}
