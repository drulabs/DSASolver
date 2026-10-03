/*
Problem: Maximum Size Subarray Sum Equals K

Given an integer array nums and an integer k, return the maximum
length of a contiguous subarray whose sum equals k.

Constraints:
- 1 <= nums.length <= 2 * 10^5
- -10^4 <= nums[i] <= 10^4
- -10^9 <= k <= 10^9
*/

class Solution {
    fun maxSubArrayLen(nums: IntArray, k: Int): Int {
        val prefix = mutableMapOf<Int, Int>()
        prefix[0] = -1
        var sum = 0
        var maxLen = 0

        for (i in nums.indices) {
            sum += nums[i]
            if (prefix.containsKey(sum - k)) {
                val len = i - prefix[sum - k]!!
                maxLen = maxOf(maxLen, len)
            }

            prefix[sum] = prefix[sum] ?: i
        }

        return maxLen
    }
}

private data class TestCase(
    val nums: IntArray,
    val k: Int,
    val expected: Int
)

fun main() {
    val tests = mutableListOf<TestCase>()

    // ------------------------------------------------------------
    // Test 1
    //
    // nums = [1, -1, 5, -2, 3]
    // k = 3
    //
    // Longest subarray:
    // [1, -1, 5, -2]
    //
    // expected = 4
    // ------------------------------------------------------------
    tests += TestCase(
        intArrayOf(1, -1, 5, -2, 3),
        3,
        4
    )

    // ------------------------------------------------------------
    // Test 2
    //
    // nums = [-2, -1, 2, 1]
    // k = 1
    //
    // Longest:
    // [-1, 2]
    //
    // expected = 2
    // ------------------------------------------------------------
    tests += TestCase(
        intArrayOf(-2, -1, 2, 1),
        1,
        2
    )

    // ------------------------------------------------------------
    // Test 3
    //
    // Entire array
    //
    // expected = 3
    // ------------------------------------------------------------
    tests += TestCase(
        intArrayOf(1, 2, 3),
        6,
        3
    )

    // ------------------------------------------------------------
    // Test 4
    //
    // No valid subarray
    //
    // expected = 0
    // ------------------------------------------------------------
    tests += TestCase(
        intArrayOf(1, 2, 3),
        7,
        0
    )

    // ------------------------------------------------------------
    // Test 5
    //
    // Multiple repeated prefix sums
    //
    // expected = 4
    // ------------------------------------------------------------
    tests += TestCase(
        intArrayOf(1, -1, 1, -1, 1),
        0,
        4
    )

    // ------------------------------------------------------------
    // Test 6
    //
    // All zeros
    //
    // expected = 4
    // ------------------------------------------------------------
    tests += TestCase(
        intArrayOf(0, 0, 0, 0),
        0,
        4
    )

    // ------------------------------------------------------------
    // Test 7
    //
    // Negative target
    //
    // expected = 2
    // ------------------------------------------------------------
    tests += TestCase(
        intArrayOf(-1, -1, -1, -1),
        -2,
        2
    )

    tests.forEachIndexed { index, test ->
        val actual = Solution().maxSubArrayLen(test.nums, test.k)

        println(
            "Test ${index + 1}: " +
                if (actual == test.expected)
                    "PASS"
                else
                    "FAIL (expected=${test.expected}, actual=$actual)"
        )
    }
}
