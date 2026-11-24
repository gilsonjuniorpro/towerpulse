package ca.towerpulse.ui.menu

/**
 * Campaign levels available from the menu. Locked entries stay visible but disabled
 * until progress unlocks them (Room slice wires real unlocks).
 */
data class LevelCard(
    val id: Int,
    val title: String,
    val subtitle: String,
    val unlocked: Boolean,
    val stars: Int = 0,
)

object LevelCatalog {
    const val COUNT = 12

    fun cards(
        highestUnlocked: Int = 1,
        starsByLevel: Map<Int, Int> = emptyMap(),
    ): List<LevelCard> =
        (1..COUNT).map { id ->
            LevelCard(
                id = id,
                title = "Sector $id",
                subtitle = when {
                    id <= 3 -> "Scout lane"
                    id <= 8 -> "Industrial ring"
                    else -> "Core breach"
                },
                unlocked = id <= highestUnlocked.coerceIn(1, COUNT),
                stars = starsByLevel[id] ?: 0,
            )
        }
}
