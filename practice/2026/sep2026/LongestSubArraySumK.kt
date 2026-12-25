/*
 * Daily DSA Drill — Longest Subarray With Sum K
 *
 * Given an integer array `nums` and an integer `k`, return the length of the
 * longest contiguous subarray whose elements sum exactly to `k`.
 *
 * The array may contain positive numbers, negative numbers, and zero.
 *
 * If no such subarray exists, return 0.
 *
 * Examples:
 *   nums = [1,-1,5,-2,3], k = 3 -> 4
 *   nums = [-2,-1,2,1],   k = 1 -> 2
 *
 * Constraints:
 *   1 <= nums.size <= 100_000
 *   -10_000 <= nums[i] <= 10_000
 *   -1_000_000_000 <= k <= 1_000_000_000
 */

fun solve(nums: IntArray, k: Int): Int {
    val prefix = mutableMapOf<Int, Int>()
    prefix[0] = -1
    var maxLen = 0
    var sum = 0

    for (right in nums.indices) {
        sum += nums[right]
        prefix[sum - k]?.let {
            maxLen = maxOf(maxLen, right - it)
        } 
        prefix[sum] = prefix[sum] ?: right
    }

    return maxLen
}

data class TestCase(
    val nums: IntArray,
    val k: Int,
    val expected: Int
)

fun main() {
    val tests = listOf(
        TestCase(
            nums = intArrayOf(1, -1, 5, -2, 3),
            k = 3,
            expected = 4
        ),
        TestCase(
            nums = intArrayOf(-2, -1, 2, 1),
            k = 1,
            expected = 2
        ),
        TestCase(
            nums = intArrayOf(1, 2, 3),
            k = 6,
            expected = 3
        ),
        TestCase(
            nums = intArrayOf(1, 2, 3),
            k = 7,
            expected = 0
        ),
        TestCase(
            nums = intArrayOf(0, 0, 0, 0),
            k = 0,
            expected = 4
        ),
        TestCase(
            nums = intArrayOf(3, -1, -2, 4, -4, 2, 2),
            k = 0,
            expected = 5
        ),
        TestCase(
            nums = intArrayOf(5),
            k = 5,
            expected = 1
        ),
        TestCase(
            nums = intArrayOf(2, -2, 2, -2, 2, -2),
            k = 0,
            expected = 6
        ),
        TestCase(
            nums = intArrayOf(-1, -1, 1, 1, -1, 1),
            k = 0,
            expected = 6
        )
    )

    tests.forEachIndexed { index, test ->
        val actual = solve(test.nums, test.k)
        val passed = actual == test.expected

        println(
            "Test ${index + 1}: ${ if (passed) "PASS ✅" else "FAIL ❌"} | expected=${test.expected}, actual=$actual"
        )
    }
}