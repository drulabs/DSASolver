/*
 * Daily DSA Drill — Reorder List
 *
 * Given the head of a singly linked list:
 *
 *   L0 -> L1 -> L2 -> ... -> Ln
 *
 * Reorder it in-place to:
 *
 *   L0 -> Ln -> L1 -> Ln-1 -> L2 -> Ln-2 -> ...
 *
 * Do not change the values stored in the nodes.
 * Rearrange the existing nodes and return the head.
 *
 * Examples:
 *   [1,2,3,4]   -> [1,4,2,3]
 *   [1,2,3,4,5] -> [1,5,2,4,3]
 *
 * Constraints:
 *   0 <= number of nodes <= 100_000
 *   -1000 <= Node.val <= 1000
 */

class ListNode(
    var `val`: Int,
    var next: ListNode? = null
)

fun solve(head: ListNode?): ListNode? {
    if (head == null || head.next == null) return head

    var slow: ListNode? = head
    var fast: ListNode? = head
    var prev: ListNode? = null

    // find mid
    while (fast?.next != null) {
        prev = slow
        slow = slow?.next
        fast = fast.next?.next
    }
    prev?.next = null
    // rever from mid to end
    fast = revert(slow)
    slow = head

    // rewire
    while (slow != null && fast != null) {
        val slowNext = slow.next
        val fastNext = fast.next
        slow.next = fast
        if (slowNext != null) fast.next = slowNext
        fast = fastNext
        slow = slowNext
    }

    return head
}

private fun revert(node: ListNode?): ListNode? {
    if (node == null) return null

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
        result.add(current.`val`)
        current = current.next
    }

    return result
}

data class TestCase(
    val input: IntArray,
    val expected: List<Int>
)

fun main() {
    val tests = listOf(
        TestCase(
            input = intArrayOf(1, 2, 3, 4),
            expected = listOf(1, 4, 2, 3)
        ),
        TestCase(
            input = intArrayOf(1, 2, 3, 4, 5),
            expected = listOf(1, 5, 2, 4, 3)
        ),
        TestCase(
            input = intArrayOf(1, 2),
            expected = listOf(1, 2)
        ),
        TestCase(
            input = intArrayOf(7),
            expected = listOf(7)
        ),
        TestCase(
            input = intArrayOf(),
            expected = emptyList()
        ),
        TestCase(
            input = intArrayOf(10, 20, 30, 40, 50, 60),
            expected = listOf(10, 60, 20, 50, 30, 40)
        ),
        TestCase(
            input = intArrayOf(1, 1, 2, 2, 3),
            expected = listOf(1, 3, 1, 2, 2)
        )
    )

    tests.forEachIndexed { index, test ->
        val head = buildList(test.input)
        val actual = toList(solve(head))
        val passed = if (actual == test.expected)
            "Test ${index + 1}: PASS ✅"
        else
            "Test ${index + 1}: FAIL ❌"

        println("$passed | expected=${test.expected}, actual=$actual")
    }
}
