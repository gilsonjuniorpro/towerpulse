package ca.towerpulse.ui.menu

/**
 * In-app Compose destinations before the Pulse match host.
 */
sealed class AppDestination {
    data object Start : AppDestination()
    data object LevelSelect : AppDestination()
    data object HowToPlay : AppDestination()
}
