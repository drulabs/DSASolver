
/*
 * Dated: Oct-31, 2026
 *
 * Problem: Rotate List (LC 61)
 * Difficulty: Medium
 *
 * Given the head of a singly linked list, rotate the
 * list to the right by k places.
 *
 * A right rotation moves the last node to the front.
 * The relative order of the other nodes is preserved.
 *
 * Return the head of the rotated list.
 *
 * Examples:
 *
 * 1. head = [1, 2, 3, 4, 5], k = 2
 *    Output: [4, 5, 1, 2, 3]
 *    Explanation: After one rotation, the list becomes
 *    [5, 1, 2, 3, 4]. After two, [4, 5, 1, 2, 3].
 *
 * 2. head = [0, 1, 2], k = 4
 *    Output: [2, 0, 1]
 *    Explanation: Three rotations restore the original
 *    order. The fourth produces [2, 0, 1].
 *
 * 3. head = [1, 2, 3], k = 0
 *    Output: [1, 2, 3]
 *    Explanation: No rotation is performed.
 *
 * Constraints:
 * - 0 <= number of nodes <= 500
 * - -100 <= node.value <= 100
 * - 0 <= k <= 2_000_000_000
 * - Each test contains at most 20 nodes.
 */

class ListNode(
    val value: Int,
    var next: ListNode? = null
)

fun rotateRight(head: ListNode?, k: Int): ListNode? {
    if (head?.next == null || k == 0) return head
    
    var size = 0
    var current: ListNode? = head
    var prev: ListNode? = null
    var counter = 0

    while(current != null) { 
        current = current.next
        size++
    }
    val rotate = k % size

    if (rotate == 0) return head

    current = head

    while (current?.next != null) {
        counter++
        if (counter == rotate) 
            prev = head
        else if (counter > rotate)
            prev = prev?.next
        current = current.next
    }

    current?.next = head
    val newHead = prev?.next
    prev?.next = null
    return newHead    
}

fun main() {
    fun buildList(values: List<Int>): ListNode? {
        val dummy = ListNode(0)
        var tail = dummy

        for (value in values) {
            tail.next = ListNode(value)
            tail = tail.next!!
        }

        return dummy.next
    }

    fun toValues(head: ListNode?): List<Int> {
        val result = mutableListOf<Int>()
        var current = head

        while (current != null) {
            check(result.size < 20) {
                "Output exceeds 20 nodes or contains a cycle"
            }
            result.add(current.value)
            current = current.next
        }

        return result
    }

    data class TestCase(
        val name: String,
        val values: List<Int>,
        val k: Int,
        val expected: List<Int>
    )

    val tests = listOf(
        TestCase(
            "Standard rotation",
            listOf(1, 2, 3, 4, 5),
            2,
            listOf(4, 5, 1, 2, 3)
        ),
        TestCase(
            "Rotations exceed list length",
            listOf(0, 1, 2),
            4,
            listOf(2, 0, 1)
        ),
        TestCase(
            "Zero rotations",
            listOf(1, 2, 3),
            0,
            listOf(1, 2, 3)
        ),
        TestCase(
            "Empty list",
            emptyList(),
            5,
            emptyList()
        ),
        TestCase(
            "Single node with many rotations",
            listOf(7),
            99,
            listOf(7)
        ),
        TestCase(
            "Two nodes, one rotation",
            listOf(1, 2),
            1,
            listOf(2, 1)
        ),
        TestCase(
            "Full rotation",
            listOf(1, 2, 3, 4, 5),
            5,
            listOf(1, 2, 3, 4, 5)
        ),
        TestCase(
            "Multiple full rotations",
            listOf(1, 2, 3, 4, 5),
            10,
            listOf(1, 2, 3, 4, 5)
        ),
        TestCase(
            "Partial rotation of even length",
            listOf(1, 2, 3, 4, 5, 6),
            8,
            listOf(5, 6, 1, 2, 3, 4)
        ),
        TestCase(
            "Rotation by length minus one",
            listOf(10, 20, 30, 40),
            3,
            listOf(20, 30, 40, 10)
        ),
        TestCase(
            "Duplicate values",
            listOf(1, 1, 2, 2, 3),
            2,
            listOf(2, 3, 1, 1, 2)
        ),
        TestCase(
            "Negative values",
            listOf(-3, -2, -1, 0),
            1,
            listOf(0, -3, -2, -1)
        ),
        TestCase(
            "Very large rotation count",
            listOf(1, 2, 3),
            1_000_000_000,
            listOf(3, 1, 2)
        ),
        TestCase(
            "Two nodes, odd rotation count",
            listOf(5, 9),
            101,
            listOf(9, 5)
        )
    )

    tests.forEachIndexed { index, test ->
        val result = runCatching {
            val head = buildList(test.values)
            toValues(rotateRight(head, test.k))
        }

        val actual = result.getOrNull()
        val passed = result.isSuccess &&
            actual == test.expected

        println(
            "Test ${index + 1}: " +
                if (passed) "PASS ✅" else "FAIL ❌"
        )
        println("Case: ${test.name}")
        println("Input: ${test.values}, k=${test.k}")
        println("Expected: ${test.expected}")
        println(
            "Actual: " + if (result.isSuccess) {
                "$actual"
            } else {
                "ERROR: ${result.exceptionOrNull()?.message}"
            }
        )
        println()
    }
}

