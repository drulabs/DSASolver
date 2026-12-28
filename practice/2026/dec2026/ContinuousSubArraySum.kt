/*
 * Dated: Dec-25, 2026
 *
 * Problem: Continuous Subarray Sum (LC 523)
 * Difficulty: Medium
 *
 * Given an integer array nums and an integer k, return true if nums has
 * a contiguous subarray of at least two elements whose sum is a
 * multiple of k. Otherwise, return false.
 *
 * An integer x is a multiple of k if x = n * k for some integer n.
 * 0 is always a multiple of k.
 *
 * Examples:
 *
 * 1. nums = [23, 2, 4, 6, 7], k = 6
 *    Output: true
 *    Explanation: [2, 4] has size 2 and sum 6.
 *
 * 2. nums = [23, 2, 6, 4, 7], k = 13
 *    Output: false
 *    Explanation: No subarray of size 2 or more has a sum that is a
 *    multiple of 13.
 *
 * 3. nums = [1, 6, 2], k = 6
 *    Output: false
 *    Explanation: [6] is a multiple of 6 but has only one element.
 *    The other sums are 7, 8 and 9.
 *
 * Constraints:
 * - 1 <= nums.size <= 100000
 * - 0 <= nums[i] <= 1000000000
 * - 1 <= k <= 2147483647
 * - The sum of a test array may exceed the Int range.
 * - Each test array contains at most 20 elements.
 *
 * Target: O(n) time.
 */

fun checkSubarraySum(nums: IntArray, k: Int): Boolean {
    val map = mutableMapOf<Int, Int>()
    map[0] = -1
    var sum = 0
    for (right in nums.indices) {
        sum += nums[right]
        val remainder = sum % k
        if (map.containsKey(remainder)) {
            val left = map[remainder]!!
            if (right - left >= 2) {
                return true
            }
        }
        map[remainder] = map[remainder] ?: right
    }
    return false
}

fun main() {
    fun test(
        name: String,
        nums: IntArray,
        k: Int,
        expected: Boolean
    ) {
        val actual = checkSubarraySum(nums.copyOf(), k)
        val passed = actual == expected

        println("${if (passed) "PASS ✅" else "FAIL ❌"}: $name")
        println("Expected: $expected")
        println("Actual:   $actual")
        println()
    }

    // Standard test cases
    test("Pair in the middle", intArrayOf(23, 2, 4, 6, 7), 6, true)
    test("Whole array", intArrayOf(23, 2, 6, 4, 7), 6, true)
    test("No valid subarray", intArrayOf(23, 2, 6, 4, 7), 13, false)

    // Additional test cases
    test("Valid subarray starts at index 0", intArrayOf(2, 4, 3), 6, true)
    test("Valid subarray at the end", intArrayOf(1, 1, 5, 4), 9, true)
    test("Only a single element qualifies", intArrayOf(1, 6, 2), 6, false)

    // Edge cases
    test("Two adjacent zeros", intArrayOf(5, 0, 0), 3, true)
    test("One zero is not enough", intArrayOf(1, 0), 2, false)
    test("Zero next to a multiple", intArrayOf(1, 6, 0), 6, true)
    test("k = 1 with two elements", intArrayOf(3, 8), 1, true)

    // Boundary cases
    test("Single element", intArrayOf(6), 6, false)
    test("Single zero", intArrayOf(0), 1, false)
    test(
        "Sum exceeds the Int range",
        intArrayOf(1000000000, 1000000000, 1000000000),
        2147483647,
        false
    )
}
