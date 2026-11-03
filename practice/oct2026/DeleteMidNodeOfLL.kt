/*
Dated: Oct-11, 2026

LeetCode 2095 — Delete the Middle Node of a Linked List
Difficulty: Medium

Given the head of a singly linked list, delete its middle node
and return the head of the modified list.

The middle node of a linked list of size n is the node at index
floor(n / 2), using 0-based indexing.

Important:
- If the list has an odd number of nodes, delete the middle node.
- If the list has an even number of nodes, delete the SECOND
  of the two middle nodes.
- If the list contains only one node, return null.
- Delete the actual node from the linked list.
- Preserve the relative order of all remaining nodes.

Input:
- head: ListNode?

Output:
- ListNode? representing the modified list.

Constraints:
- 1 <= number of nodes <= 100_000
- 1 <= node.value <= 100_000

Examples:

Input:  [1, 3, 4, 7, 1, 2, 6]
Output: [1, 3, 4, 1, 2, 6]

Input:  [1, 2, 3, 4]
Output: [1, 2, 4]

Input:  [1]
Output: []
*/

class ListNode(
    val value: Int,
    var next: ListNode? = null
)

fun solve(head: ListNode?): ListNode? {
    if (head?.next == null) return null

    var hare: ListNode? = head
    var tortoise: ListNode? = head
    var prev: ListNode? = null

    while (hare?.next != null) {
        hare = hare.next?.next
        prev = tortoise
        tortoise = tortoise?.next
    }

    prev?.next = tortoise?.next
    return head
}

fun buildList(values: IntArray): ListNode? {
    val dummy = ListNode(0)
    var tail = dummy

    for (value in values) {
        val node = ListNode(value)
        tail.next = node
        tail = node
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
        println("----------------------------")
        println("  Input:    ${input.toList()}")
        println("  Expected: $expected")
        println("  Actual:   $actual")
        println("----------------------------")
    } catch (e: NotImplementedError) {
        println("Test $testNumber: FAIL ❌ — solve() not implemented")
        println("  Input:    ${input.toList()}")
        println("  Expected: $expected")
    }
}

fun main() {

    // Odd length.
    runTest(
        testNumber = 1,
        input = intArrayOf(1, 3, 4, 7, 1, 2, 6),
        expected = listOf(1, 3, 4, 1, 2, 6)
    )

    // Even length.
    runTest(
        testNumber = 2,
        input = intArrayOf(1, 2, 3, 4),
        expected = listOf(1, 2, 4)
    )

    // Single node.
    runTest(
        testNumber = 3,
        input = intArrayOf(1),
        expected = emptyList()
    )

    // Two nodes: delete the second.
    runTest(
        testNumber = 4,
        input = intArrayOf(1, 2),
        expected = listOf(1)
    )

    // Three nodes.
    runTest(
        testNumber = 5,
        input = intArrayOf(1, 2, 3),
        expected = listOf(1, 3)
    )

    // All values equal.
    runTest(
        testNumber = 6,
        input = intArrayOf(5, 5, 5, 5, 5),
        expected = listOf(5, 5, 5, 5)
    )

    // Six nodes.
    runTest(
        testNumber = 7,
        input = intArrayOf(10, 20, 30, 40, 50, 60),
        expected = listOf(10, 20, 30, 50, 60)
    )

    // Middle node has a duplicate value elsewhere.
    runTest(
        testNumber = 8,
        input = intArrayOf(2, 7, 2, 9, 2),
        expected = listOf(2, 7, 9, 2)
    )

    // Nine nodes.
    runTest(
        testNumber = 9,
        input = intArrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9),
        expected = listOf(1, 2, 3, 4, 6, 7, 8, 9)
    )

    // Eight nodes.
    runTest(
        testNumber = 10,
        input = intArrayOf(8, 7, 6, 5, 4, 3, 2, 1),
        expected = listOf(8, 7, 6, 5, 3, 2, 1)
    )
}
