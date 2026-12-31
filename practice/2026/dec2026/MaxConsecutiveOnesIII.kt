/*
 * Dated: Dec-31, 2026
 *
 * Problem: Max Consecutive Ones III (LC 1004)
 * Difficulty: Medium
 *
 * Given a binary array nums and an integer k, return the maximum number
 * of consecutive 1s obtainable by flipping at most k zeros to ones.
 *
 * You may flip fewer than k zeros, including none. The chosen consecutive
 * sequence must be contiguous in the original array.
 *
 * Examples:
 *
 * 1. nums = [1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0], k = 2
 *    Output: 6
 *    Explanation: Flipping the zeros at indices 5 and 10 gives a
 *    consecutive sequence of six ones from index 5 through index 10.
 *
 * 2. nums = [0, 0, 1, 1, 1, 0, 0], k = 0
 *    Output: 3
 *    Explanation: No flips are allowed; the existing run has length 3.
 *
 * 3. nums = [0, 1, 0, 1], k = 2
 *    Output: 4
 *    Explanation: Both zeros can be flipped.
 *
 * Constraints:
 * - 1 <= nums.size <= 100000
 * - nums[i] is either 0 or 1.
 * - 0 <= k <= nums.size
 * - Input preservation is not required.
 * - Test fixtures below contain at most 20 elements each.
 */

fun solve(nums: IntArray, k: Int): Int {
    var longest = 0
    var left = 0
    var flips = 0

    for (right in nums.indices) {
        if (nums[right] == 0) {
            flips++
            while (flips > k) {
                if (nums[left++] == 0) {
                    flips--
                }
            }
        }

        longest = maxOf(longest, right - left + 1)
    }

    return longest
}

fun main() {
    data class TestCase(
        val name: String,
        val nums: IntArray,
        val k: Int,
        val expected: Int
    )

    val tests = listOf(
        TestCase("Standard example", intArrayOf(1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0), 2, 6),
        TestCase("Existing run without flips", intArrayOf(0, 0, 1, 1, 1, 0, 0), 0, 3),
        TestCase("Flip every zero", intArrayOf(0, 1, 0, 1), 2, 4),
        TestCase("Single one without flips", intArrayOf(1), 0, 1),
        TestCase("Single zero without flips", intArrayOf(0), 0, 0),
        TestCase("Single zero with a flip", intArrayOf(0), 1, 1),
        TestCase("All ones with unused flips", intArrayOf(1, 1, 1, 1, 1), 3, 5),
        TestCase("All zeros without flips", intArrayOf(0, 0, 0, 0, 0), 0, 0),
        TestCase("All zeros with limited flips", intArrayOf(0, 0, 0, 0, 0), 3, 3),
        TestCase("Budget equals array length", intArrayOf(0, 1, 0, 0, 1), 5, 5),
        TestCase("Best sequence at the beginning", intArrayOf(1, 1, 0, 1, 1, 0, 0), 1, 5),
        TestCase("Best sequence at the end", intArrayOf(0, 0, 1, 1, 0, 1, 1), 1, 5),
        TestCase("Best sequence in the middle", intArrayOf(0, 0, 1, 1, 0, 1, 1, 0, 0), 1, 5),
        TestCase("Alternating values", intArrayOf(0, 1, 0, 1, 0, 1, 0, 1), 2, 5),
        TestCase("Bridge two runs", intArrayOf(1, 1, 1, 0, 1, 1), 1, 6),
        TestCase("Separated runs without flips", intArrayOf(1, 1, 0, 1, 0, 1, 1, 1), 0, 3),
        TestCase("Zero block exceeds flip budget", intArrayOf(1, 1, 0, 0, 0, 1, 1), 2, 4),
        TestCase("Twenty elements with one central zero",
            intArrayOf(1, 1, 1, 1, 1, 1, 1, 1, 1, 0,
                       1, 1, 1, 1, 1, 1, 1, 1, 1, 1), 1, 20)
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
        println("Input: k=${test.k}, nums=${test.nums.contentToString()}")
        println("Expected: ${test.expected}")

        val outcome = try {
            val actual = solve(test.nums.copyOf(), test.k)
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
