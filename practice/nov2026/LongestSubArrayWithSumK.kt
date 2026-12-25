/*
 * Dated: Nov-06, 2026
 *
 * Problem: Longest Subarray with Sum K
 * Difficulty: Medium
 *
 * Given an integer array nums and an integer k,
 * find the maximum length of a contiguous subarray
 * whose sum equals k.
 *
 * The array may contain positive integers,
 * negative integers, and zeros.
 *
 * Return 0 if no qualifying subarray exists.
 *
 * Examples:
 *
 * 1. nums = [1, -1, 5, -2, 3], k = 3
 *    Output: 4
 *    Explanation: [1, -1, 5, -2] sums to 3.
 *    Its length is 4.
 *
 * 2. nums = [-2, -1, 2, 1], k = 1
 *    Output: 2
 *    Explanation: [-1, 2] sums to 1.
 *    Its length is 2.
 *
 * 3. nums = [1, 2, 3], k = 7
 *    Output: 0
 *    Explanation: No contiguous subarray sums to 7.
 *
 * 4. nums = [0, 0, 0], k = 0
 *    Output: 3
 *    Explanation: The entire array sums to 0.
 *
 * Constraints:
 * - 1 <= nums.size <= 100000
 * - -10000 <= nums[i] <= 10000
 * - -10^9 <= k <= 10^9
 * - Each test array contains at most 20 elements.
 *
 * Do not modify the input array.
 */

fun longestSubarrayWithSumK(nums: IntArray, k: Int): Int {
    val prefix = mutableMapOf<Int, Int>()
    prefix[0] = -1
    var sum = 0
    var maxLen = 0

    for (right in nums.indices) {
        sum += nums[right]
        prefix[sum - k]?.let { maxLen = maxOf(maxLen, right - it) }
        prefix.putIfAbsent(sum, right)
    }

    return maxLen
}

fun main() {
    fun test(
        name: String,
        nums: IntArray,
        k: Int,
        expected: Int
    ) {
        val original = nums.copyOf()
        val actual = longestSubarrayWithSumK(nums, k)
        val unchanged = nums.contentEquals(original)
        val passed = actual == expected && unchanged

        println("${if (passed) "PASS ✅" else "FAIL ❌"}: $name")
        println("Expected: $expected")
        println("Actual:   $actual")
        println("Input unchanged: $unchanged")
        println()
    }

    test(
        "Standard example",
        intArrayOf(1, -1, 5, -2, 3),
        3, 4
    )

    test(
        "Negative and positive values",
        intArrayOf(-2, -1, 2, 1),
        1, 2
    )

    test(
        "No matching subarray",
        intArrayOf(1, 2, 3),
        7, 0
    )

    test(
        "All zeros",
        intArrayOf(0, 0, 0),
        0, 3
    )

    test(
        "Entire array matches",
        intArrayOf(2, -1, 3, -2, 4),
        6, 5
    )

    test(
        "Single matching element",
        intArrayOf(5),
        5, 1
    )

    test(
        "Single nonmatching element",
        intArrayOf(-5),
        5, 0
    )

    test(
        "Repeated positive values",
        intArrayOf(2, 2, 2, 2, 2),
        6, 3
    )

    test(
        "Zero target with cancellations",
        intArrayOf(1, -1, 2, -2, 3, -3),
        0, 6
    )

    test(
        "Negative target",
        intArrayOf(3, -4, -2, 5, -1),
        -6, 2
    )

    test(
        "Longest match not first match",
        intArrayOf(3, 1, -1, 2, -2, 3),
        3, 5
    )

    test(
        "Leading and trailing zeros",
        intArrayOf(0, 0, 3, -1, 1, 0, 0),
        3, 7
    )

    test(
        "All negative values",
        intArrayOf(-1, -2, -3, -4, -5),
        -9, 3
    )

    test(
        "Multiple matching subarrays",
        intArrayOf(1, 2, -1, 1, 2, -1, 1),
        3, 5
    )

    test(
        "Large magnitude values",
        intArrayOf(10000, -10000, 9999, -9999, 7),
        7, 5
    )

    test(
        "Mixed twenty elements",
        intArrayOf(
            1, -1, 2, -2, 3,
            -3, 4, -4, 5, -5,
            6, -6, 7, -7, 8,
            -8, 9, -9, 10, -10
        ),
        0, 20
    )
}
