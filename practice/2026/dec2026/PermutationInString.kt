/*
 * Dated: Dec-31, 2026
 *
 * Problem: Permutation in String (LC 567)
 * Difficulty: Medium
 *
 * Given two strings s1 and s2, return true if s2 contains a permutation
 * of s1 as a contiguous substring. Otherwise, return false.
 *
 * A permutation rearranges all characters of s1, using each character
 * exactly as many times as it appears in s1. Character order may change.
 *
 * Examples:
 *
 * 1. s1 = "ab", s2 = "eidbaooo"
 *    Output: true
 *    Explanation: The substring "ba" is a permutation of "ab".
 *
 * 2. s1 = "ab", s2 = "eidboaoo"
 *    Output: false
 *    Explanation: Neither "ab" nor "ba" appears as a substring.
 *
 * 3. s1 = "aab", s2 = "xxaba"
 *    Output: true
 *    Explanation: "aba" uses two 'a' characters and one 'b'.
 *
 * Constraints:
 * - 1 <= s1.length, s2.length <= 10000
 * - Both strings contain only lowercase English letters.
 * - Strings are immutable; no input mutation is needed.
 * - Test strings below contain at most 20 characters each.
 */

fun solve(s1: String, s2: String): Boolean {
    if (s1.length > s2.length) return false

    val s1Freq = IntArray(26)
    for (ch in s1) {
        s1Freq[ch - 'a']++
    }
    val s2Freq = IntArray(26)
    var left = 0

    for (right in 0 until s1.length) {
        val ch = s2[right]
        s2Freq[ch - 'a']++
    }

    if (s1Freq.contentEquals(s2Freq)) return true

    for (right in s1.length until s2.length) {
        val ch = s2[right]
        s2Freq[ch - 'a']++
        val leftChar = s2[left++]
        s2Freq[leftChar - 'a']--
        if (s1Freq.contentEquals(s2Freq)) return true
    }

    return false
}

fun main() {
    data class TestCase(
        val name: String,
        val s1: String,
        val s2: String,
        val expected: Boolean
    )

    val tests = listOf(
        TestCase("Standard matching example", "ab", "eidbaooo", true),
        TestCase("Standard nonmatching example", "ab", "eidboaoo", false),
        TestCase("Repeated characters rearranged", "aab", "xxaba", true),
        TestCase("Smallest matching inputs", "a", "a", true),
        TestCase("Smallest nonmatching inputs", "a", "b", false),
        TestCase("First string longer than second", "abc", "ab", false),
        TestCase("Equal lengths with reordered characters", "abc", "cba", true),
        TestCase("Equal lengths with different counts", "aab", "abb", false),
        TestCase("Match at the beginning", "abc", "bcaqqq", true),
        TestCase("Match at the end", "abc", "qqqcab", true),
        TestCase("Match in the middle", "abc", "qqbaczz", true),
        TestCase("Characters present but separated", "abc", "axbxc", false),
        TestCase("Repeated character count is insufficient", "aab", "abbxbba", false),
        TestCase("All identical characters with a match", "aaa", "baaaab", true),
        TestCase("Identical characters interrupted", "aaa", "aabaa", false),
        TestCase("Single character found late", "z", "abcdefghijklmnopqrsz", true),
        TestCase("Single character absent", "z", "abcdefghijklmnopqrst", false),
        TestCase("Overlapping candidate substrings", "aabc", "aaabca", true),
        TestCase("Repeated groups rearranged", "aabb", "ababab", true),
        TestCase("Twenty-character permutation", "abcdefghijklmnopqrst", "tsrqponmlkjihgfedcba", true)
    )

    val total = tests.size
    var passed = 0
    var failed = 0
    var unimplemented = 0

    println("DSA_TOTAL: $total")

    for ((index, test) in tests.withIndex()) {
        val number = index + 1

        println("-".repeat(60))
        println("Test $number: ${test.name}")
        println("Input: s1 = \"${test.s1}\", s2 = \"${test.s2}\"")
        println("Expected: ${test.expected}")

        val outcome = try {
            val actual = solve(test.s1, test.s2)
            println("Actual: $actual")

            if (actual == test.expected) {
                "PASS"
            } else {
                "FAIL"
            }
        } catch (error: NotImplementedError) {
            println("Actual: not implemented")
            "UNIMPLEMENTED"
        } catch (error: Exception) {
            println("Actual: ${error.javaClass.simpleName}")
            "FAIL"
        }

        when (outcome) {
            "PASS" -> {
                passed++
                println("Result: PASS ✅")
            }
            "FAIL" -> {
                failed++
                println("Result: FAIL ❌")
            }
            "UNIMPLEMENTED" -> {
                unimplemented++
                println("Result: UNIMPLEMENTED")
            }
        }

        println("DSA_RESULT: $number $outcome")
    }

    println("=".repeat(60))
    println("Total: $total")
    println("Passed: $passed ✅")
    println("Failed: $failed ❌")
    println("Unimplemented: $unimplemented")
    println("=".repeat(60))

    println("DSA_SUMMARY: total=$total passed=$passed failed=$failed unimplemented=$unimplemented")
}
