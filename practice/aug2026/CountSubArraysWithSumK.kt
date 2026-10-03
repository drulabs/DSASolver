/*
 * DSA Revision Problem: Count Subarrays With Sum K
 *
 * Given an integer array nums and an integer k, return the number of
 * contiguous subarrays whose sum is exactly k.
 *
 * Input:
 * - nums: IntArray containing positive, negative, or zero values
 * - k: target sum
 *
 * Output:
 * - Number of contiguous subarrays whose elements sum to k
 *
 * Constraints:
 * - 1 <= nums.size <= 20_000
 * - -1_000 <= nums[i] <= 1_000
 * - -10^7 <= k <= 10^7
 */

private fun solve(nums: IntArray, k: Int): Int {
    val map = mutableMapOf<Int, Int>()
    map[0] = 1
    var sum = 0
    var count = 0

    for (i in nums.indices) {
        sum += nums[i]
        if (map.containsKey(sum - k)) {
            count += (map[sum - k] ?: 0)
        }
        map[sum] = (map[sum] ?: 0) + 1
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
        // [1, 1] appears twice
        TestCase(
            nums = intArrayOf(1, 1, 1),
            k = 2,
            expected = 2
        ),

        // [1, 2] and [3]
        TestCase(
            nums = intArrayOf(1, 2, 3),
            k = 3,
            expected = 2
        ),

        // Multiple overlapping subarrays
        TestCase(
            nums = intArrayOf(1, -1, 1, -1, 1),
            k = 0,
            expected = 6
        ),

        // Zeros create many valid subarrays
        TestCase(
            nums = intArrayOf(0, 0, 0),
            k = 0,
            expected = 6
        ),

        // Entire array is the only valid subarray
        TestCase(
            nums = intArrayOf(2, -1, 3, 4),
            k = 8,
            expected = 1
        ),

        // No valid subarray
        TestCase(
            nums = intArrayOf(5, 6, 7),
            k = 2,
            expected = 0
        ),

        // Single element
        TestCase(
            nums = intArrayOf(-5),
            k = -5,
            expected = 1
        ),

        // Negative numbers with several valid subarrays
        TestCase(
            nums = intArrayOf(3, 4, -7, 1, 3, 3, 1, -4),
            k = 7,
            expected = 4
        )
    )

    tests.forEachIndexed { index, test ->
        val actual = solve(test.nums, test.k)

        println(
            "Test ${index + 1}: " +
                "expected=${test.expected}, actual=$actual, " +
                if (actual == test.expected) "PASS" else "FAIL"
        )
    }
}