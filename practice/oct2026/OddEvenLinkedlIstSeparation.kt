/*
Dated: Oct-10, 2026

Title: Odd Even Linked List (LeetCode 328)

Given the head of a singly linked list, rearrange the nodes so
that all nodes at odd positions appear first, followed by all
nodes at even positions.

Positions are 1-indexed.

The relative order of nodes within the odd and even groups
must remain unchanged.

You must rearrange the existing nodes, not create a new list.

Input:
- head: ListNode?

Output:
- ListNode?: Head of the rearranged linked list.

Constraints:
- 0 <= Number of nodes <= 10_000
- 0 <= Node values <= 1_000
- O(1) auxiliary space required.

Example 1:
Input:    [1, 2, 3, 4, 5]
Expected: [1, 3, 5, 2, 4]

Example 2:
Input:    [2, 1, 3, 5, 6, 4, 7]
Expected: [2, 3, 6, 7, 1, 5, 4]
*/

class ListNode(
    var value: Int,
    var next: ListNode? = null
)

fun solve(head: ListNode?): ListNode? {
    if (head?.next == null) return head

    var odds: ListNode? = head
    var oddTail: ListNode? = null
    var evens: ListNode? = head.next
    val evenHead: ListNode? = evens

    while (odds != null || evens != null) {
        odds?.next = odds.next?.next
        if (odds != null) oddTail = odds
        odds = odds?.next
        evens?.next = evens.next?.next
        evens = evens?.next
    }

    oddTail?.next = evenHead

    return head

}

fun buildList(values: IntArray): ListNode? {
    val dummy = ListNode(0)
    var current = dummy

    for (value in values) {
        current.next = ListNode(value)
        current = current.next!!
    }

    return dummy.next
}

fun toList(head: ListNode?, limit: Int = 10_001): List<Int> {
    val result = mutableListOf<Int>()
    var current = head

    while (current != null && result.size < limit) {
        result.add(current.value)
        current = current.next
    }

    return result
}

fun runTest(
    testNumber: Int,
    input: IntArray,
    expected: IntArray
) {
    try {
        val head = buildList(input)
        val result = solve(head)
        val actual = toList(result)
        val expectedList = expected.toList()

        if (actual == expectedList) {
            println("Test $testNumber: PASS ✅")
        } else {
            println("Test $testNumber: FAIL ❌")
            println("  Input:    ${input.take(20)}")
            println("  Expected: ${expectedList.take(20)}")
            println("  Actual:   ${actual.take(20)}")
        }

    } catch (e: NotImplementedError) {
        println("Test $testNumber: FAIL ❌ — Not implemented")
    } catch (e: Exception) {
        println("Test $testNumber: FAIL ❌ — ${e.message}")
    }
}

fun main() {

    // Normal: Odd number of nodes
    runTest(
        testNumber = 1,
        input = intArrayOf(1, 2, 3, 4, 5),
        expected = intArrayOf(1, 3, 5, 2, 4)
    )

    // Normal: Even number of nodes
    runTest(
        testNumber = 2,
        input = intArrayOf(1, 2, 3, 4, 5, 6),
        expected = intArrayOf(1, 3, 5, 2, 4, 6)
    )

    // LeetCode example
    runTest(
        testNumber = 3,
        input = intArrayOf(2, 1, 3, 5, 6, 4, 7),
        expected = intArrayOf(2, 3, 6, 7, 1, 5, 4)
    )

    // Edge: Empty list
    runTest(
        testNumber = 4,
        input = intArrayOf(),
        expected = intArrayOf()
    )

    // Edge: Single node
    runTest(
        testNumber = 5,
        input = intArrayOf(42),
        expected = intArrayOf(42)
    )

    // Edge: Two nodes
    runTest(
        testNumber = 6,
        input = intArrayOf(10, 20),
        expected = intArrayOf(10, 20)
    )

    // Edge: Three nodes
    runTest(
        testNumber = 7,
        input = intArrayOf(10, 20, 30),
        expected = intArrayOf(10, 30, 20)
    )

    // Tricky: Duplicate values
    runTest(
        testNumber = 8,
        input = intArrayOf(1, 1, 2, 2, 3, 3),
        expected = intArrayOf(1, 2, 3, 1, 2, 3)
    )

    // Tricky: All identical values
    runTest(
        testNumber = 9,
        input = intArrayOf(7, 7, 7, 7, 7),
        expected = intArrayOf(7, 7, 7, 7, 7)
    )

    // Tricky: Eight nodes
    runTest(
        testNumber = 10,
        input = intArrayOf(8, 7, 6, 5, 4, 3, 2, 1),
        expected = intArrayOf(8, 6, 4, 2, 7, 5, 3, 1)
    )

    // Tricky: Nine nodes
    runTest(
        testNumber = 11,
        input = intArrayOf(9, 1, 8, 2, 7, 3, 6, 4, 5),
        expected = intArrayOf(9, 8, 7, 6, 5, 1, 2, 3, 4)
    )

    // Boundary: Maximum input size
    runTest(
        testNumber = 12,
        input = IntArray(10_000) { it % 1_001 },
        expected = IntArray(10_000) { index ->
            val originalIndex =
                if (index < 5_000) index * 2
                else (index - 5_000) * 2 + 1

            originalIndex % 1_001
        }
    )
}