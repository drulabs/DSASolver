/*
 * Dated: Dec-30, 2026
 *
 * Problem: Longest Consecutive Sequence (LC 128)
 * Difficulty: Medium
 * Recall: Yes
 * Previous attempt: practice/2026/sep2026/LongestConsecutiveSequence.kt
 *
 * Given an unsorted integer array nums, return the length of the longest
 * sequence of consecutive integer values present in nums.
 *
 * The values need not appear next to each other or in increasing order
 * in the input. Repeated occurrences of a value do not increase the
 * length of a sequence. If nums is empty, return 0.
 *
 * The solution must run in O(n) time.
 *
 * Examples:
 *
 * 1. nums = [100, 4, 200, 1, 3, 2]
 *    Output: 4
 *    Explanation: The longest consecutive sequence is [1, 2, 3, 4],
 *    which contains four distinct consecutive integers.
 *
 * 2. nums = [0, 3, 7, 2, 5, 8, 4, 6, 0, 1]
 *    Output: 9
 *    Explanation: Every integer from 0 through 8 is present. The second
 *    occurrence of 0 does not increase the length.
 *
 * 3. nums = [1, 0, 1, 2]
 *    Output: 3
 *    Explanation: The consecutive sequence [0, 1, 2] has length 3,
 *    even though 1 appears twice.
 *
 * Constraints:
 * - 0 <= nums.size <= 100000
 * - -1000000000 <= nums[i] <= 1000000000
 * - Input preservation is not required.
 * - Test fixtures below contain at most 20 elements each.
 */

fun solve(nums: IntArray): Int {
    if (nums.isEmpty()) return 0

    val numSet = nums.toHashSet()
    var longest = 1

    for (num in numSet) {
        if (!numSet.contains(num - 1)) {
            var currentNum = num+1
            var streak = 1

            while (numSet.contains(currentNum)) {
                currentNum++
                streak++
            }

            longest = maxOf(longest, streak)
        }
    }

    return longest
}

fun main() {
    data class TestCase(
        val name: String,
        val nums: IntArray,
        val expected: Int
    )

    val tests = listOf(
        TestCase(
            "Standard unsorted example",
            intArrayOf(100, 4, 200, 1, 3, 2),
            4
        ),
        TestCase(
            "Standard example with a repeated zero",
            intArrayOf(0, 3, 7, 2, 5, 8, 4, 6, 0, 1),
            9
        ),
        TestCase(
            "Repeated value within a sequence",
            intArrayOf(1, 0, 1, 2),
            3
        ),
        TestCase(
            "Empty array",
            intArrayOf(),
            0
        ),
        TestCase(
            "Single negative value",
            intArrayOf(-7),
            1
        ),
        TestCase(
            "All values identical",
            intArrayOf(6, 6, 6, 6, 6),
            1
        ),
        TestCase(
            "No consecutive pair",
            intArrayOf(-12, 8, 0, 15, -3, 4),
            1
        ),
        TestCase(
            "Consecutive values in descending order",
            intArrayOf(9, 8, 7, 6, 5, 4),
            6
        ),
        TestCase(
            "Entirely negative sequences",
            intArrayOf(-8, -3, -6, -9, -7, -2),
            4
        ),
        TestCase(
            "Sequence crossing zero",
            intArrayOf(2, -2, 8, 0, -1, 1, -3),
            6
        ),
        TestCase(
            "Two equally long sequences",
            intArrayOf(12, 3, 10, 1, 11, 2),
            3
        ),
        TestCase(
            "Missing integer separates two sequences",
            intArrayOf(8, 2, 6, 3, 7, 1, 5, 9),
            5
        ),
        TestCase(
            "Duplicates at both ends and in the middle",
            intArrayOf(5, 3, 4, 3, 6, 5, 7, 7, 4, 12),
            5
        ),
        TestCase(
            "Both value boundaries without adjacent values",
            intArrayOf(-1_000_000_000, 1_000_000_000),
            1
        ),
        TestCase(
            "Sequence including the minimum allowed value",
            intArrayOf(-999_999_998, -1_000_000_000, 10, -999_999_999, 11),
            3
        ),
        TestCase(
            "Sequence including the maximum allowed value",
            intArrayOf(999_999_998, 1_000_000_000, 999_999_997, 999_999_999, -5),
            4
        ),
        TestCase(
            "Several sequences of different lengths",
            intArrayOf(21, 4, 13, 2, 20, 11, 5, 12, 1, 3, 30, 14),
            5
        ),
        TestCase(
            "Twenty distinct consecutive values in mixed order",
            intArrayOf(5, -4, 9, 0, -10, 3, -7, 8, -1, 6, -5, 2, -9, 7, -2, 4, -6, 1, -8, -3),
            20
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
        println("Expected: ${test.expected}")

        val outcome = try {
            val actual = solve(test.nums.copyOf())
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
