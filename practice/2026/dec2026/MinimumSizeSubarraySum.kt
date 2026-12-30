/*
 * Dated: Dec-30, 2026
 *
 * Problem: Minimum Size Subarray Sum (LC 209)
 * Difficulty: Medium
 * Recall: Yes
 * Previous attempt: practice/2026/sep2026/MinSizeSubArraySum.kt
 *
 * Given an array of positive integers nums and a positive integer target,
 * return the minimum length of a contiguous subarray whose sum is greater
 * than or equal to target.
 *
 * If no such subarray exists, return 0.
 *
 * A subarray is a contiguous, non-empty sequence of elements within
 * the original array.
 *
 * Examples:
 *
 * 1. target = 7, nums = [2, 3, 1, 2, 4, 3]
 *    Output: 2
 *    Explanation: The subarray [4, 3] has sum 7. No individual element
 *    is greater than or equal to 7.
 *
 * 2. target = 4, nums = [1, 4, 4]
 *    Output: 1
 *    Explanation: Either occurrence of 4 forms a qualifying subarray
 *    of length 1.
 *
 * 3. target = 11, nums = [1, 1, 1, 1, 1, 1, 1, 1]
 *    Output: 0
 *    Explanation: The entire array has sum 8, so no contiguous subarray
 *    has a sum of at least 11.
 *
 * Constraints:
 * - 1 <= target <= 1000000000
 * - 1 <= nums.size <= 100000
 * - 1 <= nums[i] <= 10000
 * - Input preservation is not required.
 * - Test fixtures below contain at most 20 elements each.
 */

fun solve(target: Int, nums: IntArray): Int {
    var sum = 0
    var left = 0
    var result = Int.MAX_VALUE

    for (right in nums.indices) {
        sum += nums[right]

        while(sum >= target) {
            result = minOf(result, right - left + 1)
            sum -= nums[left++]
        }
    }

    return if (result == Int.MAX_VALUE) 0 else result
}

fun main() {
    data class TestCase(
        val name: String,
        val target: Int,
        val nums: IntArray,
        val expected: Int
    )

    val tests = listOf(
        TestCase(
            "Standard example",
            7,
            intArrayOf(2, 3, 1, 2, 4, 3),
            2
        ),
        TestCase(
            "Repeated elements equal to target",
            4,
            intArrayOf(1, 4, 4),
            1
        ),
        TestCase(
            "Target exceeds entire array sum",
            11,
            intArrayOf(1, 1, 1, 1, 1, 1, 1, 1),
            0
        ),
        TestCase(
            "Minimum valid input",
            1,
            intArrayOf(1),
            1
        ),
        TestCase(
            "Single element below target",
            9,
            intArrayOf(8),
            0
        ),
        TestCase(
            "Single element above target",
            6,
            intArrayOf(9),
            1
        ),
        TestCase(
            "Entire array required",
            20,
            intArrayOf(2, 5, 3, 4, 6),
            5
        ),
        TestCase(
            "Shortest subarray at the beginning",
            13,
            intArrayOf(8, 5, 1, 2, 3),
            2
        ),
        TestCase(
            "Shortest subarray in the middle",
            15,
            intArrayOf(1, 2, 7, 9, 3, 1),
            2
        ),
        TestCase(
            "Shortest subarray at the end",
            16,
            intArrayOf(2, 1, 3, 4, 5, 7),
            3
        ),
        TestCase(
            "Repeated values with sum above target",
            10,
            intArrayOf(3, 3, 3, 3, 3, 3),
            4
        ),
        TestCase(
            "Multiple shortest qualifying subarrays",
            9,
            intArrayOf(4, 5, 1, 6, 3),
            2
        ),
        TestCase(
            "Separated large elements",
            12,
            intArrayOf(6, 1, 1, 1, 6),
            5
        ),
        TestCase(
            "Varied positive values",
            17,
            intArrayOf(2, 4, 1, 6, 3, 8, 2, 1),
            3
        ),
        TestCase(
            "Maximum element values",
            20_000,
            intArrayOf(10_000, 10_000, 1),
            2
        ),
        TestCase(
            "Maximum target",
            1_000_000_000,
            intArrayOf(10_000, 10_000, 10_000, 10_000),
            0
        )
    )

    val total = tests.size
    var passed = 0
    var failed = 0
    var unimplemented = 0

    println("DSA_TOTAL: $total")

    tests.forEachIndexed { index, test ->
        val number = index + 1

        println("-".repeat(60))
        println("Test $number: ${test.name}")
        println("Input: target=${test.target}, nums=${test.nums.contentToString()}")
        println("Expected: ${test.expected}")

        val outcome = try {
            val actual = solve(test.target, test.nums.copyOf())
            println("Actual: $actual")

            if (actual == test.expected) {
                "PASS"
            } else {
                "FAIL"
            }
        } catch (_: NotImplementedError) {
            println("Actual: not implemented")
            "UNIMPLEMENTED"
        } catch (e: Exception) {
            println("Actual: ${e.javaClass.simpleName}: ${e.message}")
            "FAIL"
        }

        when (outcome) {
            "PASS" -> {
                passed++
                println("Result: PASS ✅")
            }
            "FAIL" -> {
                failed++
                println("Result: FAIL ❌")
            }
            "UNIMPLEMENTED" -> {
                unimplemented++
                println("Result: UNIMPLEMENTED")
            }
        }

        println("DSA_RESULT: $number $outcome")
    }

    println("=".repeat(60))
    println("Total: $total")
    println("Passed: $passed ✅")
    println("Failed: $failed ❌")
    println("Unimplemented: $unimplemented")
    println("=".repeat(60))

    println("DSA_SUMMARY: total=$total passed=$passed failed=$failed unimplemented=$unimplemented")

}
