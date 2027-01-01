/*
 * Dated: Jan-01, 2027
 * Recall: Yes
 * Previous attempt: Sep-27, 2026
 *
 * Problem: Find All Anagrams in a String (LC 438)
 * Difficulty: Medium
 *
 * Given two strings s and p, return all zero-based starting indices of
 * substrings in s that are anagrams of p. Return the indices in any order.
 *
 * An anagram contains exactly the same characters as the original string,
 * each appearing the same number of times. The character order may differ.
 * Matching substrings may overlap. Return each matching index exactly once.
 * If there are no matches, return an empty list.
 *
 * Examples:
 *
 * 1. s = "cbaebabacd", p = "abc"
 *    Output: [0, 6]
 *    Explanation: "cba" at index 0 and "bac" at index 6 are anagrams of "abc".
 *
 * 2. s = "abab", p = "ab"
 *    Output: [0, 1, 2]
 *    Explanation: The overlapping substrings "ab", "ba" and "ab" begin
 *    at indices 0, 1 and 2 respectively.
 *
 * 3. s = "abb", p = "aab"
 *    Output: []
 *    Explanation: "abb" contains only one 'a', while "aab" contains two.
 *
 * Constraints:
 * - 1 <= s.length, p.length <= 30000
 * - Both strings contain only lowercase English letters.
 * - Strings are immutable; no input mutation is needed.
 */

fun solve(s: String, p: String): List<Int> {
    val pLen = p.length
    if (pLen > s.length) return emptyList()

    val result = mutableListOf<Int>()

    val pCounts = IntArray(26)
    for (ch in p) {
        pCounts[ch-'a']++
    }

    val sCounts = IntArray(26)

    for (i in 0 until pLen) {
        sCounts[s[i]-'a']++
    }

    if (pCounts.contentEquals(sCounts)) {
        result.add(0)
    }

    for (i in pLen until s.length) {
        sCounts[s[i]-'a']++
        sCounts[s[i-pLen] - 'a']--
        if (pCounts.contentEquals(sCounts)) {
            result.add(i-pLen+1)
        }
    }

    return result
}

fun main() {
    data class TestCase(
        val name: String,
        val s: String,
        val p: String,
        val expected: List<Int>
    )

    fun formatIndices(indices: List<Int>): String =
        indices.joinToString(prefix = "[", postfix = "]", limit = 20)

    fun formatInput(value: String): String =
        if (value.length <= 20) {
            "\"$value\""
        } else {
            "\"${value.take(10)}...${value.takeLast(10)}\" (length=${value.length})"
        }

    val tests = listOf(
        TestCase("Separated anagrams", "cbaebabacd", "abc", listOf(0, 6)),
        TestCase("Overlapping anagrams", "abab", "ab", listOf(0, 1, 2)),
        TestCase("Different character multiplicities", "abb", "aab", emptyList()),
        TestCase("Smallest matching inputs", "a", "a", listOf(0)),
        TestCase("Smallest nonmatching inputs", "a", "z", emptyList()),
        TestCase("Pattern longer than source", "ab", "abc", emptyList()),
        TestCase("Entire source is an anagram", "dcba", "abcd", listOf(0)),
        TestCase("Single-character pattern", "zazbz", "z", listOf(0, 2, 4)),
        TestCase("Repeated identical characters", "aaaaa", "aaa", listOf(0, 1, 2)),
        TestCase("Repeated letters in different orders", "aaabaa", "aab", listOf(1, 2, 3)),
        TestCase("Only the first position matches", "bacxxx", "abc", listOf(0)),
        TestCase("Only the last position matches", "xxxacb", "abc", listOf(3)),
        TestCase("Only an interior position matches", "xxbacyy", "abc", listOf(2)),
        TestCase("Required letters are separated", "axbxc", "abc", emptyList()),
        TestCase("No shared letters", "mnopqr", "abc", emptyList()),
        TestCase("Matches separated by unrelated letters", "aabxxabaaybaa", "aab", listOf(0, 5, 6, 10)),
        TestCase("Maximum source length with a final match", "a".repeat(29998) + "zy", "yz", listOf(29998)),
        TestCase("Both strings at maximum length", "a".repeat(29999) + "b", "b" + "a".repeat(29999), listOf(0))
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
        println("Input: s = ${formatInput(test.s)}, p = ${formatInput(test.p)}")
        println("Expected: ${formatIndices(test.expected)} (any order)")

        val outcome = try {
            val actual = solve(test.s, test.p)
            println("Actual: ${formatIndices(actual)}")

            if (actual.size == test.expected.size && actual.sorted() == test.expected.sorted()) {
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
