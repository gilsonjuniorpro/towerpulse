package ca.towerpulse.gameplay.level

/** Registers campaign levels 1–3 (Forge Yard). */
object LevelsSector1 {
    fun register() {
        LevelCatalog.register(LevelInfo(1, Biome.FORGE_YARD, waveCount = 3, startingGold = 120, startingLives = 20))
        LevelCatalog.register(LevelInfo(2, Biome.FORGE_YARD, waveCount = 4, startingGold = 130, startingLives = 20))
        LevelCatalog.register(LevelInfo(3, Biome.FORGE_YARD, waveCount = 5, startingGold = 140, startingLives = 18))
    }
}
