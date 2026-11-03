/*
 * Daily DSA Drill — Best Time to Buy and Sell Stock
 * Dated: November 1, 2026
 *
 * Example 1:
 * Input: [7, 1, 5, 3, 6, 4]
 * Output: 5
 * Explanation: Buy on day 2 at price 1 and
 * sell on day 5 at price 6. Profit = 6 - 1 = 5.
 *
 * Example 2:
 * Input: [7, 6, 4, 3, 1]
 * Output: 0
 * Explanation: Every later price is lower,
 * so no profitable transaction is possible.
 *
 * Example 3:
 * Input: [2, 4, 1]
 * Output: 2
 * Explanation: Buy at 2 and sell at 4.
 * Buying at 1 cannot produce a profit because
 * there are no subsequent days to sell.
 *
 * Constraints:
 * - 1 <= prices.size <= 100000
 * - 0 <= prices[i] <= 10000
 * - At most one buy and one sell.
 * - The buy must happen before the sell.
 */

fun maxProfit(prices: IntArray): Int {
    var biggest = 0
    var maxProfit = 0

    for (i in prices.lastIndex downTo 0) {
        biggest = maxOf(biggest, prices[i])
        maxProfit = maxOf(maxProfit, biggest - prices[i])
    }

    return maxProfit
}

fun main() {
    data class TestCase(
        val name: String,
        val prices: IntArray,
        val expected: Int
    )

    val tests = listOf(
        TestCase(
            "Standard example",
            intArrayOf(7, 1, 5, 3, 6, 4), 5
        ),
        TestCase(
            "Strictly decreasing",
            intArrayOf(7, 6, 4, 3, 1), 0
        ),
        TestCase(
            "Strictly increasing",
            intArrayOf(1, 2, 3, 4, 5), 4
        ),
        TestCase(
            "All prices equal",
            intArrayOf(3, 3, 3, 3), 0
        ),
        TestCase(
            "Single day",
            intArrayOf(5), 0
        ),
        TestCase(
            "Lowest price on last day",
            intArrayOf(2, 4, 1), 2
        ),
        TestCase(
            "Multiple valleys",
            intArrayOf(2, 1, 2, 1, 0, 1, 2), 2
        ),
        TestCase(
            "Best buy after earlier peak",
            intArrayOf(8, 2, 6, 1, 7), 6
        ),
        TestCase(
            "Highest price after earlier rise",
            intArrayOf(1, 10, 2, 12), 11
        ),
        TestCase(
            "Repeated opportunities",
            intArrayOf(9, 1, 8, 2, 7), 7
        ),
        TestCase(
            "Zero prices",
            intArrayOf(0, 0, 5, 0, 6), 6
        ),
        TestCase(
            "Same maximum at both ends",
            intArrayOf(10, 1, 10), 9
        ),
        TestCase(
            "Best sale before final minimum",
            intArrayOf(5, 2, 8, 1, 3), 6
        )
    )

    tests.forEachIndexed { index, test ->
        val actual = maxProfit(test.prices)
        val passed = actual == test.expected

        println(
            "Test ${index + 1}: " +
            if (passed) "PASS ✅" else "FAIL ❌"
        )
        println("Case: ${test.name}")
        println("Input: ${test.prices.contentToString()}")
        println("Expected: ${test.expected}")
        println("Actual: $actual")
        println()
    }
}
