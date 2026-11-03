/*
Dated: Oct-04, 2026

Reverse Nodes in K-Group

Given the head of a singly linked list and an integer k, reverse the nodes
of the list k at a time and return the modified list.

If the number of nodes remaining at the end is less than k,
leave those nodes unchanged.

You must reverse the actual nodes, not just their values.

Examples:
Input:  head = [1, 2, 3, 4, 5], k = 2
Output: [2, 1, 4, 3, 5]

Input:  head = [1, 2, 3, 4, 5], k = 3
Output: [3, 2, 1, 4, 5]

Constraints:
- Number of nodes: 0 to 5000
- 1 <= k <= number of nodes when the list is non-empty
- Node values are in the range 0..1000
*/

class ListNode(
    var value: Int,
    var next: ListNode? = null
)

fun solve(head: ListNode?, k: Int): ListNode? {
    if (head?.next == null || k == 1) return head

    var newHead: ListNode? = null
    var prev: ListNode? = null
    var current: ListNode? = head

    while (current != null) {
        var counter = 1
        val start = current
        while(counter++ < k && current != null) {
            current = current.next
        }
        if (current == null) break

        var end = current.next
        val reversedGroupHead = reverse(start, end)
        if (newHead == null) newHead = reversedGroupHead
        prev?.next = reversedGroupHead
        start.next = end
        prev = start
        current = end
    }

    return newHead
}

private fun reverse(start: ListNode?, end: ListNode? = null): ListNode? {
    if (start?.next == null) return start

    var prev: ListNode? = null
    var current: ListNode? = start
    while (current != end) {
        val next = current?.next
        current?.next = prev
        prev = current
        current = next
    }

    return prev
}


// -------------------- TEST HARNESS --------------------

fun buildList(values: IntArray): ListNode? {
    if (values.isEmpty()) return null

    val dummy = ListNode(0)
    var current = dummy

    for (value in values) {
        current.next = ListNode(value)
        current = current.next!!
    }

    return dummy.next
}

fun toList(head: ListNode?): List<Int> {
    val result = mutableListOf<Int>()
    var current = head

    while (current != null) {
        result.add(current.value)
        current = current.next
    }

    return result
}

fun runTest(
    testNumber: Int,
    input: IntArray,
    k: Int,
    expected: List<Int>
) {
    try {
        val actual = toList(solve(buildList(input), k))

        if (actual == expected) {
            println("Test $testNumber: PASS ✅")
        } else {
            println("Test $testNumber: FAIL ❌")
            println("  Input:    ${input.toList()}")
            println("  k:        $k")
            println("  Expected: $expected")
            println("  Actual:   $actual")
        }
    } catch (e: NotImplementedError) {
        println("Test $testNumber: FAIL ❌ — solve() not implemented")
    }
}

fun main() {

    // Groups of 2, one node remains
    runTest(
        testNumber = 1,
        input = intArrayOf(1, 2, 3, 4, 5),
        k = 2,
        expected = listOf(2, 1, 4, 3, 5)
    )

    // First group reversed, final incomplete group unchanged
    runTest(
        testNumber = 2,
        input = intArrayOf(1, 2, 3, 4, 5),
        k = 3,
        expected = listOf(3, 2, 1, 4, 5)
    )

    // Every group is complete
    runTest(
        testNumber = 3,
        input = intArrayOf(1, 2, 3, 4, 5, 6),
        k = 3,
        expected = listOf(3, 2, 1, 6, 5, 4)
    )

    // k = 1: list remains unchanged
    runTest(
        testNumber = 4,
        input = intArrayOf(1, 2, 3, 4),
        k = 1,
        expected = listOf(1, 2, 3, 4)
    )

    // k equals the entire list length
    runTest(
        testNumber = 5,
        input = intArrayOf(10, 20, 30, 40, 50),
        k = 5,
        expected = listOf(50, 40, 30, 20, 10)
    )

    // Multiple complete groups followed by an incomplete group
    runTest(
        testNumber = 6,
        input = intArrayOf(1, 2, 3, 4, 5, 6, 7, 8),
        k = 3,
        expected = listOf(3, 2, 1, 6, 5, 4, 7, 8)
    )

    // Two complete groups with repeated values
    runTest(
        testNumber = 7,
        input = intArrayOf(1, 1, 2, 3, 3, 4),
        k = 3,
        expected = listOf(2, 1, 1, 4, 3, 3)
    )

    // Empty list
    runTest(
        testNumber = 8,
        input = intArrayOf(),
        k = 1,
        expected = emptyList()
    )

    // big linked list
    runTest(
        testNumber = 9,
        input = intArrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12),
        k = 5,
        expected = listOf(5, 4, 3, 2, 1, 10, 9, 8, 7, 6, 11, 12)
    )
}
