
/*
 * Dated: Oct-28, 2026
 *
 * Problem: Subarray Sum Equals K (LC 560)
 * Difficulty: Medium
 *
 * Given an integer array nums and an integer k,
 * return the total number of contiguous, non-empty
 * subarrays whose sum equals k.
 *
 * Examples:
 *
 * 1. nums = [1, 1, 1], k = 2
 *    Output: 2
 *    Explanation: The subarrays at indices [0..1]
 *    and [1..2] both sum to 2.
 *
 * 2. nums = [1, 2, 3], k = 3
 *    Output: 2
 *    Explanation: [1, 2] and [3] both sum to 3.
 *
 * 3. nums = [1, -1, 0], k = 0
 *    Output: 3
 *    Explanation: [1, -1], [1, -1, 0], and [0]
 *    each have a sum of 0.
 *
 * Constraints:
 * - 1 <= nums.size <= 20000
 * - -1000 <= nums[i] <= 1000
 * - -10000000 <= k <= 10000000
 * - Each test contains at most 20 elements.
 */

fun subarraySum(nums: IntArray, k: Int): Int {
    val prefix = mutableMapOf<Int, Int>()
    prefix[0] = 1
    var count = 0
    var sum = 0

    for (i in nums.indices) {
        sum += nums[i]
        count += prefix[sum - k] ?: 0
        prefix[sum] = (prefix[sum] ?: 0) + 1
    }

    return count
}

fun main() {
    data class TestCase(
        val name: String,
        val nums: IntArray,
        val k: Int,
        val expected: Int
    )

    val tests = listOf(
        TestCase(
            "Two overlapping subarrays",
            intArrayOf(1, 1, 1),
            2,
            2
        ),
        TestCase(
            "Different subarray lengths",
            intArrayOf(1, 2, 3),
            3,
            2
        ),
        TestCase(
            "Negative numbers and zero",
            intArrayOf(1, -1, 0),
            0,
            3
        ),
        TestCase(
            "All zeros",
            intArrayOf(0, 0, 0),
            0,
            6
        ),
        TestCase(
            "Multiple matching subarrays",
            intArrayOf(3, 4, 7, 2, -3, 1, 4, 2),
            7,
            4
        ),
        TestCase(
            "Alternating positive and negative",
            intArrayOf(2, -2, 2, -2),
            0,
            4
        ),
        TestCase(
            "Repeated overlapping matches",
            intArrayOf(1, 2, 1, 2, 1),
            3,
            4
        ),
        TestCase(
            "Negative target",
            intArrayOf(-1, -1, 1),
            -1,
            3
        ),
        TestCase(
            "Single matching element",
            intArrayOf(5),
            5,
            1
        ),
        TestCase(
            "No matching subarray",
            intArrayOf(1, 2, 3),
            10,
            0
        ),
        TestCase(
            "Negative and positive cancellation",
            intArrayOf(-2, -1, 2, 1),
            1,
            2
        ),
        TestCase(
            "Entire array matches",
            intArrayOf(2, 3, -1, 4),
            8,
            1
        )
    )

    tests.forEachIndexed { index, test ->
        val result = runCatching {
            subarraySum(test.nums, test.k)
        }

        val actual = result.getOrNull()
        val passed = result.isSuccess &&
            actual == test.expected

        println(
            "Test ${index + 1}: " +
                if (passed) "PASS ✅" else "FAIL ❌"
        )
        println("Case: ${test.name}")
        println("Input: ${test.nums.contentToString()}, k=${test.k}")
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
