/*
Dated: Oct-21, 2026

LC 82 — Remove Duplicates from Sorted List II

Given the head of a sorted singly linked list, delete ALL nodes
that have duplicate values, leaving only distinct values.

Return the head of the resulting sorted linked list.

Important:
If a value appears more than once, remove every occurrence
of that value, not just the extra copies.

Examples:

Input:  [1, 2, 3, 3, 4, 4, 5]
Output: [1, 2, 5]

Input:  [1, 1, 1, 2, 3]
Output: [2, 3]

Input:  [1, 1, 2, 2, 3, 3]
Output: []

Constraints:
0 <= number of nodes <= 300
-100 <= Node.val <= 100
The list is sorted in non-decreasing order.

Requirements:
- Do not modify node values.
- Return the resulting linked list.
*/

class ListNode(
    var value: Int,
    var next: ListNode? = null
)

fun solve(head: ListNode?): ListNode? {
    if (head?.next == null) return head
    val dummy = ListNode(-1000)
    dummy.next = head
    var current: ListNode? = head
    var prev: ListNode? = dummy
    
    while (current != null) {
        if (current.next != null && current.value == current.next!!.value) {
            while (current?.next != null && current.value == current.next!!.value) {
                current = current.next
            }
            prev?.next = current?.next
        } else {
            prev = current
        }
        current = current?.next
    }

    return dummy.next
}

fun buildList(values: List<Int>): ListNode? {
    val dummy = ListNode(0)
    var tail = dummy

    for (value in values) {
        tail.next = ListNode(value)
        tail = tail.next!!
    }

    return dummy.next
}

fun toList(head: ListNode?): List<Int> {
    val result = mutableListOf<Int>()
    val visited = java.util.Collections.newSetFromMap(
        java.util.IdentityHashMap<ListNode, Boolean>()
    )

    var current = head

    while (current != null) {
        if (!visited.add(current)) {
            throw IllegalStateException("Cycle detected")
        }

        result.add(current.value)
        current = current.next

        if (result.size > 300) {
            throw IllegalStateException("Output exceeds node limit")
        }
    }

    return result
}

fun main() {
    data class TestCase(
        val input: List<Int>,
        val expected: List<Int>
    )

    val tests = listOf(
        TestCase(
            listOf(1, 2, 3, 3, 4, 4, 5),
            listOf(1, 2, 5)
        ),
        TestCase(
            listOf(1, 1, 1, 2, 3),
            listOf(2, 3)
        ),
        TestCase(
            listOf(1, 1, 2, 2, 3, 3),
            emptyList()
        ),
        TestCase(
            emptyList(),
            emptyList()
        ),
        TestCase(
            listOf(1),
            listOf(1)
        ),
        TestCase(
            listOf(1, 1),
            emptyList()
        ),
        TestCase(
            listOf(1, 2, 3, 4, 5),
            listOf(1, 2, 3, 4, 5)
        ),
        TestCase(
            listOf(1, 1, 2, 3, 4),
            listOf(2, 3, 4)
        ),
        TestCase(
            listOf(1, 2, 3, 4, 4),
            listOf(1, 2, 3)
        ),
        TestCase(
            listOf(1, 2, 2, 3, 4),
            listOf(1, 3, 4)
        ),
        TestCase(
            listOf(1, 1, 2, 3, 3, 4, 5, 5),
            listOf(2, 4)
        ),
        TestCase(
            listOf(1, 1, 1, 1, 1),
            emptyList()
        ),
        TestCase(
            listOf(-3, -3, -2, -1, -1, 0, 1, 1, 2),
            listOf(-2, 0, 2)
        ),
        TestCase(
            listOf(1, 2, 2, 2, 3, 4, 4, 4, 5, 6, 6, 7),
            listOf(1, 3, 5, 7)
        ),
        TestCase(
            listOf(-5, -4, -4, -3, -2, -2, -1, 0, 0, 1),
            listOf(-5, -3, -1, 1)
        )
    )

    var passed = 0

    tests.forEachIndexed { index, test ->
        try {
            val head = buildList(test.input)
            val result = solve(head)
            val actual = toList(result)

            if (actual == test.expected) {
                passed++
                println("Test ${index + 1}: PASS ✅")
            } else {
                println("Test ${index + 1}: FAIL ❌")
            }
            println("---------------------------------")
            println("  Input:    ${test.input}")
            println("  Expected: ${test.expected}")
            println("  Actual:   $actual")
            println("---------------------------------")
        } catch (e: Throwable) {
            println("Test ${index + 1}: FAIL ❌")
            println("  Error: ${e.message}")
        }
    }

    println("\nResult: $passed/${tests.size} passed")
}
