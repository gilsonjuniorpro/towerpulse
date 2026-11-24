package ca.towerpulse.gameplay.economy

/**
 * Sell / refund rules for placed towers.
 *
 * Refund is a fraction of the paid cost (purchase + upgrades spent).
 */
object SellRules {
    /** Default refund rate (70% of spent gold). */
    const val DEFAULT_REFUND_RATE: Float = 0.7f

    /**
     * Gold returned when selling a tower that cost [spentGold] in total.
     *
     * @param spentGold purchase + upgrade gold paid (>= 0)
     * @param rate refund fraction in `0f..1f`
     */
    fun refundAmount(spentGold: Int, rate: Float = DEFAULT_REFUND_RATE): Int {
        require(spentGold >= 0) { "spentGold must be non-negative" }
        require(rate in 0f..1f) { "rate must be in 0..1" }
        // Integer percent avoids float rounding (e.g. 0.7f * 100 == 69.999…).
        val percent = kotlin.math.round(rate * 100f).toInt().coerceIn(0, 100)
        return (spentGold * percent) / 100
    }

    /**
     * Applies a sell: refunds into [wallet] and returns the amount credited.
     *
     * @param wallet match gold
     * @param spentGold total gold invested in the tower
     * @param rate refund fraction
     */
    fun sell(wallet: GoldWallet, spentGold: Int, rate: Float = DEFAULT_REFUND_RATE): Int {
        val amount = refundAmount(spentGold, rate)
        wallet.refund(amount)
        return amount
    }
}
