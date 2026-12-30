/*
 * Dated: Dec-29, 2026
 *
 * Problem: Longest Substring Without Repeating Characters (LC 3)
 * Difficulty: Medium
 *
 * Given a string s, return the length of the longest substring of s that
 * contains no repeated characters.
 *
 * A substring is a contiguous, non-empty sequence of characters. If s is
 * empty, return 0.
 *
 * Characters are compared exactly: 'a' and 'A' are different, and a space
 * counts as a character.
 *
 * Examples:
 *
 * 1. s = "abcabcbb"
 *    Output: 3
 *    Explanation: "abc" is a longest substring without repeats.
 *
 * 2. s = "bbbbb"
 *    Output: 1
 *    Explanation: Every longer substring repeats 'b'.
 *
 * 3. s = "pwwkew"
 *    Output: 3
 *    Explanation: "wke" qualifies. "pwke" is a subsequence, not a substring.
 *
 * Constraints:
 * - 0 <= s.length <= 50000
 * - s consists of English letters, digits, symbols and spaces.
 * - Each test string contains at most 20 characters.
 */

fun lengthOfLongestSubstring(s: String): Int {
    val chars = mutableSetOf<Char>()
    var max = 0
    var left = 0

    for (right in s.indices) {
        val ch = s[right]
        while(chars.contains(ch)) {
            val leftChar = s[left++]
            chars.remove(leftChar)
        }
        max = maxOf(max, right - left + 1)
        chars.add(ch)
    }

    return max
}

fun main() {
    fun test(
        name: String,
        s: String,
        expected: Int
    ) {
        try {
            val actual = lengthOfLongestSubstring(s)
            val passed = actual == expected

            println("${if (passed) "PASS ✅" else "FAIL ❌"}: $name")
            println("Expected: $expected")
            println("Actual:   $actual")
        } catch (e: NotImplementedError) {
            println("FAIL ❌: $name (not implemented)")
            println("Expected: $expected")
            println("Actual:   ${e.message}")
        } catch (e: Exception) {
            println("FAIL ❌: $name (threw an exception)")
            println("Expected: $expected")
            println("Actual:   $e")
        }

        println()
    }

    // Standard test cases
    test("Repeating pattern", "abcabcbb", 3)
    test("All the same character", "bbbbb", 1)
    test("Window in the middle", "pwwkew", 3)

    // Additional test cases
    test("Repeat outside the current window", "abba", 2)
    test("Answer after an early repeat", "dvdf", 3)
    test("Answer at the end", "tmmzuxt", 5)
    test("Mixed case is distinct", "aAbBaA", 4)
    test("Digits, symbols and spaces", "a1! a1!", 4)

    // Edge cases
    test("Empty string", "", 0)
    test("Single character", "a", 1)
    test("Single space", " ", 1)

    // Boundary cases
    test("20 distinct characters", "abcdefghijklmnopqrst", 20)
    test("20 identical characters", "z".repeat(20), 1)
}
