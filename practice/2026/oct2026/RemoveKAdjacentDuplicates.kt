/*
 * Dated: Oct-25, 2026 (Oct-1 & Oct -19 recall)
 *
 * Problem: Remove All Adjacent Duplicates in String II (LC 1209)
 * Difficulty: Medium
 *
 * Given a string s and an integer k, repeatedly remove k consecutive
 * identical characters from the string.
 *
 * Continue until no such group remains.
 * Return the final string.
 *
 * Examples:
 *
 * 1. s = "abcd", k = 2
 *    Output: "abcd"
 *    Explanation: No two adjacent characters are identical.
 *
 * 2. s = "deeedbbcccbdaa", k = 3
 *    Output: "aa"
 *    Explanation: Removing "eee", then "ccc", then "bbb",
 *    and finally "ddd" leaves "aa".
 *
 * 3. s = "abba", k = 2
 *    Output: ""
 *    Explanation: Removing "bb" produces "aa".
 *    Removing "aa" leaves an empty string.
 *
 * Constraints:
 * - 1 <= s.length <= 100000
 * - 2 <= k <= 10000
 * - s contains only lowercase English letters.
 * - The final result is unique.
 */

data class CharCounter(
    val char: Char,
    var count: Int
)

fun removeDuplicates(s: String, k: Int): String {
    val stack = ArrayDeque<CharCounter>()

    for (c in s) {
        if (stack.isNotEmpty() && stack.last().char == c) {
            stack.last().count++
        } else {
            stack.addLast(CharCounter(c, 1))
        }
        if (stack.isNotEmpty() && stack.last().count == k) {
            stack.removeLast()
        }
    }

    return buildString {
        for (item in stack) {
            repeat(item.count) {
                append(item.char)
            }
        }
    }
}

fun main() {
    data class TestCase(
        val input: String,
        val k: Int,
        val expected: String
    )

    val tests = listOf(
        TestCase("abcd", 2, "abcd"),
        TestCase("deeedbbcccbdaa", 3, "aa"),
        TestCase("abba", 2, ""),
        TestCase("pbbcggttciiippooaais", 2, "ps"),
        TestCase("aaaa", 2, ""),
        TestCase("aabbbacd", 3, "cd"),
        TestCase("a", 2, "a"),
        TestCase("abbaca", 2, "ca"),
        TestCase("aaabbb", 3, "")
    )

    tests.forEachIndexed { index, test ->
        val result = runCatching {
            removeDuplicates(test.input, test.k)
        }

        val actual = result.getOrNull()
        val passed = result.isSuccess && actual == test.expected

        println("Test ${index + 1}: ${if (passed) "PASS ✅" else "FAIL ❌"}")
        println("Input: \"${test.input}\", k=${test.k}")
        println("Expected: \"${test.expected}\"")
        println(
            "Actual: " + if (result.isSuccess) {
                "\"$actual\""
            } else {
                "ERROR: ${result.exceptionOrNull()?.message}"
            }
        )
        println()
    }
}