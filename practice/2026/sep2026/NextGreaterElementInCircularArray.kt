/*
Dated: Sept-21, 2026

Next Greater Element in a Circular Array

Given a circular integer array nums, return an array where result[i]
contains the next greater element for nums[i].

The next greater element is the first element encountered while moving
forward through the array that is strictly greater than nums[i].

Because the array is circular, after the last element you continue
searching from the beginning.

If no greater element exists, result[i] should be -1.

Examples:
nums = [1, 2, 1]
output = [2, -1, 2]

nums = [5, 4, 3, 2, 1]
output = [-1, 5, 5, 5, 5]

Constraints:
- 1 <= nums.size <= 100_000
- -1_000_000_000 <= nums[i] <= 1_000_000_000
*/

fun solve(nums: IntArray): IntArray {
    val stack = ArrayDeque<Int>()
    val n = nums.size
    val result = IntArray(n) { -1 }
    
    for (i in 2*n - 1 downTo 0) {
        val num = nums[i % n]
        while (stack.isNotEmpty() && stack.last() <= num) {
            stack.removeLast()
        }
        if (i < n && stack.isNotEmpty()) {
            result[i] = stack.last()
        }
        stack.addLast(num)
    }
    
    return result
}

fun main() {

    fun test(
        name: String,
        nums: IntArray,
        expected: IntArray
    ) {
        val actual = solve(nums)
        val passed = actual.contentEquals(expected)

        println("$name: ${if (passed) "PASS ✅" else "FAIL ❌"}")
        println("--------------------------------------")
        println("  nums     = ${nums.contentToString()}")
        println("  expected = ${expected.contentToString()}")
        println("  actual   = ${actual.contentToString()}")
        println("--------------------------------------")
    }

    test(
        "Basic circular",
        intArrayOf(1, 2, 1),
        intArrayOf(2, -1, 2)
    )

    test(
        "Descending",
        intArrayOf(5, 4, 3, 2, 1),
        intArrayOf(-1, 5, 5, 5, 5)
    )

    test(
        "Ascending",
        intArrayOf(1, 2, 3, 4, 5),
        intArrayOf(2, 3, 4, 5, -1)
    )

    test(
        "Duplicates",
        intArrayOf(2, 2, 3, 2),
        intArrayOf(3, 3, -1, 3)
    )

    test(
        "All equal",
        intArrayOf(7, 7, 7, 7),
        intArrayOf(-1, -1, -1, -1)
    )

    test(
        "Single element",
        intArrayOf(42),
        intArrayOf(-1)
    )

    test(
        "Wrap-around required",
        intArrayOf(8, 1, 2, 3, 4),
        intArrayOf(-1, 2, 3, 4, 8)
    )

    test(
        "Negative values",
        intArrayOf(-2, -5, -1, -4),
        intArrayOf(-1, -1, -1, -2)
    )
}
