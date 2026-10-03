/*
Problem: Longest Consecutive Sequence

Given an unsorted array of integers nums, return the length of the longest
sequence of consecutive integer values.

The values in the sequence do not need to appear consecutively in the input.

Examples:

Input:
nums = [100, 4, 200, 1, 3, 2]

Output:
4

Explanation:
The longest consecutive sequence is [1, 2, 3, 4].


Input:
nums = [0, 3, 7, 2, 5, 8, 4, 6, 0, 1]

Output:
9


Constraints:
- 0 <= nums.size <= 100_000
- -1_000_000_000 <= nums[i] <= 1_000_000_000
- nums may contain duplicates
*/

fun solve(nums: IntArray): Int {
    if (nums.isEmpty()) return 0

        val set = nums.toHashSet()
        var longest = 0

        for (num in set) {
            if (!set.contains(num - 1)) {
                var currentNum = num
                var currentStreak = 1

                while (set.contains(currentNum + 1)) {
                    currentNum++
                    currentStreak++
                }

                longest = maxOf(longest, currentStreak)
            }
        }

        return longest
}

fun main() {
    fun test(nums: IntArray, expected: Int) {
        val actual = solve(nums)
        val pass = if (expected == actual) "PASS ✅" else "FAIL ❌"

        println(
            "nums=${nums.contentToString()} | " +
                "expected=$expected | actual=$actual | $pass"
        )
    }

    test(
        intArrayOf(100, 4, 200, 1, 3, 2),
        4
    )

    test(
        intArrayOf(0, 3, 7, 2, 5, 8, 4, 6, 0, 1),
        9
    )

    test(
        intArrayOf(),
        0
    )

    test(
        intArrayOf(5),
        1
    )

    test(
        intArrayOf(1, 2, 0, 1),
        3
    )

    test(
        intArrayOf(10, 5, 12, 3, 55, 30, 4, 11, 2),
        4
    )

    test(
        intArrayOf(-3, -2, -1, 0, 1, 10),
        5
    )

    test(
        intArrayOf(7, 7, 7, 7),
        1
    )

    test(
        intArrayOf(9, 1, 4, 7, 3, -1, 0, 5, 8, -2, 6),
        7
    )
}
