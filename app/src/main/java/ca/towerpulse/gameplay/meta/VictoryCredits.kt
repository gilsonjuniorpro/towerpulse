package ca.towerpulse.gameplay.meta

object VictoryCredits {
    fun earn(wavesCleared: Int, stars: Int, base: Int = 10): Int =
        base * wavesCleared + stars * 5
}
