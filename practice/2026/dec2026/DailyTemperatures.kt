/*
 * Dated: Dec-29, 2026
 *
 * Problem: Daily Temperatures (LC 739)
 * Difficulty: Medium
 *
 * Given an integer array temperatures representing temperatures on
 * consecutive days, return an IntArray answer of the same length.
 * For each day i, answer[i] is the number of days until the first later
 * day with a strictly higher temperature. If no such day exists, use 0.
 *
 * Equal temperatures do not count as warmer. Days do not wrap around.
 * Do not modify the input array.
 *
 * Examples:
 *
 * 1. temperatures = [73, 74, 75, 71, 69, 72, 76, 73]
 *    Output: [1, 1, 4, 2, 1, 1, 0, 0]
 *    Explanation: Day 2 (75) first gets a warmer temperature on day 6
 *    (76), a wait of 4 days. Day 3 (71) waits 2 days for day 5 (72).
 *    Days 6 and 7 have no warmer future day. Day indices start at 0.
 *
 * 2. temperatures = [30, 40, 50, 60]
 *    Output: [1, 1, 1, 0]
 *    Explanation: Each day except the last is followed immediately
 *    by a warmer day. The last day has no later day.
 *
 * 3. temperatures = [70, 70, 71]
 *    Output: [2, 1, 0]
 *    Explanation: Both days at 70 must wait for the day at 71.
 *    The equal temperature on day 1 does not qualify for day 0.
 *
 * Constraints:
 * - 1 <= temperatures.size <= 100000
 * - 30 <= temperatures[i] <= 100
 * - Test fixtures below contain at most 20 elements each.
 */

fun dailyTemperatures(temperatures: IntArray): IntArray {
    val stack = ArrayDeque<Int>()
    val result = IntArray(temperatures.size)

    for (i in temperatures.lastIndex downTo 0) {
        val temperature = temperatures[i]
        while (stack.isNotEmpty() && temperatures[stack.last()] <= temperature) {
            stack.removeLast()
        }
        stack.lastOrNull()?.let { hotterIndex ->
            result[i] = hotterIndex - i
        }
        stack.addLast(i)
    }

    return result
}

fun main() {
    var passedCount = 0
    var failedCount = 0
    var unimplementedCount = 0

    fun test(
        name: String,
        temperatures: IntArray,
        expected: IntArray
    ) {
        val input = temperatures.copyOf()
        println("Test:     $name")
        println("Input:    ${temperatures.contentToString()}")
        println("Expected: ${expected.contentToString()}")

        try {
            val actual = dailyTemperatures(input)
            val unchanged = input.contentEquals(temperatures)
            val passed = actual.contentEquals(expected) && unchanged
            if (passed) passedCount++ else failedCount++

            println("Actual:   ${actual.contentToString()}")
            println("Input unchanged: $unchanged")
            println(if (passed) "PASS ✅" else "FAIL ❌")
        } catch (e: NotImplementedError) {
            unimplementedCount++
            println("Actual:   NotImplementedError: ${e.message}")
            println("FAIL ❌ (not implemented)")
        } catch (e: Exception) {
            failedCount++
            println("Actual:   $e")
            println("FAIL ❌ (threw an exception)")
        }

        println()
    }

    // Standard test cases
    test(
        "Mixed temperatures",
        intArrayOf(73, 74, 75, 71, 69, 72, 76, 73),
        intArrayOf(1, 1, 4, 2, 1, 1, 0, 0)
    )
    test("Increasing temperatures", intArrayOf(30, 40, 50, 60), intArrayOf(1, 1, 1, 0))
    test("Equal days before a warmer day", intArrayOf(70, 70, 71), intArrayOf(2, 1, 0))

    // Additional test cases
    test("Decreasing temperatures", intArrayOf(90, 80, 70, 60), intArrayOf(0, 0, 0, 0))
    test("All equal", intArrayOf(65, 65, 65, 65), intArrayOf(0, 0, 0, 0))
    test("Alternating temperatures", intArrayOf(60, 80, 60, 80, 60), intArrayOf(1, 0, 1, 0, 0))
    test("Warmer day at the end", intArrayOf(70, 60, 50, 40, 80), intArrayOf(4, 3, 2, 1, 0))
    test("Later equal maximum", intArrayOf(80, 60, 70, 80), intArrayOf(0, 1, 1, 0))
    test("First warmer day qualifies", intArrayOf(60, 70, 90), intArrayOf(1, 1, 0))
    test("Mixed repeated values", intArrayOf(70, 71, 70, 72, 71, 73), intArrayOf(1, 2, 1, 2, 1, 0))

    // Edge cases
    test("Single day", intArrayOf(50), intArrayOf(0))
    test("Two equal days", intArrayOf(70, 70), intArrayOf(0, 0))
    test("Two decreasing days", intArrayOf(71, 70), intArrayOf(0, 0))

    // Boundary cases
    test("Minimum and maximum temperatures", intArrayOf(30, 100), intArrayOf(1, 0))
    test("Maximum has no warmer day", intArrayOf(100, 30, 100), intArrayOf(0, 1, 0))
    test("Twenty equal days", IntArray(20) { 30 }, IntArray(20))
    test(
        "Twenty days, warmer only at the end",
        intArrayOf(30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 100),
        intArrayOf(19, 18, 17, 16, 15, 14, 13, 12, 11, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1, 0)
    )

    println("Summary: $passedCount passed, $failedCount failed, $unimplementedCount not implemented")
    if (unimplementedCount > 0) {
        println("Exercise remains unimplemented; scaffold execution does not establish correctness.")
    }
}
