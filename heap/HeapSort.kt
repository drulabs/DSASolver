/*
Problem: Heap Sort

Given an integer array `nums`, sort the array in ascending order using
the Heap Sort algorithm.

Modify the original array in-place. Do not return anything.

Example 1:
Input:  nums = [4, 10, 3, 5, 1]
Output: [1, 3, 4, 5, 10]

Example 2:
Input:  nums = [7, 6, 3, 2, 9, 1]
Output: [1, 2, 3, 6, 7, 9]
*/

class Solution {
    fun heapSort(nums: IntArray) {
        // build max heap
        for (i in (nums.size/2 - 1) downTo 0) {
            heapifyDown(nums, i)
        }

        var last = nums.lastIndex
        while (last > 0) {
            val temp = nums[0]
            nums[0] = nums[last]
            nums[last] = temp
            last--
            heapifyDown(nums, 0, last)
        }
    }
}

private fun heapifyDown(nums: IntArray, index: Int, end: Int = nums.lastIndex) {
    var largest = index
    val left = 2 * index + 1
    val right = left + 1

    if (left <= end && nums[largest] < nums[left])
        largest = left
    
    if (right <= end && nums[largest] < nums[right])
        largest = right
    
    if (largest != index) {
        val temp = nums[largest]
        nums[largest] = nums[index]
        nums[index] = temp
        heapifyDown(nums, largest, end)
    }
}

fun main() {
    runTest(
        testNumber = 1,
        nums = intArrayOf(4, 10, 3, 5, 1),
        expected = intArrayOf(1, 3, 4, 5, 10)
    )

    runTest(
        testNumber = 2,
        nums = intArrayOf(7, 6, 3, 2, 9, 1),
        expected = intArrayOf(1, 2, 3, 6, 7, 9)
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
        nums = intArrayOf(1, 2, 3, 4, 5),
        expected = intArrayOf(1, 2, 3, 4, 5)
    )

    runTest(
        testNumber = 6,
        nums = intArrayOf(5, 4, 3, 2, 1),
        expected = intArrayOf(1, 2, 3, 4, 5)
    )

    runTest(
        testNumber = 7,
        nums = intArrayOf(4, 2, 4, 1, 2, 4),
        expected = intArrayOf(1, 2, 2, 4, 4, 4)
    )

    runTest(
        testNumber = 8,
        nums = intArrayOf(-3, 7, 0, -10, 5, -3),
        expected = intArrayOf(-10, -3, -3, 0, 5, 7)
    )
}

fun runTest(
    testNumber: Int,
    nums: IntArray,
    expected: IntArray
) {
    Solution().heapSort(nums)

    val passed = nums.contentEquals(expected)

    println(
        "Test $testNumber: ${if (passed) "PASSED ✅" else "FAILED ❌"}\n" +
            "Expected: ${expected.contentToString()}\n" +
            "Actual:   ${nums.contentToString()}\n"
    )
}
