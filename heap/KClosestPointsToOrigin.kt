/*
LeetCode 973 — K Closest Points to Origin

Given an array of points where points[i] = [xi, yi] and an integer k,
return the k points closest to the origin (0, 0).

The distance between (x, y) and the origin is:
sqrt(x² + y²)

You may return the answer in any order.
The answer is guaranteed to be unique except for ordering.

Input:
- points: Array<IntArray>, where each element contains [x, y]
- k: number of closest points to return

Output:
- Array<IntArray> containing exactly k points

Constraints:
- 1 <= k <= points.size <= 10_000
- -10_000 <= xi, yi <= 10_000
*/
import kotlin.math.sqrt
import java.util.PriorityQueue

fun solve(points: Array<IntArray>, k: Int): Array<IntArray> {
    val pq = PriorityQueue<Pair<Double, IntArray>>( compareByDescending { it.first } )

    for (i in 0 until k) {
        val (x, y) = points[i]
        val distance = sqrt((x*x + y*y).toDouble())
        pq.offer(distance to intArrayOf(x, y))
    }

    for (i in k until points.size) {
        val (x, y) = points[i]
        val distance = sqrt((x*x + y*y).toDouble())
        if (pq.peek().first > distance) {
            pq.poll()
            pq.offer(distance to intArrayOf(x, y))
        }
    }

    return pq.map { it.second }.toTypedArray()
}

fun check(
    name: String,
    points: Array<IntArray>,
    k: Int,
    expected: Array<IntArray>
) {
    fun normalized(arr: Array<IntArray>): List<String> =
        arr.map { "${it[0]},${it[1]}" }.sorted()

    val actual = solve(points, k)

    if (normalized(actual) == normalized(expected)) {
        println("$name: PASS ✅")
    } else {
        println("$name: FAIL ❌")
        println("  k        = $k")
        println("  expected = ${normalized(expected)}")
        println("  actual   = ${normalized(actual)}")
    }
}

fun main() {
    check(
        name = "Basic",
        points = arrayOf(
            intArrayOf(1, 3),
            intArrayOf(-2, 2)
        ),
        k = 1,
        expected = arrayOf(
            intArrayOf(-2, 2)
        )
    )

    check(
        name = "Multiple closest",
        points = arrayOf(
            intArrayOf(3, 3),
            intArrayOf(5, -1),
            intArrayOf(-2, 4)
        ),
        k = 2,
        expected = arrayOf(
            intArrayOf(3, 3),
            intArrayOf(-2, 4)
        )
    )

    check(
        name = "K equals size",
        points = arrayOf(
            intArrayOf(2, 1),
            intArrayOf(-1, -1),
            intArrayOf(4, 3)
        ),
        k = 3,
        expected = arrayOf(
            intArrayOf(2, 1),
            intArrayOf(-1, -1),
            intArrayOf(4, 3)
        )
    )

    check(
        name = "Origin included",
        points = arrayOf(
            intArrayOf(5, 5),
            intArrayOf(0, 0),
            intArrayOf(1, 1),
            intArrayOf(-3, 2)
        ),
        k = 2,
        expected = arrayOf(
            intArrayOf(0, 0),
            intArrayOf(1, 1)
        )
    )

    check(
        name = "Negative coordinates",
        points = arrayOf(
            intArrayOf(-8, -2),
            intArrayOf(-2, -2),
            intArrayOf(-1, -4),
            intArrayOf(6, 1),
            intArrayOf(2, -1)
        ),
        k = 3,
        expected = arrayOf(
            intArrayOf(-2, -2),
            intArrayOf(-1, -4),
            intArrayOf(2, -1)
        )
    )
}