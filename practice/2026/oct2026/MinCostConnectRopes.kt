// Dated: Oct-12, 2026
//
// Minimum Cost to Connect Ropes
//
// You are given an array of positive integers representing rope lengths.
//
// You must connect all ropes into a single rope.
// Connecting two ropes of lengths a and b costs (a + b).
// The resulting rope has length (a + b) and can be connected again.
//
// Return the minimum total cost required to connect all ropes.
//
// Example:
// Input:  ropes = [4, 3, 2, 6]
// Output: 29
//
// Explanation:
// Connect 2 + 3 = 5  (cost 5)
// Connect 4 + 5 = 9  (cost 9)
// Connect 6 + 9 = 15 (cost 15)
// Total cost = 5 + 9 + 15 = 29
//
// Constraints:
// 1 <= ropes.size <= 100_000
// 1 <= ropes[i] <= 1_000_000_000
//
// Notes:
// - You may connect any two ropes at each step.
// - Return 0 if there is only one rope.
// - The total cost may exceed Int.MAX_VALUE.
import java.util.PriorityQueue

fun solve(ropes: IntArray): Long {
    val pq = PriorityQueue<Long>(ropes.map { it.toLong() }.toList())
    var total = 0L
    while (pq.size > 1) {
        val item1 = pq.poll()
        val item2 = pq.poll()
        val cost = item1 + item2
        total += cost
        pq.offer(cost)
    }
    return total
}

fun main() {
    data class TestCase(
        val testNumber: Int,
        val ropes: IntArray,
        val expected: Long
    )

    val tests = listOf(
        TestCase(
            1,
            intArrayOf(4, 3, 2, 6),
            29L
        ),
       TestCase(
            2,
            intArrayOf(1, 2, 3, 4, 5),
            33L
        ),
        TestCase(
            3,
            intArrayOf(5),
            0L
        ),
        TestCase(
            4,
            intArrayOf(1, 1),
            2L
        ),
        TestCase(
            5,
            intArrayOf(8, 4, 6, 12),
            58L
        ), 
        TestCase(
            6,
            intArrayOf(10, 10, 10, 10),
            80L
        ),
        TestCase(
            7,
            intArrayOf(1, 2, 3),
            9L
        ),
        TestCase(
            8,
            intArrayOf(1_000_000_000, 1_000_000_000, 1_000_000_000),
            5_000_000_000L
        ),
        TestCase(
            9,
            intArrayOf(1, 1, 1, 1, 1, 1),
            16L
        ),
        TestCase(
            10,
            intArrayOf(7, 3, 5, 1, 2),
            38L
        ),
        TestCase(
            11,
            intArrayOf(2, 2, 3, 3),
            20L
        ),
        TestCase(
            12,
            intArrayOf(9, 9, 9),
            45L
        )
    )

    var passed = 0

    tests.forEachIndexed { index, test ->
        try {
            val actual = solve(test.ropes.copyOf())
            val success = actual == test.expected

            if (success) {
                passed++
                println("Test ${test.testNumber}: PASS ✅")
            } else {
                println("Test ${test.testNumber}: FAIL ❌")
                println("  Input:    ${test.ropes.contentToString()}")
                println("  Expected: ${test.expected}")
                println("  Actual:   $actual")
            }
        } catch (e: Throwable) {
            println("Test ${index + 1}: FAIL ❌ (${e.message})")
        }
    }

    println("\nResult: $passed/${tests.size} passed")
}
