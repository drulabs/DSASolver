
/*
 * Dated: Oct-29, 2026 (recall Oct - 11)
 *
 * Problem: Last Stone Weight (LC 1046)
 * Difficulty: Easy
 *
 * You are given an array of positive integers, stones,
 * where stones[i] represents the weight of a stone.
 *
 * In each turn, choose the two heaviest stones and
 * smash them together.
 *
 * Let their weights be x and y, where x <= y.
 *
 * - If x == y, both stones are destroyed.
 * - If x != y, the stone weighing x is destroyed,
 *   and the other stone now weighs y - x.
 *
 * Continue until at most one stone remains.
 *
 * Return the weight of the last remaining stone,
 * or 0 if no stones remain.
 *
 * Examples:
 *
 * 1. stones = [2, 7, 4, 1, 8, 1]
 *    Output: 1
 *    Explanation: 8 and 7 leave 1; 4 and 2 leave 2;
 *    2 and 1 leave 1; 1 and 1 disappear.
 *    The remaining stone weighs 1.
 *
 * 2. stones = [1, 1]
 *    Output: 0
 *    Explanation: Both stones have equal weight,
 *    so both are destroyed.
 *
 * 3. stones = [5, 5, 5]
 *    Output: 5
 *    Explanation: Two stones weighing 5 disappear,
 *    leaving one stone weighing 5.
 *
 * Constraints:
 * - 1 <= stones.size <= 30
 * - 1 <= stones[i] <= 1000
 * - Each test contains at most 20 elements.
 */
import java.util.PriorityQueue

fun lastStoneWeight(stones: IntArray): Int {
    val pq = PriorityQueue<Int>(reverseOrder())
    pq.addAll(stones.toList())
    
    while (pq.size >= 2) {
        val stone1 = pq.poll()
        val stone2 = pq.poll()
        if (stone1 != stone2) {
            pq.offer(stone1-stone2)
        }
    }

    return if (pq.isNotEmpty()) pq.peek() else 0
}

fun main() {
    data class TestCase(
        val name: String,
        val stones: IntArray,
        val expected: Int
    )

    val tests = listOf(
        TestCase(
            "Standard example",
            intArrayOf(2, 7, 4, 1, 8, 1),
            1
        ),
        TestCase(
            "Single stone",
            intArrayOf(1),
            1
        ),
        TestCase(
            "Two equal stones",
            intArrayOf(1, 1),
            0
        ),
        TestCase(
            "Three different weights",
            intArrayOf(3, 7, 2),
            2
        ),
        TestCase(
            "Two pairs of stones",
            intArrayOf(10, 4, 2, 10),
            2
        ),
        TestCase(
            "All stones destroyed",
            intArrayOf(9, 3, 2, 10),
            0
        ),
        TestCase(
            "Three identical stones",
            intArrayOf(5, 5, 5),
            5
        ),
        TestCase(
            "Descending weights",
            intArrayOf(8, 7, 6, 5, 4),
            2
        ),
        TestCase(
            "One heavy stone and four light stones",
            intArrayOf(20, 1, 1, 1, 1),
            16
        ),
        TestCase(
            "Multiple collisions",
            intArrayOf(4, 3, 3, 2),
            0
        ),
        TestCase(
            "Four identical stones",
            intArrayOf(2, 2, 2, 2),
            0
        ),
        TestCase(
            "Five descending weights",
            intArrayOf(10, 9, 8, 7, 6),
            4
        ),
        TestCase(
            "Six odd weights",
            intArrayOf(1, 3, 5, 7, 9, 11),
            0
        ),
        TestCase(
            "Large weights",
            intArrayOf(100, 99, 1),
            0
        )
    )

    tests.forEachIndexed { index, test ->
        val result = runCatching {
            lastStoneWeight(test.stones.copyOf())
        }

        val actual = result.getOrNull()
        val passed = result.isSuccess &&
            actual == test.expected

        println(
            "Test ${index + 1}: " +
                if (passed) "PASS ✅" else "FAIL ❌"
        )
        println("Case: ${test.name}")
        println("Input: ${test.stones.contentToString()}")
        println("Expected: ${test.expected}")
        println(
            "Actual: " + if (result.isSuccess) {
                "$actual"
            } else {
                "ERROR: ${result.exceptionOrNull()?.message}"
            }
        )
        println()
    }
}
