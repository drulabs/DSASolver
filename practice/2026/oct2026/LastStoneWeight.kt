/*
Dated: Oct-11, 2026

LeetCode 1046 — Last Stone Weight
Difficulty: Easy

You are given an array of integers stones, where stones[i]
represents the weight of the i-th stone.

In each turn, choose the two heaviest stones and smash them together.

Let their weights be x and y, where x <= y.

- If x == y, both stones are destroyed.
- If x != y, the stone weighing x is destroyed, and the stone
  weighing y has its weight reduced to y - x.

Continue until at most one stone remains.

Return the weight of the last remaining stone.
If no stones remain, return 0.

Input:
- stones: IntArray of positive stone weights.

Output:
- Int representing the final stone weight.

Constraints:
- 1 <= stones.size <= 30
- 1 <= stones[i] <= 1000

Examples:

Input:  [2, 7, 4, 1, 8, 1]
Output: 1

Input:  [1]
Output: 1

Input:  [3, 3]
Output: 0
*/
import java.util.PriorityQueue
import java.util.Collections.reverseOrder

fun solve(stones: IntArray): Int {
    val pq = PriorityQueue<Int>(reverseOrder())
    pq.addAll(stones.toList())

    while (pq.size > 1) {
        val top1 = pq.poll()
        val top2 = pq.poll()
        val left = top1 - top2
        if (left > 0)
            pq.offer(left)
    }

    return pq.poll() ?: 0
}

fun runTest(
    testNumber: Int,
    stones: IntArray,
    expected: Int
) {
    try {
        val actual = solve(stones)

        if (actual == expected) {
            println("Test $testNumber: PASS ✅")
        } else {
            println("Test $testNumber: FAIL ❌")
            println("  Input:    ${stones.toList()}")
            println("  Expected: $expected")
            println("  Actual:   $actual")
        }
    } catch (e: NotImplementedError) {
        println("Test $testNumber: FAIL ❌ — solve() not implemented")
        println("  Input:    ${stones.toList()}")
        println("  Expected: $expected")
    }
}

fun main() {

    runTest(
        testNumber = 1,
        stones = intArrayOf(2, 7, 4, 1, 8, 1),
        expected = 1
    )

    runTest(
        testNumber = 2,
        stones = intArrayOf(1),
        expected = 1
    )

    runTest(
        testNumber = 3,
        stones = intArrayOf(3, 3),
        expected = 0
    )

    runTest(
        testNumber = 4,
        stones = intArrayOf(5, 3),
        expected = 2
    )

    runTest(
        testNumber = 5,
        stones = intArrayOf(10, 10, 10, 10),
        expected = 0
    )

    runTest(
        testNumber = 6,
        stones = intArrayOf(10, 10, 10),
        expected = 10
    )

    runTest(
        testNumber = 7,
        stones = intArrayOf(1, 2, 3, 4, 5),
        expected = 1
    )

    runTest(
        testNumber = 8,
        stones = intArrayOf(9, 3, 2, 10),
        expected = 0
    )

    runTest(
        testNumber = 9,
        stones = intArrayOf(7, 7, 7, 7, 7),
        expected = 7
    )

    runTest(
        testNumber = 10,
        stones = intArrayOf(1, 1, 1, 1, 1, 1),
        expected = 0
    )
}