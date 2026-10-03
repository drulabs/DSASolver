/*
Dated: Sept-27, 2026

Find All Anagram Start Indices

Given two strings s and p, return all starting indices in s where
an anagram of p begins.

An anagram contains exactly the same characters with exactly the
same frequencies, but the order may be different.

Return the indices in increasing order.

Examples:
s = "cbaebabacd", p = "abc"
output = [0, 6]

s = "abab", p = "ab"
output = [0, 1, 2]

Input:
- s: source string
- p: pattern string

Output:
- List<Int> containing the starting indices of every anagram of p in s.

Constraints:
- 1 <= s.length, p.length <= 100_000
- s and p contain only lowercase English letters.
*/

fun solve(s: String, p: String): List<Int> {
    if (p.length > s.length) return emptyList()

    val pMap = p.groupingBy { it }.eachCount()
    val sMap = mutableMapOf<Char, Int>()
    val result = mutableListOf<Int>()

    val pLen = p.length

    for (i in 0 until pLen) {
        sMap[s[i]] = (sMap[s[i]] ?: 0) + 1
    }

    for (i in pLen until s.length) {
        if (sMap == pMap) {
            result.add(i - pLen)
        }
        sMap[s[i - pLen]] = (sMap[s[i - pLen]] ?: 0) - 1
        if ((sMap[s[i - pLen]] ?: -1) <= 0) {
            sMap -= s[i - pLen]
        }
        sMap[s[i]] = (sMap[s[i]] ?: 0) + 1
    }
    if (sMap == pMap) {
        result.add(s.length - pLen)
    }

    return result
}

fun main() {

    fun test(
        name: String,
        s: String,
        p: String,
        expected: List<Int>
    ) {
        val actual = solve(s, p)
        val passed = actual == expected

        println("$name: ${if (passed) "PASS ✅" else "FAIL ❌"}")
        println("--------------------------------------")
        println("  s        = \"$s\"")
        println("  p        = \"$p\"")
        println("  expected = $expected")
        println("  actual   = $actual")
        println("--------------------------------------")
    }

    test(
        "Basic",
        "cbaebabacd",
        "abc",
        listOf(0, 6)
    )

    test(
        "Overlapping anagrams",
        "abab",
        "ab",
        listOf(0, 1, 2)
    )

    test(
        "Repeated characters",
        "baaababaa",
        "aab",
        listOf(0, 2, 3, 5, 6)
    )

    test(
        "Entire string is an anagram",
        "listen",
        "silent",
        listOf(0)
    )

    test(
        "No matches",
        "abcdefgh",
        "xyz",
        emptyList()
    )

    test(
        "Pattern longer than source",
        "abc",
        "abcd",
        emptyList()
    )

    test(
        "Single character pattern",
        "abacada",
        "a",
        listOf(0, 2, 4, 6)
    )

    test(
        "All same character",
        "aaaaa",
        "aaa",
        listOf(0, 1, 2)
    )

    test(
        "Match only at the end",
        "zzzzabc",
        "bca",
        listOf(4)
    )
}
