package ca.towerpulse.gameplay.meta

/** End-of-match result card fields. */
data class ResultCard(
    val score: Int,
    val wavesCleared: Int,
    val accuracy: Float,
    val credits: Int,
    val stars: Int,
) {
    init {
        require(stars in 0..3) { "stars must be 0..3" }
        require(accuracy in 0f..1f) { "accuracy must be 0..1" }
    }
}
