// Dated: Oct-11, 2026
//
// First Negative Integer in Every Window of Size K
//
// Given an integer array nums and an integer k, return an array
// containing the first negative integer in every contiguous window
// of size k.
//
// If a window contains no negative integer, return 0 for that window.
//
// Example:
// Input:  nums = [12, -1, -7, 8, -15, 30, 16, 28], k = 3
// Output: [-1, -1, -7, -15, -15, 0]
//
// Constraints:
// 1 <= nums.size <= 100_000
// 1 <= k <= nums.size
// -100_000 <= nums[i] <= 100_000
//
// Expected output size: nums.size - k + 1

fun solve(nums: IntArray, k: Int): IntArray {
    val result = IntArray(nums.size - k + 1)
    var left = 0
    val negatives = ArrayDeque<Int>()
    var negativeIndex = 0

    for (i in 0 until k) {
        if (nums[i] < 0) negatives.addLast(i)
    }
    for (i in result.indices) {
        while (negatives.isNotEmpty() && negatives.first() < i) {
            negatives.removeFirst()
        }
        if (negatives.isNotEmpty() && negatives.first() < (i + k)) {
            result[i] = nums[negatives.first()]
        } else {
            result[i] = 0
        }
        if ((i + k) < nums.size && nums[i + k] < 0)
             negatives.addLast(i + k)
    }
    return result
}

fun main() {
    data class TestCase(
        val nums: IntArray,
        val k: Int,
        val expected: IntArray
    )

    val tests = listOf(
        TestCase(
            intArrayOf(12, -1, -7, 8, -15, 30, 16, 28),
            3,
            intArrayOf(-1, -1, -7, -15, -15, 0)
        ),
        TestCase(
            intArrayOf(4, 2, 7, 1),
            2,
            intArrayOf(0, 0, 0)
        ),
        TestCase(
            intArrayOf(-5, -2, -9),
            2,
            intArrayOf(-5, -2)
        ),
        TestCase(
            intArrayOf(0, -3, 0, -4, 5),
            2,
            intArrayOf(-3, -3, -4, -4)
        ),
        TestCase(
            intArrayOf(7, -2, 5, -1),
            1,
            intArrayOf(0, -2, 0, -1)
        ),
        TestCase(
            intArrayOf(4, -6, 2, 9),
            4,
            intArrayOf(-6)
        ),
        TestCase(
            intArrayOf(-1, 4, 5, 6, -2, 8),
            3,
            intArrayOf(-1, 0, -2, -2)
        ),
        TestCase(
            intArrayOf(1, 2, 3, -4),
            3,
            intArrayOf(0, -4)
        ),
        TestCase(
            intArrayOf(2, -3, -4, 5, -6),
            2,
            intArrayOf(-3, -3, -4, -6)
        ),
        TestCase(
            intArrayOf(-2, -2, 3, -2),
            2,
            intArrayOf(-2, -2, -2)
        )
    )

    var passed = 0

    tests.forEachIndexed { index, test ->
        try {
            val actual = solve(test.nums.copyOf(), test.k)
            val success = actual.contentEquals(test.expected)

            if (success) {
                passed++
                println("Test ${index + 1}: PASS ✅")
            } else {
                println("Test ${index + 1}: FAIL ❌")
                println("  Expected: ${test.expected.contentToString()}")
                println("  Actual:   ${actual.contentToString()}")
            }
        } catch (e: Exception) {
            println("Test ${index + 1}: FAIL ❌ (${e.message})")
        }
    }

    println("\nResult: $passed/${tests.size} passed")
}
