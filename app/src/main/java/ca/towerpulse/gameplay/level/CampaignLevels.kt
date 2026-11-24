package ca.towerpulse.gameplay.level

/** Registers all 15 campaign levels once. */
object CampaignLevels {
    fun registerAll() {
        LevelCatalog.clearForTests()
        LevelsSector1.register()
        LevelsSector2.register()
        LevelsSector3.register()
        LevelsSector4.register()
        LevelsSector5.register()
    }
}
