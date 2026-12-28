/*
 * Dated: Dec-25, 2026
 *
 * Problem: Palindrome Linked List (LC 234)
 * Difficulty: Easy
 *
 * Given the head of a singly linked list, return true if its values
 * read the same forwards and backwards. Otherwise, return false.
 *
 * You may modify the list while checking it. You do not need to
 * restore it afterwards.
 *
 * Examples:
 *
 * 1. head = [1, 2, 2, 1]
 *    Output: true
 *    Explanation: The values read 1, 2, 2, 1 in both directions.
 *
 * 2. head = [1, 2]
 *    Output: false
 *    Explanation: Reversed, the values read 2, 1.
 *
 * 3. head = [1, 2, 3, 2, 1]
 *    Output: true
 *    Explanation: The length is odd, so the middle 3 pairs with itself.
 *
 * Constraints:
 * - 1 <= number of nodes <= 100000
 * - 0 <= Node.value <= 9
 * - Each test list contains at most 20 elements.
 *
 * Target: O(n) time and O(1) extra space. Do not copy the values into
 * another collection, and do not use recursion.
 */

class ListNode(
    val value: Int,
    var next: ListNode? = null
)

fun buildList(values: List<Int>): ListNode? {
    val dummy = ListNode(0)
    var current = dummy

    for (value in values) {
        val node = ListNode(value)
        current.next = node
        current = node
    }

    return dummy.next
}

fun isPalindrome(head: ListNode?): Boolean {
    if (head == null || head.next == null) return true

    var slow = head
    var fast = head
    var prev: ListNode? = null

    while (fast != null) {
        prev = slow
        slow = slow?.next
        fast = fast.next?.next
    }

    prev?.next = null
    fast = revert(slow)
    slow = head

    while (slow != null && fast != null) {
        if (slow.value != fast.value)
            return false
        slow = slow.next
        fast = fast.next
    }
    return true
}

fun revert(node: ListNode?): ListNode? {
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

fun main() {
    fun test(
        name: String,
        values: List<Int>,
        expected: Boolean
    ) {
        val actual = isPalindrome(buildList(values))
        val passed = actual == expected

        println("${if (passed) "PASS ✅" else "FAIL ❌"}: $name")
        println("Expected: $expected")
        println("Actual:   $actual")
        println()
    }

    // Standard test cases
    test("Even-length palindrome", listOf(1, 2, 2, 1), true)
    test("Odd-length palindrome", listOf(1, 2, 3, 2, 1), true)
    test("Not a palindrome", listOf(1, 2, 3, 4), false)

    // Additional test cases
    test("Mismatch next to the middle", listOf(1, 2, 3, 4, 2, 1), false)
    test("Mismatch only at the ends", listOf(1, 5, 6, 5, 2), false)
    test("Repeating pattern, not a palindrome", listOf(1, 2, 1, 2), false)

    // Edge cases
    test("All values equal", listOf(7, 7, 7, 7, 7), true)
    test("Zeros at both ends", listOf(0, 1, 0), true)

    // Boundary cases
    test("Single node", listOf(9), true)
    test("Two equal nodes", listOf(4, 4), true)
    test("Two different nodes", listOf(1, 2), false)
}
