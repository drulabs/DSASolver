/*
Problem: Longest Subarray With Equal 0s and 1s

Given a binary array nums containing only 0 and 1,
return the maximum length of a contiguous subarray containing
an equal number of 0s and 1s.

Input:
- nums: IntArray containing only 0 and 1

Output:
- Int: maximum length of a contiguous subarray with equal 0s and 1s

Constraints:
- 1 <= nums.size <= 100_000
- nums[i] is either 0 or 1
*/

fun solve(nums: IntArray): Int {
    val map = mutableMapOf<Int, Int>()
    map[0] = -1
    var sum = 0
    var longest = 0

    for (i in nums.indices) {
        sum += if (nums[i] == 1) 1 else -1
        if (map.containsKey(sum)) {
            longest = maxOf(longest, i - map[sum]!!)
        } else {
            map[sum] = i
        }
    }
    return longest
}

fun main() {
    fun test(testNum: Int, nums: IntArray, expected: Int) {
        val actual = solve(nums)

        if (actual == expected) {
            println("Test $testNum: PASS ✅ | expected=$expected, actual=$actual")
        } else {
            println("Test $testNum: FAIL ❌ | expected=$expected, actual=$actual")
        }
    }

    test(
        testNum = 1,
        nums = intArrayOf(0, 1),
        expected = 2
    )

    test(
        testNum = 2,
        nums = intArrayOf(0, 1, 0),
        expected = 2
    )

    test(
        testNum = 3,
        nums = intArrayOf(0, 0, 1, 0, 0, 0, 1, 1),
        expected = 6
    )

    test(
        testNum = 4,
        nums = intArrayOf(1, 1, 1, 0, 0, 0),
        expected = 6
    )

    test(
        testNum = 5,
        nums = intArrayOf(1, 1, 1, 1),
        expected = 0
    )

    test(
        testNum = 6,
        nums = intArrayOf(0),
        expected = 0
    )

    test(
        testNum = 7,
        nums = intArrayOf(0, 1, 1, 0, 1, 1, 1, 0),
        expected = 4
    )

    test(
        testNum = 8,
        nums = intArrayOf(0, 0, 1, 1, 0, 1, 0, 1),
        expected = 8
    )
}