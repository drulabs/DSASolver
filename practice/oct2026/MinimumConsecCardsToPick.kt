/*
Dated: Oct-07, 2026

Minimum Consecutive Cards to Pick Up

You are given an integer array cards where cards[i] represents the value
of the i-th card.

You must pick up a contiguous group of cards that contains at least
two cards having the same value.

Return the minimum number of consecutive cards you need to pick up.
If it is impossible to find two equal cards, return -1.

Input:
- cards: IntArray containing the card values.

Output:
- The minimum length of a contiguous subarray containing two equal values,
  or -1 if no such subarray exists.

Constraints:
- 1 <= cards.size <= 100_000
- 0 <= cards[i] <= 1_000_000

Examples:

cards = [3, 4, 2, 3, 4, 7]
output = 4

cards = [1, 0, 5, 3]
output = -1
*/

fun solve(cards: IntArray): Int {
    val lastSeen = mutableMapOf<Int, Int>()

    var minCards = Int.MAX_VALUE

    for (i in cards.indices) {
        val card = cards[i]
        if (lastSeen.containsKey(card)) {
            minCards = minOf(minCards, i + 1 - lastSeen[card]!!)
        }
        lastSeen[card] = i
    }

    return if (minCards == Int.MAX_VALUE) -1 else minCards
}

fun runTest(
    testNumber: Int,
    cards: IntArray,
    expected: Int
) {
    try {
        val actual = solve(cards)

        if (actual == expected) {
            println("Test $testNumber: PASS ✅")
        } else {
            println("Test $testNumber: FAIL ❌")
        }
        println("---------------------------------")
        println("  Input:    ${cards.toList()}")
        println("  Expected: $expected")
        println("  Actual:   $actual")
        println("---------------------------------")
    } catch (e: NotImplementedError) {
        println("Test $testNumber: FAIL ❌ — solve() not implemented")
        println("  Input:    ${cards.toList()}")
        println("  Expected: $expected")
    }
}

fun main() {

    runTest(
        testNumber = 1,
        cards = intArrayOf(3, 4, 2, 3, 4, 7),
        expected = 4
    )

    runTest(
        testNumber = 2,
        cards = intArrayOf(1, 0, 5, 3),
        expected = -1
    )

    runTest(
        testNumber = 3,
        cards = intArrayOf(8, 8),
        expected = 2
    )

    runTest(
        testNumber = 4,
        cards = intArrayOf(1, 2, 3, 4, 1),
        expected = 5
    )

    runTest(
        testNumber = 5,
        cards = intArrayOf(1, 2, 6, 2, 1, 6),
        expected = 3
    )

    runTest(
        testNumber = 6,
        cards = intArrayOf(5),
        expected = -1
    )

    runTest(
        testNumber = 7,
        cards = intArrayOf(7, 1, 7, 7, 2, 1),
        expected = 2
    )

    runTest(
        testNumber = 8,
        cards = intArrayOf(10, 20, 30, 40, 50, 10),
        expected = 6
    )

    runTest(
        testNumber = 9,
        cards = intArrayOf(4, 9, 2, 4, 9, 4),
        expected = 3
    )
}
