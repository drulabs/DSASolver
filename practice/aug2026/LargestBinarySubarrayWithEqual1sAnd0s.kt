/*
Problem: Contiguous Array

Given a binary array nums, return the maximum length of a contiguous subarray
containing an equal number of 0s and 1s.

Input:
- nums: IntArray containing only 0 and 1.

Output:
- An Int representing the maximum length of a contiguous subarray
  with the same number of 0s and 1s.

Constraints:
- 1 <= nums.size <= 50_000
- nums[i] is either 0 or 1
*/

fun solve(nums: IntArray): Int {
    val map = mutableMapOf<Int, Int>()
    map[0] = -1
    var max = 0
    var sum = 0

    for (i in nums.indices) {
        sum += if (nums[i] == 1) 1 else -1
        if (map.containsKey(sum)) {
            max = maxOf(max, i - map[sum]!!)
        }
        if (!map.containsKey(sum))
            map[sum] = i
    }

    return max
}

fun main() {
    fun test(nums: IntArray, expected: Int) {
        val actual = solve(nums)
        val pass = if (expected == actual) " PASS ✅" else " FAIL ❌"
        println(
            "nums=${nums.contentToString()} | expected=$expected | actual=$actual | $pass"
        )
    }

    // Normal cases
    test(intArrayOf(0, 1), 2)
    test(intArrayOf(0, 1, 0), 2)
    test(intArrayOf(0, 0, 1, 0, 0, 0, 1, 1), 6)

    // Entire array is valid
    test(intArrayOf(0, 1, 0, 1, 1, 0), 6)

    // Valid subarray is in the middle
    test(intArrayOf(1, 1, 0, 1, 0, 0, 1), 6)

    // No valid subarray
    test(intArrayOf(0, 0, 0, 0), 0)
    test(intArrayOf(1), 0)

    // Small edge cases
    test(intArrayOf(1, 0), 2)
    test(intArrayOf(1, 1), 0)

    // Tricky case with multiple possible balanced subarrays
    test(intArrayOf(0, 0, 1, 1, 0, 1, 1, 0, 0, 1), 10)
}