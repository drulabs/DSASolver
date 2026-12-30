/*
 * Dated: Dec-30, 2026
 *
 * Problem: Unique Number of Occurrences (LC 1207)
 * Difficulty: Easy
 *
 * Given an integer array arr, return true if every distinct value in
 * arr occurs a different number of times. Otherwise, return false.
 *
 * Examples:
 *
 * 1. arr = [1, 2, 2, 1, 1, 3]
 *    Output: true
 *    Explanation: 1 occurs three times, 2 occurs twice and 3 occurs
 *    once. All three occurrence counts are different.
 *
 * 2. arr = [1, 2]
 *    Output: false
 *    Explanation: Both 1 and 2 occur exactly once.
 *
 * 3. arr = [-3, 0, 1, -3, 1, 1, 1, -3, 10, 0]
 *    Output: true
 *    Explanation: -3 occurs three times, 0 occurs twice, 1 occurs
 *    four times and 10 occurs once. All four counts are different.
 *
 * Constraints:
 * - 1 <= arr.size <= 1000
 * - -1000 <= arr[i] <= 1000
 * - Input preservation is not required.
 * - Test fixtures below contain at most 20 elements each.
 */

fun solve(arr: IntArray): Boolean {
    val map = mutableMapOf<Int, Int>()
    
    for(num in arr) {
        map[num] = (map[num] ?: 0) + 1
    }

    return map.values.toSet().size == map.size
}

fun main() {
    data class TestCase(
        val name: String,
        val arr: IntArray,
        val expected: Boolean
    )

    val tests = listOf(
        TestCase(
            "Standard example with different occurrence counts",
            intArrayOf(1, 2, 2, 1, 1, 3),
            true
        ),
        TestCase(
            "Standard example with two single occurrences",
            intArrayOf(1, 2),
            false
        ),
        TestCase(
            "Standard example with negative values and zero",
            intArrayOf(-3, 0, 1, -3, 1, 1, 1, -3, 10, 0),
            true
        ),
        TestCase(
            "Single zero",
            intArrayOf(0),
            true
        ),
        TestCase(
            "Single negative value",
            intArrayOf(-7),
            true
        ),
        TestCase(
            "All values identical",
            intArrayOf(8, 8, 8, 8, 8),
            true
        ),
        TestCase(
            "All values distinct",
            intArrayOf(-9, -4, 0, 3, 7, 12),
            false
        ),
        TestCase(
            "Two values occurring twice each",
            intArrayOf(4, 9, 4, 9),
            false
        ),
        TestCase(
            "Two values with different occurrence counts",
            intArrayOf(6, 2, 6),
            true
        ),
        TestCase(
            "Repeated count among otherwise different counts",
            intArrayOf(1, 2, 3, 4, 2, 3, 4, 3),
            false
        ),
        TestCase(
            "Different counts without a single occurrence",
            intArrayOf(5, 7, 5, 9, 7, 9, 9, 7, 9),
            true
        ),
        TestCase(
            "Negative values with equal occurrence counts",
            intArrayOf(-1, -2, -3, -1, -2, -3),
            false
        ),
        TestCase(
            "Negative values with different occurrence counts",
            intArrayOf(-8, -4, -8, -2, -4, -8),
            true
        ),
        TestCase(
            "Opposite signs with the same number of occurrences",
            intArrayOf(-5, 5, 0, -5, 5, 0, 0),
            false
        ),
        TestCase(
            "Both value boundaries with different counts",
            intArrayOf(-1000, 1000, -1000, 0, 1000, -1000),
            true
        ),
        TestCase(
            "Both value boundaries with equal counts",
            intArrayOf(1000, -1000, 1000, -1000, 0),
            false
        ),
        TestCase(
            "Five different occurrence counts in mixed order",
            intArrayOf(5, 4, 3, 2, 1, 5, 4, 3, 2, 5, 4, 3, 5, 4, 5),
            true
        ),
        TestCase(
            "Twenty elements with two values occurring five times each",
            intArrayOf(1, 2, 3, 4, 5, 1, 2, 3, 4, 5, 1, 2, 3, 4, 1, 2, 3, 1, 2, 4),
            false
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
        println("Input: ${test.arr.contentToString()}")
        println("Expected: ${test.expected}")

        val outcome = try {
            val actual = solve(test.arr.copyOf())
            println("Actual: $actual")

            if (actual == test.expected) {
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
