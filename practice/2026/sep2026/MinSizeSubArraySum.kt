/*
Problem: Minimum Size Subarray Sum

Given an array of positive integers nums and a positive integer target,
return the minimum length of a contiguous subarray whose sum is greater than
or equal to target.

If no such subarray exists, return 0.

Input:
- target: positive Int
- nums: IntArray containing only positive integers

Output:
- Int representing the minimum qualifying subarray length

Constraints:
- 1 <= target <= 1_000_000_000
- 1 <= nums.size <= 100_000
- 1 <= nums[i] <= 100_000
*/

fun solve(target: Int, nums: IntArray): Int {
    var sum = 0
    var left = 0
    var minLen = Int.MAX_VALUE

    for (right in nums.indices) {
        sum += nums[right]
        while (sum >= target) {
            minLen = minOf(minLen, right - left + 1)
            sum -= nums[left++]
        }
    }

    if (minLen == Int.MAX_VALUE) 
        minLen = 0
    
    return minLen
}

fun main() {
    fun test(target: Int, nums: IntArray, expected: Int) {
        val actual = solve(target, nums)
        val pass = if (expected == actual) "PASS ✅" else "FAIL ❌"

        println(
            "target=$target | " +
                "nums=${nums.contentToString()} | " +
                "expected=$expected | actual=$actual | $pass"
        )
    }

    test(
        7,
        intArrayOf(2, 3, 1, 2, 4, 3),
        2
    )

    test(
        4,
        intArrayOf(1, 4, 4),
        1
    )

    test(
        11,
        intArrayOf(1, 1, 1, 1, 1, 1, 1, 1),
        0
    )

    test(
        15,
        intArrayOf(1, 2, 3, 4, 5),
        5
    )

    test(
        11,
        intArrayOf(1, 2, 3, 4, 5),
        3
    )

    test(
        6,
        intArrayOf(6),
        1
    )

    test(
        7,
        intArrayOf(6),
        0
    )

    test(
        8,
        intArrayOf(3, 1, 1, 1, 5, 1, 1),
        4
    )

    test(
        10,
        intArrayOf(1, 2, 3, 10, 1, 1),
        1
    )
}