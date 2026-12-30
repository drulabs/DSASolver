
/*
 * Dated: Dec-29, 2026
 *
 * Problem: Remove Nth Node From End of List (LC 19)
 * Difficulty: Medium
 *
 * Given the head of a singly linked list and an
 * integer n, remove the nth node from the end
 * of the list and return the head of the modified list.
 *
 * The last node is considered the first node
 * from the end.
 *
 * The relative order of all remaining nodes
 * must be preserved.
 *
 * If removing the node leaves the list empty,
 * return null.
 *
 * Examples:
 *
 * 1. head = [1, 2, 3, 4, 5], n = 2
 *    Output: [1, 2, 3, 5]
 *    Explanation: The second node from the end
 *    contains 4, so that node is removed.
 *
 * 2. head = [1], n = 1
 *    Output: []
 *    Explanation: Removing the only node leaves
 *    an empty list.
 *
 * 3. head = [1, 2], n = 2
 *    Output: [2]
 *    Explanation: The second node from the end
 *    is the head of the list.
 *
 * 4. head = [1, 2, 3, 2, 4], n = 2
 *    Output: [1, 2, 3, 4]
 *    Explanation: Only the second node from the
 *    end is removed. The earlier occurrence of
 *    the value 2 remains in the list.
 *
 * Constraints:
 * - Let sz be the number of nodes in the list.
 * - 1 <= sz <= 30
 * - 0 <= Node.val <= 100
 * - 1 <= n <= sz
 * - Each test list contains at most 20 elements.
 */

class ListNode(var `val`: Int) {
    var next: ListNode? = null
}

fun removeNthFromEnd(head: ListNode?, n: Int): ListNode? {
    var prev: ListNode? = null
    var slow: ListNode? = head
    var fast: ListNode? = head

    repeat(n) {
        fast = fast?.next
    }

    while(fast != null) {
        prev = slow
        slow = slow?.next
        fast = fast.next
    }

    if (slow == head) return head?.next

    prev?.next = slow?.next

    return head
}

fun main() {

    fun buildList(values: List<Int>): ListNode? {
        var head: ListNode? = null
        var tail: ListNode? = null

        for (value in values) {
            val node = ListNode(value)

            if (head == null) {
                head = node
            } else {
                tail?.next = node
            }

            tail = node
        }

        return head
    }

    fun toValues(head: ListNode?): List<Int> {
        val values = mutableListOf<Int>()
        val visited = mutableSetOf<ListNode>()
        var current = head

        while (current != null) {
            check(visited.add(current)) {
                "Cycle detected in returned list"
            }

            check(values.size < 30) {
                "Returned list exceeds permitted length"
            }

            values.add(current.`val`)
            current = current.next
        }

        return values
    }

    fun display(values: List<Int>): String {
        return if (values.size <= 20) {
            values.toString()
        } else {
            "${values.take(20)} ... (size=${values.size})"
        }
    }

    fun test(
        name: String,
        values: List<Int>,
        n: Int,
        expected: List<Int>
    ) {
        val result = runCatching {
            val head = buildList(values)
            val modified = removeNthFromEnd(head, n)
            toValues(modified)
        }

        val actual = result.getOrNull()
        val passed = result.isSuccess && actual == expected

        val actualText = actual?.let {
            display(it)
        } ?: result.exceptionOrNull()?.let {
            "${it::class.simpleName}: ${it.message}"
        } ?: "null"

        println("${if (passed) "PASS ✅" else "FAIL ❌"}: $name")
        println("Input:    ${display(values)}, n = $n")
        println("Expected: ${display(expected)}")
        println("Actual:   $actualText")
        println()
    }

    test(
        "Standard example",
        listOf(1, 2, 3, 4, 5),
        2,
        listOf(1, 2, 3, 5)
    )

    test(
        "Single node",
        listOf(1),
        1,
        emptyList()
    )

    test(
        "Two nodes, remove head",
        listOf(1, 2),
        2,
        listOf(2)
    )

    test(
        "Two nodes, remove tail",
        listOf(1, 2),
        1,
        listOf(1)
    )

    test(
        "Remove head",
        listOf(1, 2, 3, 4, 5),
        5,
        listOf(2, 3, 4, 5)
    )

    test(
        "Remove tail",
        listOf(1, 2, 3, 4, 5),
        1,
        listOf(1, 2, 3, 4)
    )

    test(
        "Remove middle node",
        listOf(1, 2, 3, 4, 5),
        3,
        listOf(1, 2, 4, 5)
    )

    test(
        "Remove second node from beginning",
        listOf(1, 2, 3, 4, 5),
        4,
        listOf(1, 3, 4, 5)
    )

    test(
        "Duplicate values",
        listOf(1, 2, 3, 2, 4),
        2,
        listOf(1, 2, 3, 4)
    )

    test(
        "All identical values",
        listOf(7, 7, 7, 7, 7),
        3,
        listOf(7, 7, 7, 7)
    )

    test(
        "Repeated head value",
        listOf(5, 1, 5, 2, 5),
        5,
        listOf(1, 5, 2, 5)
    )

    test(
        "Repeated tail value",
        listOf(5, 1, 5, 2, 5),
        1,
        listOf(5, 1, 5, 2)
    )

    test(
        "Strictly decreasing values",
        listOf(9, 8, 7, 6, 5),
        3,
        listOf(9, 8, 6, 5)
    )

    test(
        "Zero-valued node",
        listOf(1, 0, 2, 3),
        3,
        listOf(1, 2, 3)
    )

    test(
        "Boundary values",
        listOf(0, 100, 0, 100),
        3,
        listOf(0, 0, 100)
    )

    test(
        "Alternating values",
        listOf(1, 2, 1, 2, 1, 2),
        4,
        listOf(1, 2, 2, 1, 2)
    )

    test(
        "Twenty nodes, remove head",
        (1..20).toList(),
        20,
        (2..20).toList()
    )

    test(
        "Twenty nodes, remove tail",
        (1..20).toList(),
        1,
        (1..19).toList()
    )

    test(
        "Twenty nodes, remove interior node",
        (1..20).toList(),
        10,
        (1..10).toList() + (12..20).toList()
    )

    test(
        "Twenty identical nodes",
        List(20) { 42 },
        10,
        List(19) { 42 }
    )
}
