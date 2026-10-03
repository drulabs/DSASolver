/*
 * DSA Revision Problem: Remove Nth Node From End of List
 *
 * Given the head of a singly linked list and an integer n,
 * remove the nth node from the end of the list and return the new head.
 *
 * Input:
 * - head: first node of a singly linked list, or null
 * - n: position from the end of the list (1-based)
 *
 * Output:
 * - Head of the list after removing the requested node
 *
 * Constraints:
 * - The number of nodes is in [1, 30]
 * - 0 <= Node.val <= 100
 * - 1 <= n <= number of nodes
 */

class ListNode(
    val value: Int,
    var next: ListNode? = null
)

private fun solve(head: ListNode?, n: Int): ListNode? {
    var right: ListNode? = head
    var prev: ListNode? = null
    var left: ListNode? = null
    var counter = 0
    
    while (right != null) {
        counter++
        right = right.next
        if (counter == n) left = head
        if (counter > n) {
            prev = left
            left = left?.next
        }
    }

    return if (left == head) {
        val next = left?.next
        left?.next = null
        next
    } else {
        prev?.next = left?.next
        head
    }
}

private fun buildList(vararg values: Int): ListNode? {
    if (values.isEmpty()) return null

    val dummy = ListNode(0)
    var current = dummy

    for (value in values) {
        current.next = ListNode(value)
        current = current.next!!
    }

    return dummy.next
}

private fun toList(head: ListNode?): List<Int> {
    val result = mutableListOf<Int>()
    var current = head

    while (current != null) {
        result += current.value
        current = current.next
    }

    return result
}

fun main() {
    data class TestCase(
        val head: ListNode?,
        val n: Int,
        val expected: List<Int>
    )

    val tests = listOf(
        // Normal case: remove 4
        TestCase(
            head = buildList(1, 2, 3, 4, 5),
            n = 2,
            expected = listOf(1, 2, 3, 5)
        ),

        // Single-node list: remove the only node
        TestCase(
            head = buildList(1),
            n = 1,
            expected = emptyList()
        ),

        // Remove the last node
        TestCase(
            head = buildList(1, 2),
            n = 1,
            expected = listOf(1)
        ),

        // Remove the head
        TestCase(
            head = buildList(1, 2),
            n = 2,
            expected = listOf(2)
        ),

        // Remove from the middle
        TestCase(
            head = buildList(10, 20, 30, 40, 50, 60),
            n = 3,
            expected = listOf(10, 20, 30, 50, 60)
        ),

        // Remove head from a longer list
        TestCase(
            head = buildList(7, 8, 9, 10),
            n = 4,
            expected = listOf(8, 9, 10)
        )
    )

    tests.forEachIndexed { index, test ->
        val actual = toList(solve(test.head, test.n))

        println(
            "Test ${index + 1}: " +
                "expected=${test.expected}, actual=$actual, " +
                if (actual == test.expected) "PASS" else "FAIL"
        )
    }
}