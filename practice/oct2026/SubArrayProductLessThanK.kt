/*
 * Dated: Oct-24, 2026
 *
 * LeetCode 713 — Subarray Product Less Than K
 * Difficulty: Medium
 *
 * Given an integer array nums containing positive integers
 * and an integer k, return the number of contiguous subarrays
 * whose product is strictly less than k.
 *
 * A subarray is a contiguous, non-empty sequence of elements.
 *
 * Examples:
 * nums = [10, 5, 2, 6], k = 100
 * Output: 8
 *
 * nums = [1, 2, 3], k = 0
 * Output: 0
 *
 * Constraints:
 * 1 <= nums.size <= 30,000
 * 1 <= nums[i] <= 1,000
 * 0 <= k <= 1,000,000
 */

fun numSubarrayProductLessThanK(nums: IntArray, k: Int): Int {
    if (k <= 1) return 0

    var product = 1
    var count = 0
    var left = 0
    
    for (right in nums.indices) {
        product *= nums[right]

        while (product >= k) {
            product /= nums[left++]
        }
        count += (right - left + 1)
    }

    return count
}

fun main() {

    data class TestCase(
        val nums: IntArray,
        val k: Int,
        val expected: Int
    )

    val tests = listOf(
        TestCase(intArrayOf(10, 5, 2, 6), 100, 8),
        TestCase(intArrayOf(1, 2, 3), 0, 0),
        TestCase(intArrayOf(1, 1, 1), 2, 6),
        TestCase(intArrayOf(1, 2, 3), 7, 6),
        TestCase(intArrayOf(5), 5, 0),
        TestCase(intArrayOf(5), 6, 1),
        TestCase(intArrayOf(2, 5, 3, 10), 30, 6),
        TestCase(intArrayOf(1, 2, 1, 2, 1), 3, 11),
        TestCase(intArrayOf(3, 4, 2, 1, 5), 20, 11),
        TestCase(intArrayOf(1, 1, 1, 1, 1, 1), 1, 0),
        TestCase(intArrayOf(2, 2, 2, 2), 16, 9),
        TestCase(intArrayOf(9, 9, 9), 82, 5)
    )

    var passed = 0

    tests.forEachIndexed { index, test ->
        val result = runCatching {
            numSubarrayProductLessThanK(test.nums, test.k)
        }

        val actual = result.getOrNull()
        val success = actual == test.expected

        if (success) passed++

        println(
            "Test ${index + 1}: " +
            if (success) "PASS ✅"
            else "FAIL ❌"
        )
        println("Expected: ${test.expected}, Actual: ${actual ?: result.exceptionOrNull()?.message}")
    }

    println("\nResult: $passed/${tests.size} tests passed")
}
