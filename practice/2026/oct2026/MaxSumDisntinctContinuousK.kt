/*
Dated: Oct-09, 2026

Title: Maximum Sum of Distinct Length-K Subarrays

Given an integer array nums and an integer k, find the maximum
sum of any contiguous subarray of exactly k elements where
all k elements are distinct.

A subarray is a contiguous sequence of elements within an array.

Return 0 if no subarray of length k contains k distinct elements.

Input:
- nums: IntArray
- k: Int

Output:
- Long: Maximum sum of a valid subarray, or 0 if none exists.

Constraints:
- 1 <= k <= nums.size <= 100_000
- 1 <= nums[i] <= 100_000
- The result may exceed Int.MAX_VALUE.

Example 1:
nums = [1, 5, 4, 2, 9, 9, 9]
k = 3
Output: 15

Explanation:
[4, 2, 9] contains 3 distinct elements.
Its sum is 15, the maximum among valid subarrays.

Example 2:
nums = [4, 4, 4]
k = 3
Output: 0

Explanation:
No subarray of length 3 contains distinct elements.
*/

fun solve(nums: IntArray, k: Int): Long {
    var maxSum = 0L
    var currentSum = 0L

    val freq = IntArray(100_001)
    var distinctCount = 0

    for (i in nums.indices) {
        val incoming = nums[i]
        currentSum += incoming

        if (freq[incoming] == 0) {
            distinctCount++
        }
        freq[incoming]++

        if (i >= k) {
            val outgoing = nums[i - k]
            currentSum -= outgoing
            freq[outgoing]--
            if (freq[outgoing] == 0) {
                distinctCount--
            }
        }

        if (i >= k - 1 && distinctCount == k) {
            maxSum = maxOf(maxSum, currentSum)
        }
    }

    return maxSum
}

fun runTest(
    testNumber: Int,
    nums: IntArray,
    k: Int,
    expected: Long
) {
    try {
        val actual = solve(nums, k)

        if (actual == expected) {
            println("Test $testNumber: PASS ✅")
        } else {
            println("Test $testNumber: FAIL ❌")
        }
        println("-----------------------------------")
        println("  Input:    ${nums.toList()}")
        println("  k:        $k")
        println("  Expected: $expected")
        println("  Actual:   $actual")
        println("-----------------------------------")
    } catch (e: NotImplementedError) {
        println("Test $testNumber: FAIL ❌ — solve() not implemented")
    } catch (e: Exception) {
        println("Test $testNumber: FAIL ❌ — ${e.message}")
    }
}

fun main() {

    runTest(
        testNumber = 1,
        nums = intArrayOf(1, 5, 4, 2, 9, 9, 9),
        k = 3,
        expected = 15L
    )

    runTest(
        testNumber = 2,
        nums = intArrayOf(4, 4, 4),
        k = 3,
        expected = 0L
    )

    runTest(
        testNumber = 3,
        nums = intArrayOf(1, 2, 3, 4, 5),
        k = 5,
        expected = 15L
    )

    runTest(
        testNumber = 4,
        nums = intArrayOf(5),
        k = 1,
        expected = 5L
    )

    runTest(
        testNumber = 5,
        nums = intArrayOf(1, 1, 1, 7, 8, 9),
        k = 3,
        expected = 24L
    )

    runTest(
        testNumber = 6,
        nums = intArrayOf(1, 2, 1, 2, 3),
        k = 3,
        expected = 6L
    )

    runTest(
        testNumber = 7,
        nums = intArrayOf(10, 1, 2, 3, 4),
        k = 2,
        expected = 11L
    )

    runTest(
        testNumber = 8,
        nums = intArrayOf(1, 2, 3, 2, 1, 4, 5),
        k = 3,
        expected = 10L
    )

    runTest(
        testNumber = 9,
        nums = intArrayOf(100000, 99999, 99998, 99997),
        k = 4,
        expected = 399994L
    )

    runTest(
        testNumber = 10,
        nums = intArrayOf(3, 3, 3, 3, 3),
        k = 1,
        expected = 3L
    )

    runTest(
        testNumber = 11,
        nums = intArrayOf(1, 2, 3, 4, 1, 2, 3, 10),
        k = 4,
        expected = 16L
    )

    runTest(
        testNumber = 12,
        nums = IntArray(100) { it + 1 },
        k = 100,
        expected = 5050L
    )
}
