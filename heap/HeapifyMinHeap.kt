/*
Problem: Heapify a Min-Heap

Given an array `nums` representing a min-heap and two integers `ind` and `value`,
set nums[ind] to `value` and restore the min-heap property.

Modify the original array in-place. Do not return anything.

Example 1:
Input:  nums = [1, 4, 5, 5, 7, 6], ind = 5, value = 2
Output: [1, 4, 2, 5, 7, 5]

Example 2:
Input:  nums = [2, 4, 3, 6, 5, 7, 8, 7], ind = 0, value = 7
Output: [3, 4, 7, 6, 5, 7, 8, 7]
*/

class Solution {
    fun heapify(nums: IntArray, ind: Int, value: Int) {
        val oldValue = nums[ind]
        nums[ind] = value
        if (oldValue < value)
            heapifyDown(nums, ind)
        else
            heapifyUp(nums, ind)
    }
}

private fun heapifyUp(nums: IntArray, ind: Int) {
    if (ind == 0) return

    val parent = (ind - 1)/2
    if (nums[ind] < nums[parent]) {
        val temp = nums[ind]
        nums[ind] = nums[parent]
        nums[parent] = temp
        heapifyUp(nums, parent)
    }
}

private fun heapifyDown(nums: IntArray, ind: Int) {
    if (ind >= nums.size) return

    var smallest = ind
    val left = 2*ind + 1
    val right = left + 1

    if (left < nums.size && nums[smallest] > nums[left])
        smallest = left

    if (right < nums.size && nums[smallest] > nums[right])
        smallest = right
    
    if (smallest != ind) {
        val temp = nums[ind]
        nums[ind] = nums[smallest]
        nums[smallest] = temp
        heapifyDown(nums, smallest)
    }
}

fun main() {
    runTest(
        testNumber = 1,
        nums = intArrayOf(1, 4, 5, 5, 7, 6),
        ind = 5,
        value = 2,
        expected = intArrayOf(1, 4, 2, 5, 7, 5)
    )

    runTest(
        testNumber = 2,
        nums = intArrayOf(2, 4, 3, 6, 5, 7, 8, 7),
        ind = 0,
        value = 7,
        expected = intArrayOf(3, 4, 7, 6, 5, 7, 8, 7)
    )

    runTest(
        testNumber = 3,
        nums = intArrayOf(1),
        ind = 0,
        value = 10,
        expected = intArrayOf(10)
    )

    runTest(
        testNumber = 4,
        nums = intArrayOf(1, 3, 2, 7, 6, 4, 5),
        ind = 3,
        value = 0,
        expected = intArrayOf(0, 1, 2, 3, 6, 4, 5)
    )

    runTest(
        testNumber = 5,
        nums = intArrayOf(1, 2, 3, 4, 5, 6, 7),
        ind = 1,
        value = 10,
        expected = intArrayOf(1, 4, 3, 10, 5, 6, 7)
    )
}

fun runTest(
    testNumber: Int,
    nums: IntArray,
    ind: Int,
    value: Int,
    expected: IntArray
) {
    Solution().heapify(nums, ind, value)

    val passed = nums.contentEquals(expected)

    println(
        "Test $testNumber: ${if (passed) "PASSED ✅" else "FAILED ❌"}\n" +
            "Expected: ${expected.contentToString()}\n" +
            "Actual:   ${nums.contentToString()}\n"
    )
}