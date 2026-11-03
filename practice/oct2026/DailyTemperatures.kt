
/*
 * Dated: Oct-30, 2026
 *
 * Problem: Daily Temperatures (LC 739)
 * Difficulty: Medium
 *
 * Given an array temperatures representing daily temperatures,
 * return an array answer where answer[i] is the number of days
 * you must wait after day i to get a strictly warmer temperature.
 *
 * If there is no future day with a warmer temperature,
 * answer[i] must be 0.
 *
 * Examples:
 *
 * 1. temperatures = [73, 74, 75, 71, 69, 72, 76, 73]
 *    Output: [1, 1, 4, 2, 1, 1, 0, 0]
 *    Explanation: Day 0 waits 1 day for 74.
 *    Day 2 waits 4 days for 76.
 *    Day 6 and day 7 have no warmer future day.
 *
 * 2. temperatures = [30, 40, 50, 60]
 *    Output: [1, 1, 1, 0]
 *    Explanation: Each day except the last has a warmer
 *    temperature immediately the next day.
 *
 * 3. temperatures = [70, 70, 71]
 *    Output: [2, 1, 0]
 *    Explanation: Equal temperatures do not count as warmer.
 *    The first day must wait 2 days to reach 71.
 *
 * Constraints:
 * - 1 <= temperatures.size <= 100000
 * - 30 <= temperatures[i] <= 100
 * - Each test contains at most 20 elements.
 */

fun dailyTemperatures(temperatures: IntArray): IntArray {
    val result = IntArray(temperatures.size)
    val stack = ArrayDeque<Int>()

    for (i in temperatures.lastIndex downTo 0) {
        val temp = temperatures[i]
        while(stack.isNotEmpty() && temperatures[stack.last()] <= temp) {
            stack.removeLast()
        }
        result[i] = if (stack.isEmpty()) 0 else (stack.last() - i)
        stack.addLast(i)
    }

    return result
}

fun main() {
    data class TestCase(
        val name: String,
        val temperatures: IntArray,
        val expected: IntArray
    )

    val tests = listOf(
        TestCase(
            "Standard example",
            intArrayOf(73, 74, 75, 71, 69, 72, 76, 73),
            intArrayOf(1, 1, 4, 2, 1, 1, 0, 0)
        ),
        TestCase(
            "Strictly increasing",
            intArrayOf(30, 40, 50, 60),
            intArrayOf(1, 1, 1, 0)
        ),
        TestCase(
            "Strictly decreasing",
            intArrayOf(80, 70, 60, 50),
            intArrayOf(0, 0, 0, 0)
        ),
        TestCase(
            "Equal temperatures followed by warmer day",
            intArrayOf(70, 70, 71),
            intArrayOf(2, 1, 0)
        ),
        TestCase(
            "All temperatures equal",
            intArrayOf(65, 65, 65, 65),
            intArrayOf(0, 0, 0, 0)
        ),
        TestCase(
            "Single day",
            intArrayOf(90),
            intArrayOf(0)
        ),
        TestCase(
            "Warmer day after a valley",
            intArrayOf(75, 71, 69, 72, 76),
            intArrayOf(4, 2, 1, 1, 0)
        ),
        TestCase(
            "Repeated peaks",
            intArrayOf(70, 71, 70, 71, 72),
            intArrayOf(1, 3, 1, 1, 0)
        ),
        TestCase(
            "Equal maximum at both ends",
            intArrayOf(90, 80, 80, 90),
            intArrayOf(0, 2, 1, 0)
        ),
        TestCase(
            "Multiple waiting periods",
            intArrayOf(60, 61, 59, 60, 62),
            intArrayOf(1, 3, 1, 1, 0)
        ),
        TestCase(
            "Maximum allowed temperature",
            intArrayOf(100, 99, 100),
            intArrayOf(0, 1, 0)
        ),
        TestCase(
            "Warmer day only at the end",
            intArrayOf(60, 59, 58, 57, 61),
            intArrayOf(4, 3, 2, 1, 0)
        )
    )

    tests.forEachIndexed { index, test ->
        val result = runCatching {
            dailyTemperatures(test.temperatures.copyOf())
        }

        val actual = result.getOrNull()
        val passed = result.isSuccess &&
            actual != null &&
            actual.contentEquals(test.expected)

        println(
            "Test ${index + 1}: " +
                if (passed) "PASS ✅" else "FAIL ❌"
        )
        println("Case: ${test.name}")
        println("Input: ${test.temperatures.contentToString()}")
        println("Expected: ${test.expected.contentToString()}")
        println(
            "Actual: " + if (result.isSuccess) {
                actual?.contentToString()
            } else {
                "ERROR: ${result.exceptionOrNull()?.message}"
            }
        )
        println()
    }
}
