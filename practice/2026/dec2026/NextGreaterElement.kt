/*
 * Dated: Dec-25, 2026
 *
 * Problem: Next Greater Element II (LC 503)
 * Difficulty: Medium
 *
 * Given a circular integer array nums, return an array where result[i]
 * is the next greater number for nums[i].
 *
 * The next greater number is the first strictly greater value found
 * while moving forward from i. After the last element, the search
 * continues from index 0. If no greater value exists, result[i] is -1.
 *
 * Return the greater value itself, not its index or distance.
 *
 * Examples:
 *
 * 1. nums = [1, 2, 1]
 *    Output: [2, -1, 2]
 *
 *    index:   0    1    2
 *           +----+----+----+
 *      +--> | 1  | 2  | 1  | --+
 *      |    +----+----+----+   |
 *      +------ wraps to 0 -----+
 *
 *    index 0: 1 -> 2              finds 2
 *    index 1: 2 -> 1 -> (wrap) 1  finds nothing
 *    index 2: 1 -> (wrap) 1 -> 2  finds 2
 *
 *    Explanation: The last 1 wraps around and finds 2.
 *    Nothing is greater than 2.
 *
 * 2. nums = [5, 4, 3, 2, 1]
 *    Output: [-1, 5, 5, 5, 5]
 *
 *    5
 *    |  4
 *    |  |  3
 *    |  |  |  2
 *    |  |  |  |  1
 *    0  1  2  3  4  --> wraps back to index 0
 *
 *    Explanation: Every element except 5 wraps around to reach 5.
 *
 * 3. nums = [7, 7, 7]
 *    Output: [-1, -1, -1]
 *    Explanation: Equal values are not strictly greater.
 *
 * Constraints:
 * - 1 <= nums.size <= 10000
 * - -1000000000 <= nums[i] <= 1000000000
 * - Each test array contains at most 20 elements.
 *
 * Target: O(n) time and O(n) space.
 */
fun nextGreaterElements(nums: IntArray): IntArray {
    val stack = ArrayDeque<Int>()
    val n = nums.size
    val result = IntArray(n)

    for (i in (2*n - 1) downTo 0) {
        val num = nums[i % n]

        while(stack.isNotEmpty() && stack.last() <= num) {
            stack.removeLast()
        }

        if (i < n) {
            result[i] = stack.lastOrNull() ?: -1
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
        val actual = nextGreaterElements(nums.copyOf())
        val passed = actual.contentEquals(expected)

        println("${if (passed) "PASS ✅" else "FAIL ❌"}: $name")
        println("Expected: ${expected.contentToString()}")
        println("Actual:   ${actual.contentToString()}")
        println()
    }

    // Standard test cases
    test("Standard example", intArrayOf(1, 2, 1), intArrayOf(2, -1, 2))
    test("Strictly decreasing", intArrayOf(5, 4, 3, 2, 1), intArrayOf(-1, 5, 5, 5, 5))
    test("Strictly increasing", intArrayOf(1, 2, 3, 4, 5), intArrayOf(2, 3, 4, 5, -1))

    // Additional test cases
    test("First greater, not the largest", intArrayOf(3, 1, 2, 9, 4), intArrayOf(9, 2, 9, -1, 9))
    test("Wrap-around needed", intArrayOf(8, 1, 6, 3, 4), intArrayOf(-1, 6, 8, 4, 8))
    test("Repeated maximum", intArrayOf(5, 2, 5, 1), intArrayOf(-1, 5, -1, 5))

    // Edge cases
    test("All equal", intArrayOf(7, 7, 7), intArrayOf(-1, -1, -1))
    test("Negative values", intArrayOf(-2, -5, -1, -4), intArrayOf(-1, -1, -1, -2))

    // Boundary cases
    test("Single element", intArrayOf(42), intArrayOf(-1))
    test(
        "Extreme values",
        intArrayOf(1000000000, -1000000000),
        intArrayOf(-1, 1000000000)
    )
}
