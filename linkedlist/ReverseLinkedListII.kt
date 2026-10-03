/*
Problem: Reverse Linked List II

Given the head of a singly linked list and two integers `left` and `right`,
reverse the nodes of the list from position `left` to position `right`,
and return the modified list.

Positions are 1-indexed.

Example:

Input:
head = [1, 2, 3, 4, 5]
left = 2
right = 4

Output:
[1, 4, 3, 2, 5]

Constraints:
- 1 <= number of nodes <= 500
- -500 <= Node.val <= 500
- 1 <= left <= right <= number of nodes
*/

class ListNode(
    val value: Int,
    var next: ListNode? = null
)

fun solve(head: ListNode?, left: Int, right: Int): ListNode? {
    if (left > right) return solve(head, right, left)
    if (head == null || left == right) return head
    
    var current: ListNode? = head
    var prev: ListNode? = null
    var start: ListNode? = null
    var first: ListNode? = null

    for (index in 1..right) {
        if (index <= left) {
            start = prev
            first = current
            prev = current
            current = current?.next
        } else {
            val next = current?.next
            current?.next = prev
            prev = current
            current = next
        }
    }
    start?.next = prev
    first?.next = current

    if (start == null)
        return prev
    else
        return head
}

data class TestCase(
    val values: IntArray,
    val left: Int,
    val right: Int,
    val expected: IntArray
)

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

    val tests = listOf(

        // ------------------------------------------------------------
        // Test 1
        //
        // [1, 2, 3, 4, 5]
        //      ^----^
        //
        // Reverse positions 2 through 4.
        //
        // expected = [1, 4, 3, 2, 5]
        // ------------------------------------------------------------
        TestCase(
            values = intArrayOf(1, 2, 3, 4, 5),
            left = 2,
            right = 4,
            expected = intArrayOf(1, 4, 3, 2, 5)
        ),

        // ------------------------------------------------------------
        // Test 2
        //
        // Reverse the entire list.
        //
        // expected = [5, 4, 3, 2, 1]
        // ------------------------------------------------------------
        TestCase(
            values = intArrayOf(1, 2, 3, 4, 5),
            left = 1,
            right = 5,
            expected = intArrayOf(5, 4, 3, 2, 1)
        ),

        // ------------------------------------------------------------
        // Test 3
        //
        // left == right, so nothing changes.
        //
        // expected = [1, 2, 3]
        // ------------------------------------------------------------
        TestCase(
            values = intArrayOf(1, 2, 3),
            left = 2,
            right = 2,
            expected = intArrayOf(1, 2, 3)
        ),

        // ------------------------------------------------------------
        // Test 4
        //
        // Reverse from the head.
        //
        // expected = [3, 2, 1, 4, 5]
        // ------------------------------------------------------------
        TestCase(
            values = intArrayOf(1, 2, 3, 4, 5),
            left = 1,
            right = 3,
            expected = intArrayOf(3, 2, 1, 4, 5)
        ),

        // ------------------------------------------------------------
        // Test 5
        //
        // Reverse through the tail.
        //
        // expected = [1, 2, 5, 4, 3]
        // ------------------------------------------------------------
        TestCase(
            values = intArrayOf(1, 2, 3, 4, 5),
            left = 3,
            right = 5,
            expected = intArrayOf(1, 2, 5, 4, 3)
        ),

        // ------------------------------------------------------------
        // Test 6
        //
        // Two-node list.
        //
        // expected = [20, 10]
        // ------------------------------------------------------------
        TestCase(
            values = intArrayOf(10, 20),
            left = 1,
            right = 2,
            expected = intArrayOf(20, 10)
        ),

        // ------------------------------------------------------------
        // Test 7
        //
        // Single-node list.
        //
        // expected = [7]
        // ------------------------------------------------------------
        TestCase(
            values = intArrayOf(7),
            left = 1,
            right = 1,
            expected = intArrayOf(7)
        ),

        // ------------------------------------------------------------
        // Test 8
        //
        // Reverse a small middle section.
        //
        // expected = [1, 2, 4, 3, 5, 6]
        // ------------------------------------------------------------
        TestCase(
            values = intArrayOf(1, 2, 3, 4, 5, 6),
            left = 3,
            right = 4,
            expected = intArrayOf(1, 2, 4, 3, 5, 6)
        ),

        // ------------------------------------------------------------
        // Test 9
        //
        // Reverse a large middle section.
        //
        // expected = [1, 2, 11, 10, 9, 8, 7, 6, 5, 4, 3, 12, 13, 14]
        // ------------------------------------------------------------
        TestCase(
            values = intArrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14),
            left = 3,
            right = 11,
            expected = intArrayOf(1, 2, 11, 10, 9, 8, 7, 6, 5, 4, 3, 12, 13, 14)
        )
    )

    tests.forEachIndexed { index, test ->

        val head = buildList(test.values)
        val result = solve(head, test.left, test.right)
        val actual = toIntArray(result)

        val passed = actual.contentEquals(test.expected)

        println(
            "Test ${index + 1}: " +
                if (passed) {
                    "PASS"
                } else {
                    "FAIL | expected=${test.expected.contentToString()} " +
                        "actual=${actual.contentToString()}"
                }
        )
    }
}