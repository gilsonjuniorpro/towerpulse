package ca.towerpulse.ui.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.lifecycleScope
import ca.towerpulse.TowerPulseApp
import ca.towerpulse.data.ProgressSnapshot
import ca.towerpulse.match.PulseDefenseActivity
import ca.towerpulse.ui.menu.AppDestination
import ca.towerpulse.ui.menu.HowToPlayScreen
import ca.towerpulse.ui.menu.LevelCatalog
import ca.towerpulse.ui.menu.LevelSelectScreen
import ca.towerpulse.ui.menu.StartScreen
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * Compose shell: Start → Level Select → Pulse match host.
 * Progress (unlocks/stars/credits) is loaded from Room and refreshed after matches.
 */
class MainActivity : ComponentActivity() {
    private val progress get() = (application as TowerPulseApp).progress

    private var destination by mutableStateOf<AppDestination>(AppDestination.Start)
    private var snapshot by mutableStateOf(ProgressSnapshot(0, 1, emptyMap()))

    private val matchLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            val data = result.data ?: return@registerForActivityResult
            val levelId = data.getIntExtra(PulseDefenseActivity.EXTRA_LEVEL, 1)
            val victory = data.getBooleanExtra(PulseDefenseActivity.EXTRA_VICTORY, false)
            val stars = data.getIntExtra(PulseDefenseActivity.EXTRA_STARS, 0)
            val credits = data.getIntExtra(PulseDefenseActivity.EXTRA_CREDITS, 0)
            lifecycleScope.launch {
                if (victory) {
                    withContext(Dispatchers.IO) {
                        progress.recordVictory(levelId, stars, credits)
                    }
                }
                reloadProgress()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        lifecycleScope.launch { reloadProgress() }
        setContent {
            MaterialTheme {
                AnimatedContent(
                    targetState = destination,
                    transitionSpec = { fadeIn(tween(280)) togetherWith fadeOut(tween(200)) },
                    label = "destination",
                ) { target ->
                when (target) {
                    AppDestination.Start -> StartScreen(
                        credits = snapshot.credits,
                        onPlay = { destination = AppDestination.LevelSelect },
                        onHowTo = { destination = AppDestination.HowToPlay },
                    )
                    AppDestination.LevelSelect -> LevelSelectScreen(
                        levels = LevelCatalog.cards(
                            highestUnlocked = snapshot.highestUnlocked,
                            starsByLevel = snapshot.starsByLevel,
                        ),
                        credits = snapshot.credits,
                        onBack = { destination = AppDestination.Start },
                        onSelect = { levelId ->
                            matchLauncher.launch(
                                Intent(this@MainActivity, PulseDefenseActivity::class.java)
                                    .putExtra(PulseDefenseActivity.EXTRA_LEVEL, levelId),
                            )
                        },
                    )
                    AppDestination.HowToPlay -> HowToPlayScreen(
                        onBack = { destination = AppDestination.Start },
                    )
                }
                }
            }
        }
    }

    private suspend fun reloadProgress() {
        snapshot = withContext(Dispatchers.IO) { progress.snapshot() }
    }
}
