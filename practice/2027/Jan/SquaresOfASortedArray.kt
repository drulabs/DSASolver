/*
 * Dated: Jan-01, 2027
 *
 * Problem: Squares of a Sorted Array (LC 977)
 * Difficulty: Easy
 *
 * Given an integer array nums sorted in non-decreasing order, return
 * an array containing the squares of all its elements, also sorted
 * in non-decreasing order.
 *
 * Each occurrence of an element contributes one square to the result.
 * There is no requirement to preserve the contents of nums.
 *
 * Examples:
 *
 * 1. nums = [-4, -1, 0, 3, 10]
 *    Output: [0, 1, 9, 16, 100]
 *    Explanation: The five squares are 16, 1, 0, 9 and 100.
 *    Their non-decreasing order is [0, 1, 9, 16, 100].
 *
 * 2. nums = [-7, -3, 2, 3, 11]
 *    Output: [4, 9, 9, 49, 121]
 *    Explanation: Both -3 and 3 have a square of 9, so the result
 *    contains two occurrences of 9.
 *
 * 3. nums = [-5, -2, -1]
 *    Output: [1, 4, 25]
 *    Explanation: The three squares are 25, 4 and 1. The smallest
 *    square is 1 and the largest is 25.
 *
 * Constraints:
 * - 1 <= nums.length <= 10^4
 * - -10^4 <= nums[i] <= 10^4
 * - nums is sorted in non-decreasing order.
 */

import kotlin.math.abs

fun solve(nums: IntArray): IntArray {
    //return solveWithExtraSpace(nums)
    var left = 0
    var right = nums.lastIndex
    var index = nums.lastIndex
    val result = IntArray(nums.size)

    while(left <= right) {
        if (abs(nums[left]) >= abs(nums[right])) {
            result[index--] = nums[left] * nums[left++]
        } else {
            result[index--] = nums[right] * nums[right--]
        }
    }

    return result
}

fun solveWithExtraSpace(nums: IntArray): IntArray {

    if (nums.last() <= 0) return nums.reversed().map { it * it }.toIntArray()
    if (nums.first() >= 0) return nums.map { it * it }.toIntArray()

    // find pivot index
    var pivot = -1
    for (i in 0 until nums.lastIndex) {
        if (nums[i] < 0 && nums[i+1] >= 0) {
            pivot = i
            break
        }
    }

    for (i in 0..(pivot/2)) {
        val temp = nums[i]
        nums[i] = nums[pivot-i]
        nums[pivot-i] = temp
    }

    val result = IntArray(nums.size)
    var index = 0
    var left = 0
    var right = pivot+1

    while (left <= pivot && right < nums.size) {
        if (abs(nums[right]) <= abs(nums[left])) {
            result[index++] = nums[right]*nums[right++]
        } else {
            result[index++] = nums[left]*nums[left++]
        }
    }

    while (left <= pivot) {
        result[index++] = nums[left]*nums[left++]
    }

    while (right < nums.size) {
        result[index++] = nums[right]*nums[right++]
    }

    return result
}

fun main() {
    data class TestCase(
        val name: String,
        val nums: IntArray,
        val expected: IntArray
    )

    fun format(values: IntArray): String =
        values.joinToString(prefix = "[", postfix = "]", limit = 20)

    val tests = listOf(
        TestCase(
            "Mixed signs with zero",
            intArrayOf(-4, -1, 0, 3, 10),
            intArrayOf(0, 1, 9, 16, 100)
        ),
        TestCase(
            "Opposite signs with equal squares",
            intArrayOf(-7, -3, 2, 3, 11),
            intArrayOf(4, 9, 9, 49, 121)
        ),
        TestCase(
            "All negative values",
            intArrayOf(-5, -2, -1),
            intArrayOf(1, 4, 25)
        ),
        TestCase(
            "Single zero",
            intArrayOf(0),
            intArrayOf(0)
        ),
        TestCase(
            "Single negative value at the lower bound",
            intArrayOf(-10000),
            intArrayOf(100000000)
        ),
        TestCase(
            "All positive values with duplicates",
            intArrayOf(1, 2, 2, 5, 8),
            intArrayOf(1, 4, 4, 25, 64)
        ),
        TestCase(
            "Repeated zeros",
            intArrayOf(0, 0, 0, 0),
            intArrayOf(0, 0, 0, 0)
        ),
        TestCase(
            "Repeated negative and positive values around zero",
            intArrayOf(-3, -3, -1, 0, 0, 1, 3, 3),
            intArrayOf(0, 0, 1, 1, 9, 9, 9, 9)
        ),
        TestCase(
            "Two values with the larger square from the negative value",
            intArrayOf(-9, 2),
            intArrayOf(4, 81)
        ),
        TestCase(
            "Both value bounds and their immediate neighbors",
            intArrayOf(-10000, -9999, 0, 9999, 10000),
            intArrayOf(0, 99980001, 99980001, 100000000, 100000000)
        ),
        TestCase(
            "Uneven mix of negative and positive values",
            intArrayOf(-12, -8, -6, -3, -1, 2, 5, 9),
            intArrayOf(1, 4, 9, 25, 36, 64, 81, 144)
        )
    )

    val total = tests.size
    var passed = 0
    var failed = 0
    var unimplemented = 0

    println("DSA_TOTAL: $total")

    for ((index, test) in tests.withIndex()) {
        val number = index + 1

        println("-".repeat(60))
        println("Test $number: ${test.name}")
        println("Input: ${format(test.nums)}")
        println("Expected: ${format(test.expected)}")

        val outcome = try {
            val actual = solve(test.nums.copyOf())
            println("Actual: ${format(actual)}")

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
