/*
Dated: Oct-06, 2026

Partition Linked List

Given the head of a linked list and an integer x, rearrange the list so that
all nodes with values less than x appear before nodes with values greater than
or equal to x.

The original relative order of nodes in each group must be preserved.

Input:
- head: Head of a singly linked list.
- x: Partition value.

Output:
- Head of the rearranged linked list.

Constraints:
- Number of nodes: 0..200
- -100 <= Node.val <= 100
- -200 <= x <= 200

Examples:
head = [1, 4, 3, 2, 5, 2], x = 3
output = [1, 2, 2, 4, 3, 5]

head = [2, 1], x = 2
output = [1, 2]
*/

class ListNode(
    val value: Int,
    var next: ListNode? = null
)

fun solve(head: ListNode?, x: Int): ListNode? {
    if (head?.next == null) return head

    var current: ListNode? = head
    var lessers: ListNode? = null
    var lessersHead: ListNode? = null
    var greaters: ListNode? = null
    var greatersHead: ListNode? = null

    while (current != null) {
        val next = current.next
        if (current.value < x) {
            lessers?.next = current
            lessers = current
            if (lessersHead == null) {
                lessersHead = lessers
            }
        } else {
            greaters?.next = current
            greaters = current
            if (greatersHead == null) {
                greatersHead = greaters
            }
        }
        current.next = null
        current = next
    }

    lessers?.next = greatersHead

    return lessersHead ?: greatersHead
}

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
    values: IntArray,
    x: Int,
    expected: List<Int>
) {
    try {
        val actual = toList(solve(buildList(values), x))

        if (actual == expected) {
            println("Test $testNumber: PASS ✅")
        } else {
            println("Test $testNumber: FAIL ❌")
            println("  Input:    ${values.toList()}, x = $x")
            println("  Expected: $expected")
            println("  Actual:   $actual")
        }
    } catch (e: NotImplementedError) {
        println("Test $testNumber: FAIL ❌ — solve() not implemented")
        println("  Input:    ${values.toList()}, x = $x")
        println("  Expected: $expected")
    }
}

fun main() {
    runTest(
        testNumber = 1,
        values = intArrayOf(1, 4, 3, 2, 5, 2),
        x = 3,
        expected = listOf(1, 2, 2, 4, 3, 5)
    )

    runTest(
        testNumber = 2,
        values = intArrayOf(2, 1),
        x = 2,
        expected = listOf(1, 2)
    )

    // No node needs to move.
    runTest(
        testNumber = 3,
        values = intArrayOf(1, 2, 3, 4),
        x = 5,
        expected = listOf(1, 2, 3, 4)
    )

    // Every node belongs to the >= x group.
    runTest(
        testNumber = 4,
        values = intArrayOf(5, 4, 3, 2),
        x = 2,
        expected = listOf(5, 4, 3, 2)
    )

    // Relative order inside both groups must be preserved.
    runTest(
        testNumber = 5,
        values = intArrayOf(3, 1, 2, 3, 0, 4, 2),
        x = 3,
        expected = listOf(1, 2, 0, 2, 3, 3, 4)
    )

    // Values equal to x belong to the second group.
    runTest(
        testNumber = 6,
        values = intArrayOf(2, 2, 1, 2, 0, 2),
        x = 2,
        expected = listOf(1, 0, 2, 2, 2, 2)
    )

    // Single node.
    runTest(
        testNumber = 7,
        values = intArrayOf(1),
        x = 1,
        expected = listOf(1)
    )

    // Empty list.
    runTest(
        testNumber = 8,
        values = intArrayOf(),
        x = 10,
        expected = emptyList()
    )
}