/*
Problem: Longest Substring Without Repeating Characters

Given a string s, return the length of the longest contiguous substring
that contains no repeated characters.

Examples:
s = "abcabcbb" -> 3
s = "bbbbb" -> 1
s = "pwwkew" -> 3
s = "" -> 0

Constraints:
- 0 <= s.length <= 50_000
- s may contain letters, digits, symbols, and spaces
*/

fun solve(s: String): Int {
    if (s.isEmpty()) return 0
    val lastSeen = mutableMapOf<Char, Int>()
    var left = 0
    var maxLen = 0
    
    for (right in s.indices) {
        val char = s[right]
        
        lastSeen[char]?.let { prevIndex ->
            left = maxOf(left, prevIndex + 1)
        }
        
        lastSeen[char] = right
        maxLen = maxOf(maxLen, right - left + 1)
    }

    return maxLen
}

fun main() {
    fun test(s: String, expected: Int) {
        val actual = solve(s)
        val pass = actual == expected

        println(
            "s=\"$s\" | expected=$expected | actual=$actual | " +
                if (pass) "PASS ✅" else "FAIL ❌"
        )
    }

    test(
        s = "abcabcbb",
        expected = 3
    )

    test(
        s = "bbbbb",
        expected = 1
    )

    test(
        s = "pwwkew",
        expected = 3
    )

    test(
        s = "",
        expected = 0
    )

    test(
        s = "a",
        expected = 1
    )

    test(
        s = "abba",
        expected = 2
    )

    test(
        s = "dvdf",
        expected = 3
    )

    test(
        s = "anviaj",
        expected = 5
    )

    test(
        s = "tmmzuxt",
        expected = 5
    )

    test(
        s = " ",
        expected = 1
    )
}
