// Dated: Oct-19, 2026
//
// LC 735 — Asteroid Collision (Variation: Remove K Consecutive Duplicates)
//
// Given a string s containing lowercase English letters and an integer k,
// repeatedly remove any group of k consecutive identical characters.
//
// After removing a group, the remaining characters join together.
// This may create new groups that must also be removed.
//
// Return the final string after all possible removals.
//
// Examples:
// Input:  s = "deeedbbcccbdaa", k = 3
// Output: "aa"
//
// Input:  s = "pbbcggttciiippooaais", k = 2
// Output: "ps"
//
// Constraints:
// 1 <= s.length <= 100_000
// 2 <= k <= 10_000
// s contains only lowercase English letters.
// The final result is uniquely determined.

private data class Entry(
    val char: Char,
    var count: Int
)

fun solve(s: String, k: Int): String {
    val stack = ArrayDeque<Entry>()

    for (c in s) {
        if (stack.isNotEmpty() && stack.last().char == c) {
            stack.last().count++
        } else {
            stack.addLast(Entry(c, 1))
        }
        if (stack.isNotEmpty() && stack.last().count == k) {
            stack.removeLast()
        }
    }
    return buildString {
        for (entry in stack) {
            repeat(entry.count) {
                append(entry.char)
            }
        }
    }
}

fun main() {
    data class TestCase(
        val s: String,
        val k: Int,
        val expected: String
    )

    val tests = listOf(
        TestCase("abcd", 2, "abcd"),
        TestCase("deeedbbcccbdaa", 3, "aa"),
        TestCase("pbbcggttciiippooaais", 2, "ps"),
        TestCase("aaaa", 2, ""),
        TestCase("aaaaa", 2, "a"),
        TestCase("aaabbb", 3, ""),
        TestCase("aabbcc", 2, ""),
        TestCase("abbba", 3, "aa"),
        TestCase("abccba", 2, ""),
        TestCase("aabccbaa", 2, ""),
        TestCase("abcddcba", 2, ""),
        TestCase("aaabbbccc", 3, ""),
        TestCase("aaabbbaaa", 3, ""),
        TestCase("a", 2, "a"),
        TestCase("aabbbaa", 3, "a")
    )

    var passed = 0

    tests.forEachIndexed { index, test ->
        try {
            val actual = solve(test.s, test.k)
            val success = actual == test.expected

            if (success) {
                passed++
                println("Test ${index + 1}: PASS ✅")
            } else {
                println("Test ${index + 1}: FAIL ❌")
                println("  Input:    s=\"${test.s}\", k=${test.k}")
                println("  Expected: \"${test.expected}\"")
                println("  Actual:   \"$actual\"")
            }
        } catch (e: Throwable) {
            println("Test ${index + 1}: FAIL ❌ (${e.message})")
            e.printStackTrace()
        }
    }

    println("\nResult: $passed/${tests.size} passed")
}
