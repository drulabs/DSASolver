/*
Problem: Check if an Array Represents a Max-Heap

Given an integer array `nums`, determine whether it represents a binary
max-heap.

A binary max-heap is a complete binary tree in which every parent has a
value greater than or equal to its children.

Return true if `nums` represents a max-heap. Otherwise, return false.

Example 1:
Input:  nums = [30, 20, 10, 19, 15]
Output: true

Explanation:
Every node has a value greater than or equal to its children.

Example 2:
Input:  nums = [30, 20, 10, 25, 15]
Output: false

Explanation:
The node with value 20 has a child with value 25, so the array does not
represent a max-heap.
*/

class Solution {
    fun isMaxHeap(nums: IntArray): Boolean {
        val size = nums.size
        for (i in 0..(size-1)/2) {
            val left = 2 * i + 1
            val right = left + 1
            if ((left < size && nums[i] < nums[left]) || 
                (right < size && nums[i] < nums[right]))
                return false
        }
        return true
    }
}

fun main() {
    runTest(
        testNumber = 1,
        nums = intArrayOf(30, 20, 10, 19, 15),
        expected = true
    )

    runTest(
        testNumber = 2,
        nums = intArrayOf(30, 20, 10, 25, 15),
        expected = false
    )

    runTest(
        testNumber = 3,
        nums = intArrayOf(),
        expected = true
    )

    runTest(
        testNumber = 4,
        nums = intArrayOf(7),
        expected = true
    )

    runTest(
        testNumber = 5,
        nums = intArrayOf(10, 10, 10, 10, 10),
        expected = true
    )

    runTest(
        testNumber = 6,
        nums = intArrayOf(100, 50, 80, 20, 40, 70, 90),
        expected = false
    )

    runTest(
        testNumber = 7,
        nums = intArrayOf(9, 7, 8, 1, 6, 5, 4),
        expected = true
    )
}

fun runTest(
    testNumber: Int,
    nums: IntArray,
    expected: Boolean
) {
    val actual = Solution().isMaxHeap(nums)
    val passed = actual == expected

    println(
        "Test $testNumber: ${if (passed) "PASSED ✅" else "FAILED ❌"}\n" +
            "Input:    ${nums.contentToString()}\n" +
            "Expected: $expected\n" +
            "Actual:   $actual\n"
    )
}
