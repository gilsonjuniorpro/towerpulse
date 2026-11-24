package ca.towerpulse.gameplay.level

import ca.towerpulse.match.DefensePlayfield
import ca.towerpulse.pulse.tile.TileLayer
import ca.towerpulse.pulse.tile.TileMap

/**
 * Builds empty [TileMap] fixtures for campaign sectors (no atlas yet).
 *
 * GID 0 everywhere — playable path/build overlays land in later slices.
 */
object SectorMapFixture {
    const val SECTOR1_COLUMNS = 25
    const val SECTOR1_ROWS = 15
    const val TILE = 32f

    /** Empty ground layer sized for the 800×480 letterbox (25×15 × 32). */
    fun sector1Empty(): TileMap {
        val gids = IntArray(SECTOR1_COLUMNS * SECTOR1_ROWS) { 0 }
        val layer = TileLayer("ground", SECTOR1_COLUMNS, SECTOR1_ROWS, gids)
        return TileMap(
            tileWidth = TILE,
            tileHeight = TILE,
            layers = listOf(layer),
            tileset = emptyMap(),
        )
    }

    /** Pixel size sanity for the letterbox playfield. */
    fun fitsPlayfield(map: TileMap): Boolean =
        map.pixelWidth <= DefensePlayfield.WIDTH + 0.01f &&
            map.pixelHeight <= DefensePlayfield.HEIGHT + 0.01f
}
