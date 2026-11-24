package ca.towerpulse.gameplay.economy

/**
 * Match gold balance for buy / upgrade / sell.
 *
 * Mutate only from the defense loop.
 *
 * @param startingGold opening balance (>= 0)
 */
class GoldWallet(
    startingGold: Int = 0,
) {
    init {
        require(startingGold >= 0) { "startingGold must be non-negative" }
    }

    /** Current gold. */
    var balance: Int = startingGold
        private set

    /** Adds [amount] gold from kills or wave clear. */
    fun earn(amount: Int) {
        require(amount >= 0) { "amount must be non-negative" }
        balance += amount
    }

    /**
     * Spends [amount] when funds allow.
     *
     * @return true when the spend succeeded
     */
    fun trySpend(amount: Int): Boolean {
        require(amount >= 0) { "amount must be non-negative" }
        if (balance < amount) return false
        balance -= amount
        return true
    }

    /**
     * Refunds [amount] (sell / cancel).
     *
     * @param amount gold returned to the wallet
     */
    fun refund(amount: Int) {
        require(amount >= 0) { "amount must be non-negative" }
        balance += amount
    }

    /** True when [amount] can be spent. */
    fun canAfford(amount: Int): Boolean {
        require(amount >= 0) { "amount must be non-negative" }
        return balance >= amount
    }
}
