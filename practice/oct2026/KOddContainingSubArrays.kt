/*
Dated: Oct-11, 2026

LeetCode 1248 — Count Number of Nice Subarrays
Difficulty: Medium

Given an integer array nums and an integer k, return the number
of contiguous subarrays containing EXACTLY k odd numbers.

A subarray is a contiguous, non-empty sequence of elements.

IMPORTANT:
- Count subarrays, not distinct combinations.
- Even numbers may appear anywhere in a valid subarray.
- A subarray must contain exactly k odd numbers.
- Different starting or ending indices count as different subarrays.
- Do not modify the input array.

Examples:

Input:  nums = [1, 1, 2, 1, 1], k = 3
Output: 2

Input:  nums = [2, 4, 6], k = 1
Output: 0

Input:  nums = [2, 2, 2, 1, 2, 2, 1, 2, 2, 2], k = 2
Output: 16

Constraints:
- 1 <= nums.size <= 50_000
- 1 <= nums[i] <= 100_000
- 1 <= k <= nums.size

Challenge:
- O(n) time
*/

fun solve(nums: IntArray, k: Int): Int {
    val odds = mutableMapOf<Int, Int>()
    odds[0] = 1
    var count = 0
    var sum = 0

    for (right in nums.indices) {
        sum += nums[right] % 2
        count += (odds[sum - k] ?: 0)
        odds[sum] = (odds[sum] ?: 0) + 1
    }

    return count
}

fun runTest(
    number: Int,
    input: IntArray,
    k: Int,
    expected: Int
) {
    try {
        val original = input.copyOf()
        val actual = solve(input, k)
        val passed = actual == expected && input.contentEquals(original)

        println("----------------------------")
        println("Test $number: ${if (passed) "PASS ✅" else "FAIL ❌"}")
        println("----------------------------")
        println("  Input:    ${original.toList()}")
        println("  k:        $k")
        println("  Expected: $expected")
        println("  Actual:   $actual")

        if (!input.contentEquals(original)) {
            println("  ERROR: Input array was modified.")
        }
    } catch (e: NotImplementedError) {
        println("----------------------------")
        println("Test $number: FAIL ❌ — Not implemented")
        println("----------------------------")
    }
}

fun main() {

    runTest(
        1,
        intArrayOf(1, 1, 2, 1, 1),
        3,
        2
    )

    runTest(
        2,
        intArrayOf(2, 4, 6),
        1,
        0
    )

    runTest(
        3,
        intArrayOf(2, 2, 2, 1, 2, 2, 1, 2, 2, 2),
        2,
        16
    )

    runTest(
        4,
        intArrayOf(1),
        1,
        1
    )

    runTest(
        5,
        intArrayOf(2),
        1,
        0
    )

    runTest(
        6,
        intArrayOf(1, 3, 5, 7),
        2,
        3
    )

    runTest(
        7,
        intArrayOf(2, 1, 2),
        1,
        4
    )

    runTest(
        8,
        intArrayOf(2, 2, 1, 2, 2),
        1,
        9
    )

    runTest(
        9,
        intArrayOf(1, 2, 1, 2, 1),
        2,
        4
    )

    runTest(
        10,
        intArrayOf(2, 4, 1, 6, 3, 8, 5, 10),
        3,
        6
    )

    runTest(
        11,
        intArrayOf(1, 2, 3, 4, 5, 6, 7),
        4,
        1
    )

    runTest(
        12,
        intArrayOf(2, 2, 2, 2, 1),
        1,
        5
    )
}
