
/*
 * Dated: November 3, 2026
 *
 * LeetCode 347 — Top K Frequent Elements
 * Difficulty: Medium
 *
 * Given an integer array nums and an integer k,
 * return the k most frequent elements.
 *
 * The answer is guaranteed to be unique.
 * Elements may be returned in any order.
 *
 * Example 1:
 * Input: nums = [1, 1, 1, 2, 2, 3], k = 2
 * Output: [1, 2]
 * Explanation:
 * 1 occurs 3 times, 2 occurs 2 times, and 3 occurs
 * once. The two most frequent elements are 1 and 2.
 *
 * Example 2:
 * Input: nums = [4, 4, 5, 5, 5, 6, 6, 6, 6], k = 1
 * Output: [6]
 * Explanation:
 * 6 appears 4 times, more than any other element.
 *
 * Example 3:
 * Input: nums = [-1, -1, 2, 2, 2, 3], k = 2
 * Output: [2, -1]
 * Explanation:
 * 2 occurs 3 times and -1 occurs twice.
 * Both belong in the answer. Their order does not matter.
 *
 * Constraints:
 * 1 <= nums.size <= 100000
 * -10000 <= nums[i] <= 10000
 * 1 <= k <= number of distinct elements
 * The answer is guaranteed to be unique.
 */
import java.util.PriorityQueue

fun topKFrequent(nums: IntArray, k: Int): IntArray {
    val map = mutableMapOf<Int, Int>()
    val pq = PriorityQueue<Pair<Int, Int>>(compareBy { it.first })

    for (num in nums) {
        map[num] = (map[num] ?: 0) + 1
    }

    for ((num, freq) in map) {
        pq.offer(freq to num)
        if (pq.size > k)
            pq.poll()
    }

    return pq.map { it.second }.toIntArray()
}

fun main() {
    data class TestCase(
        val nums: IntArray,
        val k: Int,
        val expected: IntArray
    )

    val tests = listOf(
        TestCase(
            intArrayOf(1, 1, 1, 2, 2, 3),
            2, intArrayOf(1, 2)
        ),
        TestCase(
            intArrayOf(4, 4, 5, 5, 5, 6, 6, 6, 6),
            1, intArrayOf(6)
        ),
        TestCase(
            intArrayOf(-1, -1, 2, 2, 2, 3),
            2, intArrayOf(2, -1)
        ),
        TestCase(
            intArrayOf(7),
            1, intArrayOf(7)
        ),
        TestCase(
            intArrayOf(1, 2, 3, 4),
            4, intArrayOf(1, 2, 3, 4)
        ),
        TestCase(
            intArrayOf(0, 0, -1, -1, -1, 5),
            2, intArrayOf(-1, 0)
        ),
        TestCase(
            intArrayOf(9, 9, 9, 9, 8, 8, 8, 7, 7, 6),
            3, intArrayOf(9, 8, 7)
        ),
        TestCase(
            intArrayOf(-5, -5, -5, -2, -2, 0, 0, 0, 0),
            1, intArrayOf(0)
        ),
        TestCase(
            intArrayOf(3, 3, 3, 2, 2, 1),
            3, intArrayOf(1, 2, 3)
        ),
        TestCase(
            intArrayOf(10, 10, 20, 20, 20, 30, 30, 30, 30),
            2, intArrayOf(20, 30)
        )
    )

    for ((index, test) in tests.withIndex()) {
        val original = test.nums.copyOf()
        val actual = topKFrequent(test.nums, test.k)

        val correctResult = actual.size == test.k &&
            actual.toSet() == test.expected.toSet()

        val inputPreserved = test.nums.contentEquals(original)
        val passed = correctResult && inputPreserved

        println("----------------------------")
        println("Test ${index + 1}: ${if (passed) "PASS ✅" else "FAIL ❌"}")
        println("----------------------------")
        println("Input:    ${original.contentToString()}")
        println("k:        ${test.k}")
        println("Expected: ${test.expected.contentToString()}")
        println("Actual:   ${actual.contentToString()}")

        if (!inputPreserved) {
            println("ERROR: Input array was modified.")
        }

        println()
    }
}
