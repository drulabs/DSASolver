/*
Dated: Sept-22, 2026

Longest Subarray With At Most K Distinct Integers

Given an integer array nums and an integer k, return the length of the
longest contiguous subarray that contains at most k distinct integers.

Examples:
nums = [1, 2, 1, 2, 3], k = 2
output = 4

nums = [4, 4, 4], k = 1
output = 3

Constraints:
- 1 <= nums.size <= 100_000
- 0 <= k <= nums.size
- -1_000_000_000 <= nums[i] <= 1_000_000_000
*/

fun solve(nums: IntArray, k: Int): Int {
    var left = 0
    val seen = mutableMapOf<Int, Int>()
    var longest = 0

    for (right in nums.indices) {
        val num = nums[right]
        seen[num] = right
        while (seen.size > k) {
            if (seen[nums[left]] == left) {
                seen -= nums[left]
            }
            left++
        }
        longest = maxOf(longest, right - left + 1)
    }
    return longest
}

fun main() {

    fun test(
        name: String,
        nums: IntArray,
        k: Int,
        expected: Int
    ) {
        val actual = solve(nums, k)
        val passed = actual == expected

        println("$name: ${if (passed) "PASS ✅" else "FAIL ❌"}")
        println("--------------------------------------")
        println("  nums     = ${nums.contentToString()}")
        println("  k        = $k")
        println("  expected = $expected")
        println("  actual   = $actual")
        println("--------------------------------------")
    }

    test(
        "Basic",
        intArrayOf(1, 2, 1, 2, 3),
        2,
        4
    )

    test(
        "Single distinct value",
        intArrayOf(4, 4, 4),
        1,
        3
    )

    test(
        "Window changes multiple times",
        intArrayOf(1, 2, 1, 3, 4, 3, 5, 3, 3),
        2,
        4
    )

    test(
        "Entire array is valid",
        intArrayOf(1, 2, 3, 1, 2),
        3,
        5
    )

    test(
        "Only one distinct allowed",
        intArrayOf(1, 1, 2, 2, 2, 3, 3),
        1,
        3
    )

    test(
        "Every element different",
        intArrayOf(10, 20, 30, 40, 50),
        2,
        2
    )

    test(
        "Zero distinct allowed",
        intArrayOf(1, 1, 1),
        0,
        0
    )

    test(
        "Single element",
        intArrayOf(42),
        1,
        1
    )

    test(
        "Negative values",
        intArrayOf(-1, -2, -1, -3, -2, -2, -2),
        2,
        4
    )
}