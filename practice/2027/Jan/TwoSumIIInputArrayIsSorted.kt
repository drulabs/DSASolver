/*
 * Dated: Jan-01, 2027
 *
 * Problem: Two Sum II - Input Array Is Sorted (LC 167)
 * Difficulty: Medium
 *
 * Given a 1-indexed integer array numbers sorted in non-decreasing
 * order and an integer target, return the indices of two distinct
 * elements whose sum equals target.
 *
 * Return an integer array [index1, index2] of length 2, where
 * 1 <= index1 < index2 <= numbers.length.
 *
 * Exactly one solution exists for every valid input. The same
 * element cannot be used twice.
 *
 * The solution must use only constant extra space.
 * There is no requirement to preserve the contents of numbers.
 *
 * Examples:
 *
 * 1. numbers = [2, 7, 11, 15], target = 9
 *    Output: [1, 2]
 *    Explanation: The values at positions 1 and 2 are 2 and 7.
 *    Their sum is 9.
 *
 * 2. numbers = [2, 3, 4], target = 6
 *    Output: [1, 3]
 *    Explanation: The values at positions 1 and 3 are 2 and 4.
 *    Their sum is 6.
 *
 * 3. numbers = [-1, 0], target = -1
 *    Output: [1, 2]
 *    Explanation: The two distinct positions contain -1 and 0.
 *    Their sum is -1.
 *
 * Constraints:
 * - 2 <= numbers.length <= 3 * 10^4
 * - -1000 <= numbers[i] <= 1000
 * - numbers is sorted in non-decreasing order.
 * - -1000 <= target <= 1000
 * - Exactly one valid pair of indices exists.
 */

fun solve(numbers: IntArray, target: Int): IntArray {
    var left = 0
    var right = numbers.lastIndex

    while (left < right) {
        val sum = numbers[left] + numbers[right]
        when {
            sum == target -> return intArrayOf(left + 1, right + 1)
            sum < target -> left++
            else -> right--
        }
    }
    error("No solution found")
}

fun main() {
    data class TestCase(
        val name: String,
        val numbers: IntArray,
        val target: Int,
        val expected: IntArray
    )

    val tests = listOf(
        TestCase(
            "Example 1 - First two positions",
            intArrayOf(2, 7, 11, 15),
            9,
            intArrayOf(1, 2)
        ),
        TestCase(
            "Example 2 - First and last positions",
            intArrayOf(2, 3, 4),
            6,
            intArrayOf(1, 3)
        ),
        TestCase(
            "Example 3 - Minimum length with a negative value",
            intArrayOf(-1, 0),
            -1,
            intArrayOf(1, 2)
        ),
        TestCase(
            "Equal values at distinct positions",
            intArrayOf(1, 3, 3, 8),
            6,
            intArrayOf(2, 3)
        ),
        TestCase(
            "Two zeros",
            intArrayOf(0, 0),
            0,
            intArrayOf(1, 2)
        ),
        TestCase(
            "All negative values",
            intArrayOf(-20, -12, -9, -5, -2),
            -17,
            intArrayOf(2, 4)
        ),
        TestCase(
            "Mixed signs with a zero target",
            intArrayOf(-12, -7, -3, 0, 4, 7, 15),
            0,
            intArrayOf(2, 6)
        ),
        TestCase(
            "Last two positions",
            intArrayOf(1, 2, 4, 8, 16, 32),
            48,
            intArrayOf(5, 6)
        ),
        TestCase(
            "Repeated values outside the answer",
            intArrayOf(-5, -5, 1, 4, 8, 8),
            5,
            intArrayOf(3, 4)
        ),
        TestCase(
            "Single occurrence of half the target",
            intArrayOf(1, 4, 5, 6, 12),
            10,
            intArrayOf(2, 4)
        ),
        TestCase(
            "Minimum target and minimum element",
            intArrayOf(-1000, -700, -200, 0, 100),
            -1000,
            intArrayOf(1, 4)
        ),
        TestCase(
            "Maximum target and maximum element",
            intArrayOf(-100, 0, 250, 600, 1000),
            1000,
            intArrayOf(2, 5)
        ),
        TestCase(
            "Both element boundaries",
            intArrayOf(-1000, -50, 3, 90, 1000),
            0,
            intArrayOf(1, 5)
        ),
        TestCase(
            "Separated interior positions in a longer array",
            intArrayOf(-90, -75, -60, -45, -30, -15, 0, 4, 8, 12, 16, 20, 24, 28, 32, 36, 40, 44, 48, 52),
            -17,
            intArrayOf(4, 14)
        )
    )

    fun formatArray(values: IntArray): String =
        values.joinToString(prefix = "[", postfix = "]", limit = 20, truncated = "...")

    val total = tests.size
    var passed = 0
    var failed = 0
    var unimplemented = 0

    println("DSA_TOTAL: $total")

    for ((index, test) in tests.withIndex()) {
        val number = index + 1

        println("-".repeat(60))
        println("Test $number: ${test.name}")
        println("Input: numbers = ${formatArray(test.numbers)}, target = ${test.target}")
        println("Expected: ${formatArray(test.expected)}")

        val outcome = try {
            val actual = solve(test.numbers.copyOf(), test.target)
            println("Actual: ${formatArray(actual)}")

            if (actual.contentEquals(test.expected)) {
                "PASS"
            } else {
                "FAIL"
            }
        } catch (error: NotImplementedError) {
            println("Actual: not implemented")
            "UNIMPLEMENTED"
        } catch (error: Exception) {
            println("Actual: ${error.javaClass.simpleName}")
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
