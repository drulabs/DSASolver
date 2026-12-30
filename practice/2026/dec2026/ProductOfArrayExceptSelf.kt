/*
 * Dated: Dec-30, 2026
 *
 * Problem: Product of Array Except Self (LC 238)
 * Difficulty: Medium
 * Recall: Yes
 * Previous attempt: practice/2026/sep2026/ArrayProductExceptSelf.kt
 *
 * Given an integer array nums, return an IntArray answer of the same
 * length such that answer[i] equals the product of all elements of nums
 * except the element at index i.
 *
 * The solution must run in O(n) time without using division.
 *
 * Examples:
 *
 * 1. nums = [1, 2, 3, 4]
 *    Output: [24, 12, 8, 6]
 *    Explanation: Excluding the element at index 0 leaves 2, 3 and 4,
 *    whose product is 24. Excluding the element at index 2 leaves
 *    1, 2 and 4, whose product is 8.
 *
 * 2. nums = [-1, 1, 0, -3, 3]
 *    Output: [0, 0, 9, 0, 0]
 *    Explanation: Excluding the element at index 2 leaves -1, 1, -3
 *    and 3, whose product is 9. Every other exclusion leaves a zero
 *    among the remaining elements.
 *
 * 3. nums = [2, 2, 3]
 *    Output: [6, 6, 4]
 *    Explanation: Excluding either occurrence of 2 leaves the other
 *    occurrence and 3. Excluding 3 leaves both occurrences of 2.
 *
 * Constraints:
 * - 2 <= nums.size <= 100000
 * - -30 <= nums[i] <= 30
 * - The product of any prefix or suffix of nums fits in a signed
 *   32-bit integer.
 * - Each answer[i] fits in a signed 32-bit integer.
 * - Input preservation is not required.
 * - Test fixtures below contain at most 20 elements each.
 */

fun solve(nums: IntArray): IntArray {
    var productRight = 1
    var productLeft = 1

    val result = IntArray(nums.size)

    for (i in nums.lastIndex downTo 1) {
        productRight *= nums[i]
        result[i] = productRight
    }

    result[0] = productRight

    for (i in 1 until nums.size) {
        productLeft *= nums[i-1]
        result[i] = productLeft * (if (i == nums.lastIndex) 1 else result[i+1])
    }

    return result
}

fun main() {
    data class TestCase(
        val name: String,
        val nums: IntArray,
        val expected: IntArray
    )

    val tests = listOf(
        TestCase(
            "Standard positive example",
            intArrayOf(1, 2, 3, 4),
            intArrayOf(24, 12, 8, 6)
        ),
        TestCase(
            "Standard example with zero and negative values",
            intArrayOf(-1, 1, 0, -3, 3),
            intArrayOf(0, 0, 9, 0, 0)
        ),
        TestCase(
            "Repeated values at distinct indices",
            intArrayOf(2, 2, 3),
            intArrayOf(6, 6, 4)
        ),
        TestCase(
            "Minimum length with both value boundaries",
            intArrayOf(-30, 30),
            intArrayOf(30, -30)
        ),
        TestCase(
            "Minimum length with zero",
            intArrayOf(0, -7),
            intArrayOf(-7, 0)
        ),
        TestCase(
            "Two zeros",
            intArrayOf(4, 0, -2, 0, 5),
            intArrayOf(0, 0, 0, 0, 0)
        ),
        TestCase(
            "All zeros",
            intArrayOf(0, 0, 0),
            intArrayOf(0, 0, 0)
        ),
        TestCase(
            "Zero at the beginning",
            intArrayOf(0, -2, 3, 4),
            intArrayOf(-24, 0, 0, 0)
        ),
        TestCase(
            "Zero at the end",
            intArrayOf(-2, -3, 5, 0),
            intArrayOf(0, 0, 0, 30)
        ),
        TestCase(
            "All negative values",
            intArrayOf(-1, -2, -3, -4),
            intArrayOf(-24, -12, -8, -6)
        ),
        TestCase(
            "Mixed signs without zeros",
            intArrayOf(-2, 3, -4, 5),
            intArrayOf(-60, 40, -30, 24)
        ),
        TestCase(
            "All ones",
            intArrayOf(1, 1, 1, 1, 1),
            intArrayOf(1, 1, 1, 1, 1)
        ),
        TestCase(
            "Identical negative values",
            intArrayOf(-3, -3, -3),
            intArrayOf(9, 9, 9)
        ),
        TestCase(
            "Large products within the Int range",
            intArrayOf(30, 30, 30, 30, 30, 30, 1),
            intArrayOf(24300000, 24300000, 24300000, 24300000, 24300000, 24300000, 729000000)
        ),
        TestCase(
            "Twenty elements with alternating signs",
            intArrayOf(1, -1, 1, -1, 1, -1, 1, -1, 1, -1, 1, -1, 1, -1, 1, -1, 1, -1, 1, -1),
            intArrayOf(1, -1, 1, -1, 1, -1, 1, -1, 1, -1, 1, -1, 1, -1, 1, -1, 1, -1, 1, -1)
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
        println("Input: ${test.nums.contentToString()}")
        println("Expected: ${test.expected.contentToString()}")

        val outcome = try {
            val actual = solve(test.nums.copyOf())
            println("Actual: ${actual.joinToString(prefix = "[", postfix = "]", limit = 20)}")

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
