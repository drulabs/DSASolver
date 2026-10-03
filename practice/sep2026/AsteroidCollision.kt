/*
Dated: Sept-18, 2026

LeetCode 735 — Asteroid Collision

You are given an array asteroids representing asteroids moving in a row.

For each asteroid:
- The absolute value represents its size.
- A positive value moves to the right.
- A negative value moves to the left.
- All asteroids move at the same speed.

When two asteroids collide:
- The smaller asteroid explodes.
- If both have the same size, both explode.
- Asteroids moving in the same direction never collide.

Return the state of the asteroids after all collisions.

Input:
- asteroids: IntArray

Output:
- IntArray containing the surviving asteroids in their original order.

Constraints:
- 2 <= asteroids.size <= 10_000
- -1000 <= asteroids[i] <= 1000
- asteroids[i] != 0
*/

fun solve(asteroids: IntArray): IntArray {
    val result = ArrayDeque<Int>()
    
    for (asteroid in asteroids) {
        if (result.isEmpty() || result.last() < 0) {
            result.addLast(asteroid)
        } else {
            if (asteroid > 0) {
                result.addLast(asteroid)
            } else {
                var left = Int.MAX_VALUE
                while(result.isNotEmpty()) {
                    left = result.last() + asteroid
                    when {
                        left > 0 -> break
                        left < 0 -> result.removeLast()
                        else -> {
                            result.removeLast()
                            break
                        }
                    }
                }
                if (left < 0) result.addLast(asteroid)
            }
        }
    }
    return result.toIntArray()
}

fun check(
    name: String,
    asteroids: IntArray,
    expected: IntArray
) {
    val actual = solve(asteroids)

    if (actual.contentEquals(expected)) {
        println("$name: PASS ✅")
    } else {
        println("$name: FAIL ❌")
    }
    println("--------------------------------------------")
    println("input    = ${asteroids.contentToString()}")
    println("expected = ${expected.contentToString()}")
    println("actual   = ${actual.contentToString()}")
    println("--------------------------------------------")
}

fun main() {

    check(
        name = "Smaller asteroid destroyed",
        asteroids = intArrayOf(5, 10, -5),
        expected = intArrayOf(5, 10)
    )

    check(
        name = "Equal size collision",
        asteroids = intArrayOf(8, -8),
        expected = intArrayOf()
    )

    check(
        name = "No collision",
        asteroids = intArrayOf(-2, -1, 1, 2),
        expected = intArrayOf(-2, -1, 1, 2)
    )

    check(
        name = "One asteroid destroys multiple",
        asteroids = intArrayOf(10, 2, -5),
        expected = intArrayOf(10)
    )

    check(
        name = "Chain collision",
        asteroids = intArrayOf(3, 5, -6, 2),
        expected = intArrayOf(-6, 2)
    )

    check(
        name = "Survives after multiple collisions",
        asteroids = intArrayOf(4, 7, 3, -5),
        expected = intArrayOf(4, 7)
    )

    check(
        name = "Opposite directions moving apart",
        asteroids = intArrayOf(-5, 5, -3, 2),
        expected = intArrayOf(-5, 5, 2)
    )
}