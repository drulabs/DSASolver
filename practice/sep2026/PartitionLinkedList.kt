/*
Problem: Partition List

Given the head of a singly linked list and an integer x, rearrange the list
so that all nodes with values less than x come before nodes with values
greater than or equal to x.

The relative order of nodes in each partition must remain unchanged.

Return the head of the rearranged list.

Examples:
head = [1,4,3,2,5,2], x = 3 -> [1,2,2,4,3,5]
head = [2,1], x = 2 -> [1,2]

Constraints:
- 0 <= number of nodes <= 200
- -100 <= node value <= 100
- -200 <= x <= 200
*/

class ListNode(var `val`: Int) {
    var next: ListNode? = null
}

fun solve(head: ListNode?, x: Int): ListNode? {
    TODO("Implement")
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

fun toList(head: ListNode?): List<Int> {
    val result = mutableListOf<Int>()
    var current = head

    while (current != null) {
        result.add(current.`val`)
        current = current.next
    }

    return result
}

fun main() {
    fun test(
        values: IntArray,
        x: Int,
        expected: List<Int>
    ) {
        val head = buildList(values)
        val actual = toList(solve(head, x))
        val pass = actual == expected

        println(
            "head=${values.contentToString()}, x=$x | " +
                "expected=$expected | actual=$actual | " +
                if (pass) "PASS ✅" else "FAIL ❌"
        )
    }

   test(
        values = intArrayOf(1, 4, 3, 2, 5, 2),
        x = 3,
        expected = listOf(1, 2, 2, 4, 3, 5)
    )

    test(
        values = intArrayOf(2, 1),
        x = 2,
        expected = listOf(1, 2)
    )

    test(
        values = intArrayOf(1, 2, 3),
        x = 5,
        expected = listOf(1, 2, 3)
    )

    test(
        values = intArrayOf(5, 6, 7),
        x = 3,
        expected = listOf(5, 6, 7)
    )

    test(
        values = intArrayOf(3, 1, 3, 2, 3, 0),
        x = 3,
        expected = listOf(1, 2, 0, 3, 3, 3)
    )

    test(
        values = intArrayOf(2, 2, 1, 2, 0, 2),
        x = 2,
        expected = listOf(1, 0, 2, 2, 2, 2)
    )

    test(
        values = intArrayOf(1),
        x = 1,
        expected = listOf(1)
    )

    test(
        values = intArrayOf(),
        x = 10,
        expected = emptyList()
    )
} 