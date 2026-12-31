/*
 * Dated: Dec-31, 2026
 *
 * Problem: Contiguous Array (LC 525)
 * Difficulty: Medium
 * Recall: Yes
 * Previous attempt: practice/2026/sep2026/LongestSubarrayWithEqual0sand1s.kt
 *
 * Given a binary array nums, return the maximum length of a contiguous
 * subarray containing an equal number of 0s and 1s.
 *
 * Return 0 if no non-empty contiguous subarray satisfies this condition.
 *
 * Examples:
 *
 * 1. nums = [0, 1]
 *    Output: 2
 *    Explanation: The entire array contains one zero and one one.
 *
 * 2. nums = [0, 1, 0]
 *    Output: 2
 *    Explanation: Both [0, 1] and [1, 0] contain equal numbers of
 *    zeros and ones. Neither can be extended to length 3.
 *
 * 3. nums = [0, 1, 1, 1, 1, 1, 0, 0, 0]
 *    Output: 6
 *    Explanation: The subarray from index 3 through index 8 contains
 *    three ones and three zeros. No longer qualifying subarray exists.
 *
 * Constraints:
 * - 1 <= nums.size <= 100000
 * - nums[i] is either 0 or 1.
 * - Input preservation is not required.
 * - Test fixtures below contain at most 20 elements each.
 */

fun solve(nums: IntArray): Int {
    val map = mutableMapOf<Int, Int>()
    map[0] = -1
    var sum = 0
    var longest = 0

    for (right in nums.indices) {
        sum += if (nums[right] == 1) 1 else -1
        if (map.containsKey(sum)) {
            val left = map[sum]!!
            longest = maxOf(longest, right - left)
        }

        map[sum] = map[sum] ?: right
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
        TestCase("Example 1 - entire pair", intArrayOf(0, 1), 2),
        TestCase("Example 2 - overlapping longest subarrays", intArrayOf(0, 1, 0), 2),
        TestCase("Example 3 - longest subarray at the end", intArrayOf(0, 1, 1, 1, 1, 1, 0, 0, 0), 6),
        TestCase("Single zero", intArrayOf(0), 0),
        TestCase("Single one", intArrayOf(1), 0),
        TestCase("Reversed pair", intArrayOf(1, 0), 2),
        TestCase("Only zeros", intArrayOf(0, 0, 0, 0, 0), 0),
        TestCase("Only ones", intArrayOf(1, 1, 1, 1, 1, 1), 0),
        TestCase("Equal consecutive groups", intArrayOf(0, 0, 0, 1, 1, 1), 6),
        TestCase("Longest subarray at the beginning", intArrayOf(1, 1, 0, 0, 0, 0), 4),
        TestCase("Longest subarray strictly inside", intArrayOf(0, 0, 0, 1, 1, 0, 0, 0), 4),
        TestCase("One zero surrounded by ones", intArrayOf(1, 1, 1, 0, 1, 1, 1), 2),
        TestCase("Alternating values with odd length", intArrayOf(1, 0, 1, 0, 1, 0, 1), 6),
        TestCase("Mixed groups spanning the entire array", intArrayOf(1, 0, 0, 1, 1, 1, 0, 0, 1, 0), 10),
        TestCase("Separated zeros with excess ones", intArrayOf(0, 1, 1, 1, 1, 0), 2),
        TestCase(
            "Twenty elements with equal totals",
            intArrayOf(0, 0, 1, 0, 1, 1, 0, 1, 1, 0, 1, 0, 0, 1, 0, 1, 1, 0, 0, 1),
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
