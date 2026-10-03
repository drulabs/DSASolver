/*
Problem: Implement Min Heap

Implement a Min Heap with the following methods:

- insert(x): Insert `x` into the min-heap.
- getMin(): Return the minimum value.
- extractMin(): Remove the minimum element.
- heapSize(): Return the current number of elements.
- isEmpty(): Return whether the heap is empty.
- changeKey(ind, value): Change the value at the given 0-based index.
- initializeHeap(): Initialize or reset the heap.

Example 1:
Input:
operations = [
    "initializeHeap", "insert", "insert", "insert", "getMin",
    "heapSize", "isEmpty", "extractMin", "changeKey", "getMin"
]
values = [[4], [1], [10], [0, 16]]

Output:
[null, null, null, null, 1, 3, 0, null, null, 10]

Example 2:
Input:
operations = [
    "initializeHeap", "insert", "insert", "extractMin", "getMin",
    "insert", "heapSize", "isEmpty", "extractMin", "changeKey", "getMin"
]
values = [[4], [1], [1], [0, 2]]

Output:
[null, null, null, null, 4, null, 2, 0, null, null, 2]

For the test output:
- `isEmpty() == true` is displayed as 1.
- `isEmpty() == false` is displayed as 0.
- Methods that do not return a value are displayed as null.
*/

class Solution {
    
    private lateinit var heap: MutableList<Int>

    fun initializeHeap() {
        heap = mutableListOf()
    }

    fun insert(key: Int) {
        heap.add(key)
        minHeapifyUp(heap, heap.lastIndex)
    }

    fun changeKey(index: Int, newVal: Int) {
        val oldVal = heap[index]
        heap[index] = newVal
        if (oldVal < newVal) {
            minHeapifyDown(heap, index)
        } else {
            minHeapifyUp(heap, index)
        }
    }

    fun extractMin() {
        val last = heap.removeLastOrNull() ?: return
        if (heap.isNotEmpty()) {
            heap[0] = last
            minHeapifyDown(heap, 0)
        }
    }

    fun isEmpty(): Boolean {
        return heap.isEmpty()
    }

    fun getMin(): Int {
        return heap[0]
    }

    fun heapSize(): Int {
        return heap.size
    }
}

private fun minHeapifyDown(nums: MutableList<Int>, index: Int) {
    var smallest = index
    val left = 2 * index + 1
    val right = left + 1

    if (left < nums.size && nums[smallest] > nums[left])
        smallest = left
    
    if (right < nums.size && nums[smallest] > nums[right])
        smallest = right
    
    if (smallest != index) {
        val temp = nums[index]
        nums[index] = nums[smallest]
        nums[smallest] = temp
        minHeapifyDown(nums, smallest)
    }
}

private fun minHeapifyUp(nums: MutableList<Int>, index: Int) {
    if (index == 0) return

    val parent = (index - 1)/2
    if (nums[index] < nums[parent]) {
        val temp = nums[index]
        nums[index] = nums[parent]
        nums[parent] = temp
        minHeapifyUp(nums, parent)
    }
}

fun main() {
    runTest(
        testNumber = 1,
        expected = listOf(
            null, null, null, null, 1, 3, 0, null, null, 10
        )
    ) { heap, output ->
        heap.initializeHeap()
        output.add(null)

        heap.insert(4)
        output.add(null)

        heap.insert(1)
        output.add(null)

        heap.insert(10)
        output.add(null)

        output.add(heap.getMin())
        output.add(heap.heapSize())
        output.add(if (heap.isEmpty()) 1 else 0)

        heap.extractMin()
        output.add(null)

        heap.changeKey(0, 16)
        output.add(null)

        output.add(heap.getMin())
    }

    runTest(
        testNumber = 2,
        expected = listOf(
            null, null, null, null, 4, null, 2, 0, null, null, 2
        )
    ) { heap, output ->
        heap.initializeHeap()
        output.add(null)

        heap.insert(4)
        output.add(null)

        heap.insert(1)
        output.add(null)

        heap.extractMin()
        output.add(null)

        output.add(heap.getMin())

        heap.insert(1)
        output.add(null)

        output.add(heap.heapSize())
        output.add(if (heap.isEmpty()) 1 else 0)

        heap.extractMin()
        output.add(null)

        heap.changeKey(0, 2)
        output.add(null)

        output.add(heap.getMin())
    }

    runTest(
        testNumber = 3,
        expected = listOf(null, 1, 0, null, 0, 5)
    ) { heap, output ->
        heap.initializeHeap()
        output.add(null)

        output.add(if (heap.isEmpty()) 1 else 0)
        output.add(heap.heapSize())

        heap.insert(5)
        output.add(null)

        output.add(if (heap.isEmpty()) 1 else 0)
        output.add(heap.getMin())
    }

    runTest(
        testNumber = 4,
        expected = listOf(
            null, null, null, null, null, null,
            1, null, 2, null, 4
        )
    ) { heap, output ->
        heap.initializeHeap()
        output.add(null)

        heap.insert(2)
        output.add(null)

        heap.insert(4)
        output.add(null)

        heap.insert(6)
        output.add(null)

        heap.insert(8)
        output.add(null)

        heap.changeKey(3, 1)
        output.add(null)

        output.add(heap.getMin())

        heap.extractMin()
        output.add(null)

        output.add(heap.getMin())

        heap.changeKey(0, 10)
        output.add(null)

        output.add(heap.getMin())
    }

    runTest(
        testNumber = 5,
        expected = listOf(
            null, null, null, null, 0, 1, null, 7
        )
    ) { heap, output ->
        heap.initializeHeap()
        output.add(null)

        heap.insert(3)
        output.add(null)

        heap.insert(1)
        output.add(null)

        heap.initializeHeap()
        output.add(null)

        output.add(heap.heapSize())
        output.add(if (heap.isEmpty()) 1 else 0)

        heap.insert(7)
        output.add(null)

        output.add(heap.getMin())
    }
}

fun runTest(
    testNumber: Int,
    expected: List<Any?>,
    operations: (Solution, MutableList<Any?>) -> Unit
) {
    val heap = Solution()
    val actual = mutableListOf<Any?>()

    operations(heap, actual)

    val passed = actual == expected

    println(
        "Test $testNumber: ${if (passed) "PASSED ✅" else "FAILED ❌"}\n" +
            "Expected: $expected\n" +
            "Actual:   $actual\n"
    )
}
