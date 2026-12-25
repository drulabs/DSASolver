/*
 * Dated: Oct-27, 2026
 *
 * Problem: Fruit Into Baskets (LC 904)
 * Difficulty: Medium
 *
 * You are given an integer array fruits, where fruits[i]
 * represents the type of fruit on the ith tree.
 *
 * You have two baskets, and each basket can hold only
 * one type of fruit, but an unlimited quantity.
 *
 * Starting at any tree, you must collect exactly one fruit
 * from every consecutive tree while moving to the right.
 *
 * You must stop when you encounter a third fruit type
 * that cannot fit into either basket.
 *
 * Return the maximum number of fruits you can collect.
 *
 * Examples:
 *
 * 1. fruits = [1, 2, 1]
 *    Output: 3
 *    Explanation: All three fruits can be collected because
 *    there are only two distinct types.
 *
 * 2. fruits = [0, 1, 2, 2]
 *    Output: 3
 *    Explanation: Collect [1, 2, 2]. Including 0 would
 *    require a third basket.
 *
 * 3. fruits = [1, 2, 3, 2, 2]
 *    Output: 4
 *    Explanation: Collect [2, 3, 2, 2].
 *    The first fruit (1) cannot be included.
 *
 * Constraints:
 * - 1 <= fruits.size <= 100000
 * - 0 <= fruits[i] < fruits.size
 * - Each test contains at most 20 elements.
 */
data class Basket(
    val fruit: Int,
    var counter: Int
)

fun totalFruit(fruits: IntArray): Int {
    val allowed = 2
    val fruitMap = mutableMapOf<Int, Int>()
    var left = 0
    var result = 0

    for (right in fruits.indices) {
        val fruit = fruits[right]
        fruitMap[fruit] = (fruitMap[fruit] ?: 0) + 1

        while (fruitMap.size > allowed) {
            val newCount = (fruitMap[fruits[left]] ?: 0) - 1
            fruitMap[fruits[left]] = newCount
            if (newCount <= 0) {
                fruitMap.remove(fruits[left])
            }
            left++
        }
        result = maxOf(result, right - left + 1)
    }
    return result
}

fun main() {
    data class TestCase(
        val name: String,
        val fruits: IntArray,
        val expected: Int
    )

    val tests = listOf(
        TestCase(
            "Two types, all collected",
            intArrayOf(1, 2, 1),
            3
        ),
        TestCase(
            "Third type at the end",
            intArrayOf(0, 1, 2, 2),
            3
        ),
        TestCase(
            "Best collection starts later",
            intArrayOf(1, 2, 3, 2, 2),
            4
        ),
        TestCase(
            "Multiple fruit type transitions",
            intArrayOf(3, 3, 3, 1, 2, 1, 1, 2, 3, 3, 4),
            5
        ),
        TestCase(
            "Single tree",
            intArrayOf(1),
            1
        ),
        TestCase(
            "All fruits identical",
            intArrayOf(1, 1, 1, 1),
            4
        ),
        TestCase(
            "Every tree has a different type",
            intArrayOf(0, 1, 2, 3),
            2
        ),
        TestCase(
            "Alternating types followed by a third",
            intArrayOf(1, 2, 1, 2, 3, 2, 2),
            4
        ),
        TestCase(
            "Best collection at the end",
            intArrayOf(0, 0, 1, 1, 2, 2, 1, 1),
            6
        ),
        TestCase(
            "Repeated type after interruption",
            intArrayOf(1, 0, 1, 4, 1, 4, 1, 2, 3),
            5
        ),
        TestCase(
            "Two alternating types throughout",
            intArrayOf(0, 1, 0, 1, 0, 1),
            6
        ),
        TestCase(
            "Long middle collection",
            intArrayOf(1, 2, 2, 3, 3, 3, 2, 2, 1),
            7
        )
    )

    tests.forEachIndexed { index, test ->
        val result = runCatching {
            totalFruit(test.fruits)
        }

        val actual = result.getOrNull()
        val passed = result.isSuccess && actual == test.expected

        println(
            "Test ${index + 1}: " +
                if (passed) "PASS ✅" else "FAIL ❌"
        )
        println("Case: ${test.name}")
        println("Input: ${test.fruits.contentToString()}")
        println("Expected: ${test.expected}")
        println(
            "Actual: " + if (result.isSuccess) {
                "$actual"
            } else {
                "ERROR: ${result.exceptionOrNull()?.message}"
                result.exceptionOrNull()?.printStackTrace()
            }
        )
        println()
    }
}
