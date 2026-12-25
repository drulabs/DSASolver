/*
 * Dated: Nov-07, 2026
 *
 * Problem: Next Greater Element II (LC 503)
 * Difficulty: Medium
 *
 * Given a circular integer array nums, return an array
 * where answer[i] is the first strictly greater element
 * encountered after nums[i].
 *
 * A circular array wraps around from the last element
 * to the first element.
 *
 * If no greater element exists, answer[i] must be -1.
 *
 * Examples:
 *
 * 1. nums = [1, 2, 1]
 *    Output: [2, -1, 2]
 *    Explanation: Both occurrences of 1 encounter 2.
 *    No element is greater than 2.
 *
 * 2. nums = [1, 2, 3, 4, 3]
 *    Output: [2, 3, 4, -1, 4]
 *    Explanation: The last 3 wraps around the array
 *    and encounters 4.
 *
 * 3. nums = [5, 4, 3, 2, 1]
 *    Output: [-1, 5, 5, 5, 5]
 *    Explanation: Every element except 5 encounters
 *    a greater element after wrapping around.
 *
 * Constraints:
 * - 1 <= nums.size <= 10000
 * - -10^9 <= nums[i] <= 10^9
 * - Each test array contains at most 20 elements.
 *
 * Do not modify the input array.
 */

fun nextGreaterElements(nums: IntArray): IntArray {
    val stack = ArrayDeque<Int>()
    val n = nums.size
    val result = IntArray(n) { -1 }

    for (i in (2 * n - 1) downTo 0) {
        while(stack.isNotEmpty() && stack.last() <= nums[i % n]) {
            stack.removeLast()
        }
        if (i < n && stack.isNotEmpty())
            result[i] = stack.last()
        stack.addLast(nums[i % n])
    }

    return result
}

fun main() {
    fun test(
        name: String,
        nums: IntArray,
        expected: IntArray
    ) {
        val original = nums.copyOf()
        val actual = nextGreaterElements(nums)
        val unchanged = nums.contentEquals(original)
        val passed = actual.contentEquals(expected) && unchanged

        println("${if (passed) "PASS ✅" else "FAIL ❌"}: $name")
        println("Expected: ${expected.contentToString()}")
        println("Actual:   ${actual.contentToString()}")
        println("Input unchanged: $unchanged")
        println()
    }

    test(
        "Standard example",
        intArrayOf(1, 2, 1),
        intArrayOf(2, -1, 2)
    )

    test(
        "Increasing then decreasing",
        intArrayOf(1, 2, 3, 4, 3),
        intArrayOf(2, 3, 4, -1, 4)
    )

    test(
        "Strictly decreasing",
        intArrayOf(5, 4, 3, 2, 1),
        intArrayOf(-1, 5, 5, 5, 5)
    )

    test(
        "Strictly increasing",
        intArrayOf(1, 2, 3, 4, 5),
        intArrayOf(2, 3, 4, 5, -1)
    )

    test(
        "Single element",
        intArrayOf(7),
        intArrayOf(-1)
    )

    test(
        "All equal",
        intArrayOf(4, 4, 4, 4),
        intArrayOf(-1, -1, -1, -1)
    )

    test(
        "Two increasing elements",
        intArrayOf(1, 2),
        intArrayOf(2, -1)
    )

    test(
        "Two decreasing elements",
        intArrayOf(2, 1),
        intArrayOf(-1, 2)
    )

    test(
        "Negative numbers",
        intArrayOf(-3, -2, -1),
        intArrayOf(-2, -1, -1)
    )

    test(
        "Mixed negative and positive",
        intArrayOf(-1, 3, -2, 4, 0),
        intArrayOf(3, 4, 4, -1, 3)
    )

    test(
        "Duplicate maximum",
        intArrayOf(5, 1, 5, 2),
        intArrayOf(-1, 5, -1, 5)
    )

    test(
        "Wrap around to first element",
        intArrayOf(9, 1, 2, 3),
        intArrayOf(-1, 2, 3, 9)
    )

    test(
        "Alternating values",
        intArrayOf(2, 1, 2, 1, 2),
        intArrayOf(-1, 2, -1, 2, -1)
    )

    test(
        "Zeros and negative values",
        intArrayOf(0, -1, -2, 0),
        intArrayOf(-1, 0, 0, -1)
    )

    test(
        "Repeated peaks",
        intArrayOf(3, 1, 4, 2, 5, 1),
        intArrayOf(4, 4, 5, 5, -1, 3)
    )

    test(
        "Twenty elements",
        intArrayOf(
            1, 2, 3, 4, 5,
            6, 7, 8, 9, 10,
            10, 9, 8, 7, 6,
            5, 4, 3, 2, 1
        ),
        intArrayOf(
            2, 3, 4, 5, 6,
            7, 8, 9, 10, -1,
            -1, 10, 9, 8, 7,
            6, 5, 4, 3, 2
        )
    )
}
