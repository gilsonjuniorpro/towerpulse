package ca.towerpulse.gameplay.level

/** One campaign level entry. */
data class LevelInfo(
    val number: Int,
    val biome: Biome,
    val waveCount: Int,
    val startingGold: Int,
    val startingLives: Int,
)

object LevelCatalog {
    private val levels = mutableListOf<LevelInfo>()

    fun all(): List<LevelInfo> = levels.toList()

    fun register(level: LevelInfo) {
        require(levels.none { it.number == level.number }) { "duplicate level ${level.number}" }
        levels += level
        levels.sortBy { it.number }
    }

    fun clearForTests() { levels.clear() }

    fun get(number: Int): LevelInfo? = levels.find { it.number == number }
}
