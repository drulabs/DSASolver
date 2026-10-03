/*
Dated: Sept-20, 2026

Kth Largest Element in a Stream

You are given an integer array representing values arriving one at a time
and an integer k.

After each new value arrives, return the kth largest value among all values
seen so far.

If fewer than k values have arrived, return null for that position.

Duplicates count as separate values.

Example:
values = [4, 5, 8, 2, 10, 9], k = 3

Output:
[null, null, 4, 4, 5, 8]

Explanation of output only:
- After 4                 -> fewer than 3 values
- After 4,5               -> fewer than 3 values
- After 4,5,8             -> 3rd largest is 4
- After 4,5,8,2           -> 3rd largest is 4
- After 4,5,8,2,10        -> 3rd largest is 5
- After 4,5,8,2,10,9      -> 3rd largest is 8

Input:
- values: IntArray containing the values in arrival order
- k: which largest value to report

Output:
- List<Int?> of the same size as values
- null when fewer than k values have been seen
- otherwise the kth largest value seen so far

Constraints:
- 1 <= values.size <= 100_000
- 1 <= k <= values.size
- -100_000 <= values[i] <= 100_000
*/
import java.util.PriorityQueue

fun solve(values: IntArray, k: Int): List<Int?> {
    val pq = PriorityQueue<Int>()
    val result = MutableList<Int?>(values.size) { null }
    for (i in 0 until k) {
        pq.offer(values[i])
    }
    result[k-1] = pq.peek()
    for (i in k until values.size) {
        val value = values[i]
        if (value > pq.peek()) {
            pq.poll()
            pq.offer(value)
        }
        result[i] = pq.peek()
    }
    return result
}

fun check(
    name: String,
    values: IntArray,
    k: Int,
    expected: List<Int?>
) {
    val actual = solve(values, k)

    if (actual == expected) {
        println("$name: PASS ✅")
    } else {
        println("$name: FAIL ❌")
    }
    println("--------------------------------------------")
    println("  values   = ${values.contentToString()}")
    println("  k        = $k")
    println("  expected = $expected")
    println("  actual   = $actual")
    println("--------------------------------------------")
}

fun main() {

    check(
        name = "Basic stream",
        values = intArrayOf(4, 5, 8, 2, 10, 9),
        k = 3,
        expected = listOf(null, null, 4, 4, 5, 8)
    )

    check(
        name = "Largest value",
        values = intArrayOf(3, 1, 7, 2, 9),
        k = 1,
        expected = listOf(3, 3, 7, 7, 9)
    )

    check(
        name = "Duplicates",
        values = intArrayOf(5, 5, 5, 7, 7, 3),
        k = 2,
        expected = listOf(null, 5, 5, 5, 7, 7)
    )

    check(
        name = "Descending values",
        values = intArrayOf(9, 8, 7, 6, 5),
        k = 3,
        expected = listOf(null, null, 7, 7, 7)
    )

    check(
        name = "Increasing values",
        values = intArrayOf(1, 2, 3, 4, 5),
        k = 2,
        expected = listOf(null, 1, 2, 3, 4)
    )

    check(
        name = "Negative values",
        values = intArrayOf(-5, -2, -10, -1, -3),
        k = 3,
        expected = listOf(null, null, -10, -5, -3)
    )

    check(
        name = "K equals stream size",
        values = intArrayOf(6, 2, 9, 1),
        k = 4,
        expected = listOf(null, null, null, 1)
    )
}