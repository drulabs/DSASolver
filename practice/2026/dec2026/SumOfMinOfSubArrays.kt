
/*
 * Date: Dec 30, 2026
 * Problem: LC 907 - Sum of Subarray Minimums
 * Difficulty: Medium
 *
 * Given an integer array arr, find the sum of the minimum
 * element of every contiguous, non-empty subarray of arr.
 *
 * Since the answer may be large, return it modulo 10^9 + 7.
 *
 * Example 1:
 * Input: arr = [3, 1, 2, 4]
 * Output: 17
 *
 * Explanation:
 * Subarrays and their minimums:
 * [3]          -> 3
 * [1]          -> 1
 * [2]          -> 2
 * [4]          -> 4
 * [3, 1]       -> 1
 * [1, 2]       -> 1
 * [2, 4]       -> 2
 * [3, 1, 2]    -> 1
 * [1, 2, 4]    -> 1
 * [3, 1, 2, 4] -> 1
 *
 * Sum = 3 + 1 + 2 + 4 + 1 + 1 + 2 + 1 + 1 + 1 = 17
 *
 * Example 2:
 * Input: arr = [11, 81, 94, 43, 3]
 * Output: 444
 *
 * Example 3:
 * Input: arr = [2, 2]
 * Output: 6
 *
 * Explanation:
 * There are three non-empty subarrays:
 * [2], [2], [2, 2]
 * Each has a minimum of 2.
 * Sum = 2 + 2 + 2 = 6
 *
 * Constraints:
 * 1 <= arr.length <= 30_000
 * 1 <= arr[i] <= 30_000
 *
 * https://leetcode.com/problems/sum-of-subarray-minimums/
 */

private const val MOD = 1_000_000_007

private fun sumSubarrayMins(arr: IntArray): Int {
    val MOD = 1_000_000_007
    val stack = ArrayDeque<Int>()
    val minLefts = IntArray(arr.size) { -1 }
    val minRights = IntArray(arr.size) { arr.size }

    for (i in arr.lastIndex downTo 0) {
        val num = arr[i]
        while (stack.isNotEmpty() && arr[stack.last()] > num) {
            stack.removeLast()
        }
        stack.lastOrNull()?.let { minIndex ->
            minRights[i] = minIndex
        }
        stack.addLast(i)
    }
    stack.clear()
    for (i in arr.indices) {
        val num = arr[i]
        while (stack.isNotEmpty() && arr[stack.last()] >= num) {
            stack.removeLast()
        }
        stack.lastOrNull()?.let { minIndex ->
            minLefts[i] = minIndex
        }
        stack.addLast(i)
    }
    var result = 0
    for (i in arr.indices) {
        val leftChoices = i - minLefts[i]
        val rightChoices = minRights[i] - i
        val contributions = arr[i].toLong() * leftChoices * rightChoices
        result = ((result + contributions) % MOD).toInt()
    }
    return result
}

fun main() {
    data class TestCase(
        val input: IntArray,
        val expected: Int
    )

    val testCases = listOf(
        // Standard examples
        TestCase(intArrayOf(3, 1, 2, 4), 17),
        TestCase(intArrayOf(11, 81, 94, 43, 3), 444),

        // Single element
        TestCase(intArrayOf(1), 1),
        TestCase(intArrayOf(30000), 30000),

        // Two elements
        TestCase(intArrayOf(1, 2), 4),
        TestCase(intArrayOf(2, 1), 4),
        TestCase(intArrayOf(2, 2), 6),

        // Increasing and decreasing sequences
        TestCase(intArrayOf(1, 2, 3, 4, 5), 35),
        TestCase(intArrayOf(5, 4, 3, 2, 1), 35),

        // Equal elements
        TestCase(intArrayOf(2, 2, 2), 12),
        TestCase(intArrayOf(5, 5, 5, 5), 50),
        TestCase(intArrayOf(1, 1, 1, 1, 1), 15),

        // Non-adjacent duplicates
        TestCase(intArrayOf(2, 3, 2), 13),
        TestCase(intArrayOf(3, 1, 2, 4, 5, 2), 40),
        TestCase(intArrayOf(1, 3, 1, 3, 1), 19),

        // Mixed sequences
        TestCase(intArrayOf(3, 2, 1, 2, 3), 23),
        TestCase(intArrayOf(1, 5, 1), 10),
        TestCase(intArrayOf(5, 1, 5), 14),

        // Large inputs
        TestCase(IntArray(30_000) { 1 }, 450_015_000),
        TestCase(IntArray(30_000) { 20_000 }, 299_937_000),
        TestCase(IntArray(30_000) { 30_000 }, 449_905_500)
    )

    var passed = 0
    var failed = 0
    var unimplemented = 0

    println("DSA_TOTAL: ${testCases.size}")

    testCases.forEachIndexed { index, test ->
        val input = test.input.copyOf()

        val inputDescription = if (input.size <= 20) {
            input.contentToString()
        } else {
            "${input.take(20)} ... (size=${input.size})"
        }

        println("\nTest ${index + 1}")
        println("Input    : $inputDescription")
        println("Expected : ${test.expected}")

        try {
            val actual = sumSubarrayMins(input)
            val success = actual == test.expected

            println("Actual   : $actual")

            if (success) {
                passed++
                println("Result   : PASS ✅")
                println("DSA_RESULT: ${index + 1} PASS")
            } else {
                failed++
                println("Result   : FAIL ❌")
                println("DSA_RESULT: ${index + 1} FAIL")
            }
        } catch (e: NotImplementedError) {
            unimplemented++
            println("Actual   : Not implemented")
            println("Result   : UNIMPLEMENTED")
            println("DSA_RESULT: ${index + 1} UNIMPLEMENTED")
        } catch (e: Exception) {
            failed++
            println("Actual   : ${e.javaClass.simpleName}: ${e.message}")
            println("Result   : FAIL")
            println("DSA_RESULT: ${index + 1} FAIL")
        }
    }

    println("\n----------------------------------------")
    println("Total         : ${testCases.size}")
    println("Passed        : $passed")
    println("Failed        : $failed")
    println("Unimplemented : $unimplemented")
    println("----------------------------------------")

    println(
        "DSA_SUMMARY: total=${testCases.size} " +
            "passed=$passed failed=$failed " +
            "unimplemented=$unimplemented"
    )
}
