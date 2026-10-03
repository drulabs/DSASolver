/*
Dated: Sept-19, 2026

LeetCode 560 — Subarray Sum Equals K

Given an integer array nums and an integer k, return the total number
of continuous subarrays whose sum equals k.

A subarray must contain at least one element.

Input:
- nums: IntArray containing positive, negative, or zero values
- k: target sum

Output:
- Int representing the number of continuous subarrays whose sum equals k

Important:
- The same element may participate in multiple valid subarrays.
- Negative numbers and zero are allowed.

Constraints:
- 1 <= nums.size <= 20_000
- -1000 <= nums[i] <= 1000
- -10_000_000 <= k <= 10_000_000
*/

fun solve(nums: IntArray, k: Int): Int {
    val prefix = mutableMapOf<Int, Int>()
    prefix[0] = 1
    var count = 0
    var sum = 0
    
    for (num in nums) {
        sum += num
        count += prefix[sum - k] ?: 0
        prefix[sum] = (prefix[sum] ?: 0) + 1
    }

    return count
}

fun check(
    name: String,
    nums: IntArray,
    k: Int,
    expected: Int
) {
    val actual = solve(nums, k)

    if (actual == expected) {
        println("$name: PASS ✅")
    } else {
        println("$name: FAIL ❌")
    }
    println("--------------------------------------")
    println("  nums     = ${nums.contentToString()}")
    println("  k        = $k")
    println("  expected = $expected")
    println("  actual   = $actual")
    println("--------------------------------------")
}

fun main() {

    check(
        name = "Basic",
        nums = intArrayOf(1, 1, 1),
        k = 2,
        expected = 2
    )

    check(
        name = "Different lengths",
        nums = intArrayOf(1, 2, 3),
        k = 3,
        expected = 2
    )

    check(
        name = "Negative numbers",
        nums = intArrayOf(1, -1, 0),
        k = 0,
        expected = 3
    )

    check(
        name = "All zeros",
        nums = intArrayOf(0, 0, 0, 0),
        k = 0,
        expected = 10
    )

    check(
        name = "Repeated prefix sums",
        nums = intArrayOf(3, 4, 7, 2, -3, 1, 4, 2),
        k = 7,
        expected = 4
    )

    check(
        name = "Negative target",
        nums = intArrayOf(-1, -1, 1, -1),
        k = -1,
        expected = 5
    )

    check(
        name = "No matching subarray",
        nums = intArrayOf(2, 4, 6, 8),
        k = 5,
        expected = 0
    )
}