/*
Dated: Oct-02, 2026

Minimum Difference Between Any Two Elements

Given an integer array nums, return the minimum absolute difference
between any two distinct elements in the array.

Examples:
    nums = [8, 1, 5, 12, 3]
    output = 2

    nums = [4, 9, 1, 32, 13]
    output = 3

Input:
    nums: IntArray containing at least two integers.

Output:
    The minimum absolute difference between any two distinct elements.

Constraints:
    2 <= nums.size <= 100_000
    -1_000_000 <= nums[i] <= 1_000_000
    Duplicate values may be present.
*/
import java.util.PriorityQueue

// Heap version
fun solveWithHeap(nums: IntArray): Int {
    val pq = PriorityQueue<Int>(nums.toList())

    var minDiff = Int.MAX_VALUE
    var prev = pq.poll()

    while (pq.isNotEmpty()) {
        val num = pq.poll()
        minDiff = minOf(minDiff, num - prev)
        prev = num
    }
    return minDiff
}

// Array version
fun solve(nums: IntArray): Int {
    nums.sort()

    var minDiff = Int.MAX_VALUE
    var prev = nums[0]

    for (i in 1 until nums.size) {
        val num = nums[i]
        minDiff = minOf(minDiff, num - prev)
        prev = num
    }
    return minDiff
}

fun main() {
    data class TestCase(
        val name: String,
        val nums: IntArray,
        val expected: Int
    )

    val tests = listOf(
        TestCase(
            name = "Basic unsorted array",
            nums = intArrayOf(8, 1, 5, 12, 3),
            expected = 2
        ),
        TestCase(
            name = "Difference near end of ordering",
            nums = intArrayOf(4, 9, 1, 32, 13),
            expected = 3
        ),
        TestCase(
            name = "Duplicate values",
            nums = intArrayOf(7, 2, 11, 7, 20),
            expected = 0
        ),
        TestCase(
            name = "Negative and positive values",
            nums = intArrayOf(-10, -3, 4, 15, -5),
            expected = 2
        ),
        TestCase(
            name = "Two elements",
            nums = intArrayOf(100, 37),
            expected = 63
        ),
        TestCase(
            name = "Consecutive values hidden in array",
            nums = intArrayOf(50, 18, 3, 71, 17, 99),
            expected = 1
        ),
        TestCase(
            name = "All negative",
            nums = intArrayOf(-20, -8, -15, -2, -11),
            expected = 3
        ),
        TestCase(
            name = "Zero between values",
            nums = intArrayOf(14, -9, 0, 6, -2),
            expected = 2
        )
    )

    for (test in tests) {
        val actual = solve(test.nums)
        val passed = actual == test.expected

        println("--------------------------------------")
        println("${if (passed) "PASS ✅" else "FAIL ❌"} - ${test.name}")
        println("--------------------------------------")
        println(" nums     = ${test.nums.contentToString()}")
        println(" expected = ${test.expected}")
        println(" actual   = $actual")
        println("--------------------------------------")
        println()
    }
}
