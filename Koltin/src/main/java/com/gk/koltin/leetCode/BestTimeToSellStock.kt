package com.gk.koltin.leetCode

import kotlin.math.max

// Time complexity: O(n) and Space Complexity: O(1)
fun maxProfit(prices: Array<Int>): Int {
    var minPrice = prices[0]
    var profit = 0
    for (price in prices) {
        if (price < minPrice) {
            minPrice = price
        } else {
            val maxProfit = price - minPrice
            profit = if (maxProfit > profit) maxProfit else profit
        }
    }
    return profit
}

// Time complexity: O(n) and Space Complexity: O(1)
fun maxProfit2(prices: Array<Int>): Int {
    var minPrice = prices[0]
    return prices.fold(0) { profit, price ->
        if (price < minPrice) {
            minPrice = price
            profit
        } else {
            max(profit, price - minPrice)
        }
    }
}


fun main() {
    val array = arrayOf(7, 1, 5, 3, 6, 4)
    println(maxProfit(array))
    println(maxProfit2(array))
}
