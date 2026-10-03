/*
Problem: Rotate List

Given the head of a singly linked list and an integer k, rotate the list to the right by k places.

A right rotation moves the last node to the front.

Input:
- head: ListNode? representing the head of the linked list
- k: non-negative Int

Output:
- ListNode? representing the new head after rotating the list right by k positions

Constraints:
- 0 <= number of nodes <= 500
- 0 <= k <= 2_000_000_000
- Node values may be any Int
*/

class ListNode(var value: Int) {
    var next: ListNode? = null
}

fun solve(head: ListNode?, k: Int): ListNode? {
    if (k == 0 || head == null || head.next == null) return head
    var current = head
    var prev: ListNode? = null
    var size = 0
    while (current != null) {
        prev = current
        current = current.next
        size++
    }
    val rotateCount = k % size

    if (rotateCount == 0) return head
    prev?.next = head
    current = head
    repeat(size - rotateCount) {
        prev = current
        current = current?.next
    }

    prev?.next = null
    return current
}

fun buildList(values: IntArray): ListNode? {
    if (values.isEmpty()) return null

    val head = ListNode(values[0])
    var current = head

    for (i in 1 until values.size) {
        current.next = ListNode(values[i])
        current = current.next!!
    }

    return head
}

fun toIntArray(head: ListNode?): IntArray {
    val result = mutableListOf<Int>()
    var current = head

    while (current != null) {
        result.add(current.value)
        current = current.next
    }

    return result.toIntArray()
}

fun main() {
    fun test(values: IntArray, k: Int, expected: IntArray) {
        val actual = toIntArray(solve(buildList(values), k))
        val pass = if (expected.contentEquals(actual)) "PASS ✅" else "FAIL ❌"

        println(
            "input=${values.contentToString()} | " +
                "k=$k | " +
                "expected=${expected.contentToString()} | " +
                "actual=${actual.contentToString()} | $pass"
        )
    }

    test(
        intArrayOf(1, 2, 3, 4, 5),
        2,
        intArrayOf(4, 5, 1, 2, 3)
    )

    test(
        intArrayOf(0, 1, 2),
        4,
        intArrayOf(2, 0, 1)
    )

    test(
        intArrayOf(1, 2, 3),
        0,
        intArrayOf(1, 2, 3)
    )

    test(
        intArrayOf(1),
        100,
        intArrayOf(1)
    )

    test(
        intArrayOf(),
        5,
        intArrayOf()
    )

    test(
        intArrayOf(1, 2, 3, 4),
        4,
        intArrayOf(1, 2, 3, 4)
    )

    test(
        intArrayOf(1, 2, 3, 4),
        5,
        intArrayOf(4, 1, 2, 3)
    )

    test(
        intArrayOf(10, 20),
        2_000_000_001,
        intArrayOf(20, 10)
    )
}