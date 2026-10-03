/*
Problem: Build a Min-Heap from an Array

Given an integer array `nums`, convert it in-place into a binary min-heap.

A binary min-heap is a complete binary tree in which every parent is less
than or equal to its children.

Modify the original array in-place. Do not return anything.

Example 1:
Input:  nums = [6, 5, 2, 7, 1, 7]
Output: [1, 5, 2, 7, 6, 7]

Example 2:
Input:  nums = [2, 3, 4, 1, 7, 3, 9, 4, 6]
Output: [1, 2, 3, 3, 7, 4, 9, 4, 6]
*/

class Solution {
    fun buildMinHeap(nums: IntArray) {
        for (i in (nums.size/2 - 1) downTo 0) {
            heapifyDown(nums, i)
        }
    }
}

private fun heapifyDown(nums: IntArray, index: Int) {
    var smallest = index
    val left = 2*index + 1
    val right = left + 1

    if (left < nums.size && nums[smallest] > nums[left])
        smallest = left

    if (right < nums.size && nums[smallest] > nums[right])
        smallest = right
    
    if (smallest != index) {
        val temp = nums[index]
        nums[index] = nums[smallest]
        nums[smallest] = temp
        heapifyDown(nums, smallest)
    }
}

fun main() {
    runTest(
        testNumber = 1,
        nums = intArrayOf(6, 5, 2, 7, 1, 7),
        expected = intArrayOf(1, 5, 2, 7, 6, 7)
    )

    runTest(
        testNumber = 2,
        nums = intArrayOf(2, 3, 4, 1, 7, 3, 9, 4, 6),
        expected = intArrayOf(1, 2, 3, 3, 7, 4, 9, 4, 6)
    )

    runTest(
        testNumber = 3,
        nums = intArrayOf(),
        expected = intArrayOf()
    )

    runTest(
        testNumber = 4,
        nums = intArrayOf(42),
        expected = intArrayOf(42)
    )

    runTest(
        testNumber = 5,
        nums = intArrayOf(1, 2, 3, 4, 5, 6, 7),
        expected = intArrayOf(1, 2, 3, 4, 5, 6, 7)
    )

    runTest(
        testNumber = 6,
        nums = intArrayOf(7, 6, 5, 4, 3, 2, 1),
        expected = intArrayOf(1, 3, 2, 4, 6, 7, 5)
    )
}

fun runTest(
    testNumber: Int,
    nums: IntArray,
    expected: IntArray
) {
    Solution().buildMinHeap(nums)

    val passed = nums.contentEquals(expected)

    println(
        "Test $testNumber: ${if (passed) "PASSED ✅" else "FAILED ❌"}\n" +
            "Expected: ${expected.contentToString()}\n" +
            "Actual:   ${nums.contentToString()}\n"
    )
}
