/*
Dated: Oct-03, 2026

Swap Nodes in Pairs

Given the head of a singly linked list, swap every two adjacent nodes
and return the head of the modified list.

You must swap the actual nodes, not just their values.

Examples:
Input:  [1, 2, 3, 4]
Output: [2, 1, 4, 3]

Input:  [1, 2, 3, 4, 5]
Output: [2, 1, 4, 3, 5]

Constraints:
- Number of nodes: 0 to 100
- Node values are in the range 0..100
*/

class ListNode(
    var value: Int,
    var next: ListNode? = null
)

fun solve(head: ListNode?): ListNode? {
    if (head?.next == null) return head

    val newHead = head.next
    var prev: ListNode? = null
    var current: ListNode? = head

    while (current?.next != null) {
        val next = current.next
        val nextGroupStart = next?.next
        prev?.next = next
        current.next = nextGroupStart
        next?.next = current
        prev = current
        current = nextGroupStart
    }

    return newHead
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
    expected: List<Int>
) {
    try {
        val actual = toList(solve(buildList(input)))

        if (actual == expected) {
            println("Test $testNumber: PASS ✅")
        } else {
            println("Test $testNumber: FAIL ❌")
        }
        println("--------------------------------------")
        println("  Input:    ${input.toList()}")
        println("  Expected: $expected")
        println("  Actual:   $actual")
        println("--------------------------------------")
        println()
    } catch (e: NotImplementedError) {
        println("Test $testNumber: FAIL ❌ — solve() not implemented")
    }
}

fun main() {

    // Normal: even number of nodes
    runTest(
        testNumber = 1,
        input = intArrayOf(1, 2, 3, 4),
        expected = listOf(2, 1, 4, 3)
    )

    // Normal: odd number of nodes
    runTest(
        testNumber = 2,
        input = intArrayOf(1, 2, 3, 4, 5),
        expected = listOf(2, 1, 4, 3, 5)
    )

    // Edge: single node
    runTest(
        testNumber = 3,
        input = intArrayOf(7),
        expected = listOf(7)
    )

    // Edge: empty list
    runTest(
        testNumber = 4,
        input = intArrayOf(),
        expected = emptyList()
    )

    // Smallest possible swap
    runTest(
        testNumber = 5,
        input = intArrayOf(10, 20),
        expected = listOf(20, 10)
    )

    // Tricky: repeated values
    runTest(
        testNumber = 6,
        input = intArrayOf(1, 1, 2, 2, 3, 3),
        expected = listOf(1, 1, 2, 2, 3, 3)
    )

    // Longer odd-length list
    runTest(
        testNumber = 7,
        input = intArrayOf(9, 8, 7, 6, 5, 4, 3),
        expected = listOf(8, 9, 6, 7, 4, 5, 3)
    )
}
