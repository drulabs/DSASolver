/*
Dated: Oct-08, 2026

Title: Validate Stack Sequences

You are given two integer arrays, pushed and popped, each containing
the same set of distinct integers.

The array pushed represents the order in which values are pushed
onto an initially empty stack.

Determine whether popped could represent a valid order in which
those values are popped from the stack.

You may perform push and pop operations in any valid order, but:
- Values must be pushed in the order specified by pushed.
- Values must be popped in the order specified by popped.
- You cannot pop from an empty stack.
- Every value must eventually be pushed and popped exactly once.

Input:
- pushed: IntArray
- popped: IntArray

Output:
- true if popped is a valid pop sequence.
- false otherwise.

Constraints:
- 1 <= pushed.size <= 1000
- pushed.size == popped.size
- 0 <= pushed[i], popped[i] <= 1000
- All values in pushed are distinct.
- popped is a permutation of pushed.

Example 1:
pushed = [1, 2, 3, 4, 5]
popped = [4, 5, 3, 2, 1]
Output: true

Example 2:
pushed = [1, 2, 3, 4, 5]
popped = [4, 3, 5, 1, 2]
Output: false
*/

fun solve(pushed: IntArray, popped: IntArray): Boolean {
    val size = if (pushed.size == popped.size) pushed.size else throw IllegalArgumentException("are you kidding me?")

    val stack = ArrayDeque<Int>()
    var popIndex = 0
    for (num in pushed) {
        stack.addLast(num)
        while (stack.isNotEmpty() && stack.last() == popped[popIndex]) {
            popIndex++
            stack.removeLast()
        }
    }

    return popIndex == size && stack.isEmpty()
}

fun runTest(
    testNumber: Int,
    pushed: IntArray,
    popped: IntArray,
    expected: Boolean
) {
    try {
        val actual = solve(pushed, popped)

        if (actual == expected) {
            println("Test $testNumber: PASS ✅")
        } else {
            println("Test $testNumber: FAIL ❌")
        }
        println("--------------------------------")
        println("  Pushed:   ${pushed.toList()}")
        println("  Popped:   ${popped.toList()}")
        println("  Expected: $expected")
        println("  Actual:   $actual")
        println("--------------------------------")
    } catch (e: NotImplementedError) {
        println("Test $testNumber: FAIL ❌ — solve() not implemented")
        println("  Pushed:   ${pushed.toList()}")
        println("  Popped:   ${popped.toList()}")
        println("  Expected: $expected")
    }
}

fun main() {

    runTest(
        testNumber = 1,
        pushed = intArrayOf(1, 2, 3, 4, 5),
        popped = intArrayOf(4, 5, 3, 2, 1),
        expected = true
    )

    runTest(
        testNumber = 2,
        pushed = intArrayOf(1, 2, 3, 4, 5),
        popped = intArrayOf(4, 3, 5, 1, 2),
        expected = false
    )

    runTest(
        testNumber = 3,
        pushed = intArrayOf(1),
        popped = intArrayOf(1),
        expected = true
    )

    runTest(
        testNumber = 4,
        pushed = intArrayOf(1, 2, 3),
        popped = intArrayOf(1, 2, 3),
        expected = true
    )

    runTest(
        testNumber = 5,
        pushed = intArrayOf(1, 2, 3),
        popped = intArrayOf(3, 2, 1),
        expected = true
    )

    runTest(
        testNumber = 6,
        pushed = intArrayOf(1, 2, 3),
        popped = intArrayOf(2, 1, 3),
        expected = true
    )

    runTest(
        testNumber = 7,
        pushed = intArrayOf(1, 2, 3),
        popped = intArrayOf(3, 1, 2),
        expected = false
    )

    runTest(
        testNumber = 8,
        pushed = intArrayOf(1, 2, 3, 4),
        popped = intArrayOf(2, 4, 1, 3),
        expected = false
    )

    runTest(
        testNumber = 9,
        pushed = intArrayOf(1, 2, 3, 4, 5, 6),
        popped = intArrayOf(2, 1, 4, 3, 6, 5),
        expected = true
    )

    runTest(
        testNumber = 10,
        pushed = intArrayOf(10, 20, 30, 40, 50),
        popped = intArrayOf(20, 10, 50, 40, 30),
        expected = true
    )

    runTest(
        testNumber = 11,
        pushed = intArrayOf(1, 2, 3, 4, 5),
        popped = intArrayOf(3, 1, 2, 5, 4),
        expected = false
    )
}
