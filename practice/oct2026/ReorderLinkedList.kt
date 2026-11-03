/*
Dated: Oct-11, 2026

LeetCode 143 — Reorder List
Difficulty: Medium

You are given the head of a singly linked list.

The list can be represented as:

L0 → L1 → L2 → ... → Ln-1 → Ln

Reorder it into:

L0 → Ln → L1 → Ln-1 → L2 → Ln-2 → ...

You must rearrange the existing nodes.
You cannot modify the values stored in the nodes.

IMPORTANT:
- Modify the linked list in place.
- Preserve the original node values.
- Do not create replacement nodes.
- The function does not return a new head.
- The final node must point to null.

Examples:

Input:  [1, 2, 3, 4]
Output: [1, 4, 2, 3]

Input:  [1, 2, 3, 4, 5]
Output: [1, 5, 2, 4, 3]

Input:  [1, 2, 3, 4, 5, 6]
Output: [1, 6, 2, 5, 3, 4]

Constraints:
- 1 <= number of nodes <= 50_000
- 1 <= node.value <= 1000

Challenge:
- O(n) time
- O(1) auxiliary space
*/

class ListNode(
    val value: Int,
    var next: ListNode? = null
)

fun solve(head: ListNode?) {
    if (head?.next == null) return

    var slow: ListNode? = head
    var fast: ListNode? = head
    var prev: ListNode? = null

    
    while (fast?.next != null) {
        prev = slow
        slow = slow?.next
        fast = fast.next?.next
    }
    prev?.next = null
    
    fast = revert(slow)
    slow = head

    
    while (slow != null && fast != null) {
        val slowNext = slow.next
        val fastNext = fast.next
        slow.next = fast
        if (slowNext != null) fast.next = slowNext
        fast = fastNext
        slow = slowNext
    }
}

private fun revert(node: ListNode?): ListNode? {
    var prev: ListNode? = null
    var current: ListNode? = node
    while (current != null) {
        val next = current.next
        current.next = prev
        prev = current
        current = next
    }
    return prev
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

fun toList(head: ListNode?, maxNodes: Int = 100): List<Int> {
    val result = mutableListOf<Int>()
    val visited = java.util.Collections.newSetFromMap(
        java.util.IdentityHashMap<ListNode, Boolean>()
    )

    var current = head

    while (current != null) {
        if (!visited.add(current)) {
            throw IllegalStateException("Cycle detected in linked list")
        }

        if (result.size >= maxNodes) {
            throw IllegalStateException("List exceeds expected size")
        }

        result.add(current.value)
        current = current.next
    }

    return result
}

fun runTest(
    number: Int,
    input: IntArray,
    expected: List<Int>
) {
    println("----------------------------")

    try {
        val head = buildList(input)
        solve(head)

        val actual = toList(head)
        val passed = actual == expected

        println("Test $number: ${if (passed) "PASS ✅" else "FAIL ❌"}")
        println("----------------------------")
        println("  Input:    ${input.toList()}")
        println("  Expected: $expected")
        println("  Actual:   $actual")

    } catch (e: NotImplementedError) {
        println("Test $number: FAIL ❌ — Not implemented")
    } catch (e: Exception) {
        println("Test $number: FAIL ❌")
        println("  Input:    ${input.toList()}")
        println("  Expected: $expected")
        println("  Error:    ${e.message}")
    }
}

fun main() {

    runTest(
        1,
        intArrayOf(1, 2, 3, 4),
        listOf(1, 4, 2, 3)
    )

    runTest(
        2,
        intArrayOf(1, 2, 3, 4, 5),
        listOf(1, 5, 2, 4, 3)
    )

    runTest(
        3,
        intArrayOf(1, 2, 3, 4, 5, 6),
        listOf(1, 6, 2, 5, 3, 4)
    )

    runTest(
        4,
        intArrayOf(1),
        listOf(1)
    )

    runTest(
        5,
        intArrayOf(1, 2),
        listOf(1, 2)
    )

    runTest(
        6,
        intArrayOf(1, 2, 3),
        listOf(1, 3, 2)
    )

    runTest(
        7,
        intArrayOf(10, 20, 30, 40, 50, 60, 70),
        listOf(10, 70, 20, 60, 30, 50, 40)
    )

    runTest(
        8,
        intArrayOf(5, 5, 5, 5, 5),
        listOf(5, 5, 5, 5, 5)
    )

    runTest(
        9,
        intArrayOf(9, 8, 7, 6, 5, 4, 3, 2),
        listOf(9, 2, 8, 3, 7, 4, 6, 5)
    )

    runTest(
        10,
        intArrayOf(11, 22, 33, 44, 55, 66, 77, 88, 99),
        listOf(11, 99, 22, 88, 33, 77, 44, 66, 55)
    )
}
