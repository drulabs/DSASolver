/*
 * Dated: Dec-28, 2026
 *
 * Problem: Longest Repeating Character Replacement (LC 424)
 * Difficulty: Medium
 *
 * You are given a string s and an integer k. In one operation you may
 * choose any character of s and change it to any other uppercase English
 * letter. You may perform at most k operations.
 *
 * Return the length of the longest substring containing a single repeated
 * letter that you can obtain.
 *
 * Additional rules and clarifications:
 * - A substring is a contiguous part of the string.
 * - You do not have to use all k operations.
 *
 * Examples:
 *
 * 1. s = "ABAB", k = 2
 *    Output: 4
 *    Explanation: Change both 'A's to 'B's to get "BBBB".
 *
 * 2. s = "AABABBA", k = 1
 *    Output: 4
 *    Explanation: Changing one character can give "AABBBBA", which
 *    contains "BBBB".
 *
 * 3. s = "ABCDE", k = 0
 *    Output: 1
 *    Explanation: No changes are allowed and no letter repeats.
 *
 * Constraints:
 * - 1 <= s.length <= 100000
 * - s consists of uppercase English letters only.
 * - 0 <= k <= s.length
 * - Each test array/list contains at most 20 elements.
 *
 * Target: O(n) time and O(1) extra space.
 */

fun characterReplacement(s: String, k: Int): Int {
    val counts = IntArray(26)
    var left = 0
    var max = 0
    var maxFreq = 0

    for (right in s.indices) {
        val index = s[right] - 'A'
        counts[index]++
        maxFreq = maxOf(maxFreq, counts[index])

        while((right - left + 1) - maxFreq > k ) {
            counts[s[left] - 'A']--
            left++
        }

        max = maxOf(max, right - left + 1)
    }
    return max
}

fun main() {
    fun test(
        name: String,
        s: String,
        k: Int,
        expected: Int
    ) {
        val result = runCatching { characterReplacement(s, k) }
        val passed = result.getOrNull() == expected

        println("${if (passed) "PASS ✅" else "FAIL ❌"}: $name")
        println("Input:    s = \"$s\", k = $k")
        println("Expected: $expected")
        println("Actual:   ${result.fold({ it.toString() }, { it.toString() })}")
        println()
    }

    // Standard test cases
    test("Change both of one letter", "ABAB", 2, 4)
    test("One change", "AABABBA", 1, 4)
    test("No changes, no repeats", "ABCDE", 0, 1)

    // Additional test cases
    test("No changes, existing run", "AABCCCCBA", 0, 4)
    test("Best letter appears later", "ABCCDCC", 1, 5)
    test("Alternating letters", "ABABABAB", 2, 5)
    test("Gap filled in the middle", "BAAAB", 2, 5)

    // Edge cases
    test("All same letter", "ZZZZZ", 2, 5)
    test("All distinct, two changes", "ABCDEF", 2, 3)

    // Boundary cases
    test("Single character", "A", 0, 1)
    test("k equals length", "ABCD", 4, 4)
}
