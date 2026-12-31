/*
 * Dated: Dec-31, 2026
 *
 * Problem: Minimum Operations to Reduce X to Zero (LC 1658)
 * Difficulty: Medium
 *
 * Given an array of positive integers nums and a positive integer x,
 * return the minimum number of operations needed to reduce x to exactly
 * zero. Return -1 if this is impossible.
 *
 * In one operation, remove either the leftmost or rightmost element
 * of the current array and subtract its value from x. You may choose
 * either end independently on each operation. Removed elements cannot
 * be used again, and elements in the middle cannot be removed directly.
 *
 * Examples:
 *
 * 1. nums = [1, 1, 4, 2, 3], x = 5
 *    Output: 2
 *    Explanation: Remove 3 and then 2 from the right end.
 *
 * 2. nums = [5, 6, 7, 8, 9], x = 4
 *    Output: -1
 *    Explanation: No sequence of allowed removals reduces x to zero.
 *
 * 3. nums = [3, 2, 20, 1, 1, 3], x = 10
 *    Output: 5
 *    Explanation: Remove 3 and 2 from the left, then 3, 1 and 1
 *    from the right. Five operations are required.
 *
 * Constraints:
 * - 1 <= nums.size <= 100000
 * - 1 <= nums[i] <= 10000
 * - 1 <= x <= 1000000000
 * - Input preservation is not required.
 * - Test fixtures below contain at most 20 elements each.
 */

 fun solve(nums: IntArray, x: Int): Int {
    // return solveWithPrefixSums(nums, x)
    return solveWithSlidingWindow(nums, x)
 }

 fun solveWithSlidingWindow(nums: IntArray, x: Int): Int {
    val sumToRetain = nums.sum() - x
    if (sumToRetain < 0) return -1
    if (sumToRetain == 0) return nums.size
    
    var left = 0
    var longest = Int.MIN_VALUE
    var sum = 0

    for (right in nums.indices) {
        sum += nums[right]
        while (left <= right && sum > sumToRetain) {
            sum -= nums[left++]
        }

        if (sum == sumToRetain) {
            longest = maxOf(longest, right - left + 1)
        }
    }

    return if (longest == Int.MIN_VALUE) -1 else nums.size - longest
 }

fun solveWithPrefixSums(nums: IntArray, x: Int): Int {
    val sumToRetain = nums.sum() - x
    if (sumToRetain < 0) return -1
    if (sumToRetain == 0) return nums.size

    var sum = 0
    val map = mutableMapOf<Int, Int>()
    map[0] = -1
    var longest = Int.MIN_VALUE

    for (i in nums.indices) {
        val num = nums[i]
        sum += num

        if (map.containsKey(sum - sumToRetain)) {
            val len = i - map[sum - sumToRetain]!!
            longest = maxOf(longest, len)
        }

        map[sum] = map[sum] ?: i
    }

    return if (longest == Int.MIN_VALUE) -1 else nums.size - longest
}

fun main() {
    data class TestCase(
        val name: String,
        val nums: IntArray,
        val x: Int,
        val expected: Int
    )

    val tests = listOf(
        TestCase("Standard removal from the right", intArrayOf(1, 1, 4, 2, 3), 5, 2),
        TestCase("Standard impossible example", intArrayOf(5, 6, 7, 8, 9), 4, -1),
        TestCase("Standard removal from both ends", intArrayOf(3, 2, 20, 1, 1, 3), 10, 5),
        TestCase("Smallest valid input", intArrayOf(1), 1, 1),
        TestCase("Single element above x", intArrayOf(2), 1, -1),
        TestCase("Single element below x", intArrayOf(1), 2, -1),
        TestCase("One removal from the left", intArrayOf(7, 2, 3, 4), 7, 1),
        TestCase("One removal from the right", intArrayOf(4, 3, 2, 7), 7, 1),
        TestCase("Remove the entire array", intArrayOf(2, 3, 1, 4), 10, 4),
        TestCase("X exceeds the total sum", intArrayOf(1, 2, 3), 7, -1),
        TestCase("Target value trapped in the middle", intArrayOf(5, 2, 5), 2, -1),
        TestCase("Both ends are needed", intArrayOf(2, 9, 9, 3), 5, 2),
        TestCase("Same value with different removal counts", intArrayOf(1, 1, 1, 3), 3, 1),
        TestCase("Equal values with a reachable target", intArrayOf(2, 2, 2, 2, 2), 6, 3),
        TestCase("Equal values with an unreachable target", intArrayOf(2, 2, 2, 2, 2), 5, -1),
        TestCase("Maximum element values", intArrayOf(10000, 1, 10000), 20000, 2),
        TestCase("Maximum target", intArrayOf(10000, 10000), 1000000000, -1),
        TestCase("Twenty elements all required",
            intArrayOf(1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                       1, 1, 1, 1, 1, 1, 1, 1, 1, 1), 20, 20)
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
        println("Input: x=${test.x}, nums=${test.nums.contentToString()}")
        println("Expected: ${test.expected}")

        val outcome = try {
            val actual = solve(test.nums.copyOf(), test.x)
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
