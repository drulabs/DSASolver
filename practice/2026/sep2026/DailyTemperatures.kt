/*
Problem: Daily Temperatures

Given an array temperatures where temperatures[i] is the temperature on day i,
return an IntArray answer such that answer[i] is the number of days you have to wait
after day i to get a warmer temperature.

If there is no future day with a warmer temperature, answer[i] should be 0.

Input:
- temperatures: IntArray

Output:
- IntArray where result[i] is the number of days until a warmer temperature.

Constraints:
- 1 <= temperatures.size <= 100_000
- 30 <= temperatures[i] <= 100
*/

fun solve(temperatures: IntArray): IntArray {
    val stack = ArrayDeque<Int>()
    val result = IntArray(temperatures.size) { 0 }

    for (i in temperatures.lastIndex downTo 0) {
        val temperature = temperatures[i]
        while (stack.isNotEmpty() && temperatures[stack.last()] <= temperature) {
            stack.removeLast()
        }
        
        result[i] = if (stack.isNotEmpty()) stack.last() - i else 0
        stack.addLast(i)
    }

    return result
}

fun main() {
    fun test(temperatures: IntArray, expected: IntArray) {
        val actual = solve(temperatures)
        val pass = if (expected.contentEquals(actual)) "PASS ✅" else "FAIL ❌"

        println(
            "temperatures=${temperatures.contentToString()} | " +
                "expected=${expected.contentToString()} | " +
                "actual=${actual.contentToString()} | $pass"
        )
    }

    test(
        intArrayOf(73, 74, 75, 71, 69, 72, 76, 73),
        intArrayOf(1, 1, 4, 2, 1, 1, 0, 0)
    )

    test(
        intArrayOf(30, 40, 50, 60),
        intArrayOf(1, 1, 1, 0)
    )

    test(
        intArrayOf(60, 50, 40, 30),
        intArrayOf(0, 0, 0, 0)
    )

    test(
        intArrayOf(30),
        intArrayOf(0)
    )

    test(
        intArrayOf(70, 70, 70, 71),
        intArrayOf(3, 2, 1, 0)
    )

    test(
        intArrayOf(75, 71, 69, 72, 76),
        intArrayOf(4, 2, 1, 1, 0)
    )

    test(
        intArrayOf(80, 70, 80, 70, 90),
        intArrayOf(4, 1, 2, 1, 0)
    )
}