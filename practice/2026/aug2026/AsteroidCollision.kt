/*
Problem: Asteroid Collision

You are given an integer array `asteroids` representing asteroids moving in a
straight line.

For each asteroid:
- Its absolute value represents its size.
- A positive value means it is moving to the right.
- A negative value means it is moving to the left.

All asteroids move at the same speed.

When two asteroids moving toward each other collide:
- The smaller asteroid is destroyed.
- If both have the same size, both are destroyed.
- Asteroids moving in the same direction never collide.

Return the state of the asteroids after all collisions have finished.

Examples:

Input:
[5, 10, -5]

Output:
[5, 10]

Explanation:
10 and -5 collide. The asteroid with size 10 survives.


Input:
[8, -8]

Output:
[]

Both asteroids have the same size, so both are destroyed.


Constraints:
- 2 <= asteroids.size <= 10^4
- -1000 <= asteroids[i] <= 1000
- asteroids[i] != 0
*/

import kotlin.math.abs

fun solve(asteroids: IntArray): IntArray {
    val stack = ArrayDeque<Int>()

    for (asteroid in asteroids) {
        if (stack.isEmpty() || stack.last() < 0 || asteroid > 0) {
            stack.addLast(asteroid)
        } else {
            var remaining = 0
            while (stack.isNotEmpty() && stack.last() > 0) {
                val last = stack.removeLast()
                remaining = asteroid + last
                if (remaining == 0) 
                    break
                else if (remaining > 0) {
                    remaining = 0
                    stack.addLast(last)
                    break
                }
            }
            if (remaining != 0)
                stack.addLast(asteroid)
        }
    }
    return stack.toIntArray()
}

data class TestCase(
    val asteroids: IntArray,
    val expected: IntArray
)

fun main() {

    val tests = listOf(

        // ------------------------------------------------------------
        // Test 1
        //
        // 10 destroys -5.
        //
        // expected = [5, 10]
        // ------------------------------------------------------------
        TestCase(
            asteroids = intArrayOf(5, 10, -5),
            expected = intArrayOf(5, 10)
        ),

        // ------------------------------------------------------------
        // Test 2
        //
        // Equal-sized asteroids destroy each other.
        //
        // expected = []
        // ------------------------------------------------------------
        TestCase(
            asteroids = intArrayOf(8, -8),
            expected = intArrayOf()
        ),

        // ------------------------------------------------------------
        // Test 3
        //
        // 10 destroys 2.
        // -5 never collides with 10 because they move away
        // from each other afterward.
        //
        // expected = [10]
        // ------------------------------------------------------------
        TestCase(
            asteroids = intArrayOf(10, 2, -5),
            expected = intArrayOf(10)
        ),

        // ------------------------------------------------------------
        // Test 4
        //
        // All asteroids move in the same direction.
        //
        // expected = [1, 2, 3, 4]
        // ------------------------------------------------------------
        TestCase(
            asteroids = intArrayOf(1, 2, 3, 4),
            expected = intArrayOf(1, 2, 3, 4)
        ),

        // ------------------------------------------------------------
        // Test 5
        //
        // These asteroids are moving away from each other,
        // so no collision occurs.
        //
        // expected = [-5, -10, 15]
        // ------------------------------------------------------------
        TestCase(
            asteroids = intArrayOf(-5, -10, 15),
            expected = intArrayOf(-5, -10, 15)
        ),

        // ------------------------------------------------------------
        // Test 6
        //
        // The incoming -10 destroys 1, then 2, then 3.
        //
        // expected = [-10]
        // ------------------------------------------------------------
        TestCase(
            asteroids = intArrayOf(1, 2, 3, -10),
            expected = intArrayOf(-10)
        ),

        // ------------------------------------------------------------
        // Test 7
        //
        // -5 destroys 2.
        // Then 5 and -5 destroy each other.
        //
        // expected = []
        // ------------------------------------------------------------
        TestCase(
            asteroids = intArrayOf(5, 2, -5),
            expected = intArrayOf()
        ),

        // ------------------------------------------------------------
        // Test 8
        //
        // Several collisions happen before the surviving -20
        // can continue moving left.
        //
        // expected = [-20]
        // ------------------------------------------------------------
        TestCase(
            asteroids = intArrayOf(4, 7, 12, -3, -8, -20),
            expected = intArrayOf(-20)
        ),
        TestCase(
            asteroids = intArrayOf(-10, 2, -5),
            expected = intArrayOf(-10, -5)
        ),
        TestCase(
            asteroids = intArrayOf(4, 5, -5),
            expected = intArrayOf(4)
        ),
        TestCase(
            asteroids = intArrayOf(-4, 5, -5),
            expected = intArrayOf(-4)
        )
    )

    tests.forEachIndexed { index, test ->

        val actual = solve(test.asteroids)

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
