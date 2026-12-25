/*
 * Dated: Oct-23, 2026
 *
 * DSA Revision — Remove K Digits (LeetCode 402)
 * Difficulty: Medium
 *
 * Given a non-negative integer represented as a string `num`,
 * remove exactly `k` digits so that the remaining number
 * is the smallest possible.
 *
 * Return the result as a string.
 *
 * Rules:
 * - Preserve the relative order of the remaining digits.
 * - Remove leading zeros from the result.
 * - Return "0" if no digits remain or the result is zero.
 *
 * Constraints:
 * - 1 <= num.length <= 100_000
 * - 1 <= k <= num.length
 * - num contains only digits ('0'..'9').
 * - num has no leading zeros unless num == "0".
 */

fun removeKdigits(num: String, k: Int): String {
    if (num.length == k) return "0"

    val stack = ArrayDeque<Char>()
    var removals = 0
    for (d in num) {
        while (stack.isNotEmpty() && stack.last() > d && removals < k) {
            stack.removeLast()
            removals++
        }
        stack.addLast(d)
    }
    while (stack.isNotEmpty() && removals < k) {
        stack.removeLast()
        removals++
    }

    while (stack.isNotEmpty() && stack.first() == '0') {
        stack.removeFirst()
    }

    return if (stack.isEmpty()) "0" else stack.joinToString("")
}

fun main() {
    data class TestCase(
        val num: String,
        val k: Int,
        val expected: String
    )

    val tests = listOf(
        TestCase("1432219", 3, "1219"),
        TestCase("10200", 1, "200"),
        TestCase("10", 2, "0"),
        TestCase("112", 1, "11"),
        TestCase("123456", 3, "123"),
        TestCase("987654", 3, "654"),
        TestCase("10001", 1, "1"),
        TestCase("100200", 1, "200"),
        TestCase("9", 1, "0"),
        TestCase("1000", 1, "0"),
        TestCase("11111", 3, "11"),
        TestCase("12345", 5, "0"),
        TestCase("5337", 2, "33"),
        TestCase("1000001", 1, "1")
    ) + listOf(
        TestCase("21", 1, "1"),
        TestCase("12", 1, "1"),
        TestCase("321", 1, "21"),
        TestCase("321", 2, "1"),
        TestCase("123", 1, "12"),
        TestCase("222", 1, "22"),
        TestCase("909", 1, "9"),
        TestCase("909", 2, "0"),
        TestCase("101", 1, "1"),
        TestCase("101", 2, "0"),
        TestCase("100", 1, "0"),
        TestCase("1203", 1, "103"),
        TestCase("1203", 2, "3"),
        TestCase("54321", 2, "321"),
        TestCase("13579", 2, "135"),
        TestCase("97531", 2, "531"),
        TestCase("222111", 2, "2111"),
        TestCase("121212", 2, "1112"),
        TestCase("10010", 2, "0"),
        TestCase("7650281", 3, "281")
    )

    tests.forEachIndexed { index, test ->
        val result = runCatching {
            removeKdigits(test.num, test.k)
        }

        val actual = result.getOrNull()
        val passed = actual == test.expected

        println(
            "${if (passed) "PASS ✅" else "FAIL ❌"} " +
            "Test ${index + 1}: " +
            "num=${test.num}, k=${test.k}, " +
            "expected=${test.expected}, " +
            "actual=${actual ?: result.exceptionOrNull()?.javaClass?.simpleName}"
        )
    }
}
