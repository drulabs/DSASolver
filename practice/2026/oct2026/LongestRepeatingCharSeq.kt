// Dated: Oct-18, 2026
//
// LC 424 — Longest Repeating Character Replacement
//
// Given a string s containing only uppercase English letters and an
// integer k, you may replace at most k characters with any uppercase letter.
//
// Return the length of the longest substring that can be made entirely
// of the same character after at most k replacements.
//
// Examples:
// s = "ABAB", k = 2       -> 4
// s = "AABABBA", k = 1    -> 4
//
// Constraints:
// 1 <= s.length <= 100_000
// 0 <= k <= s.length
// s contains only uppercase English letters.

fun solve(s: String, k: Int): Int {
    val counts = IntArray(26)
    var slow = 0
    var fast = 0
    var max = 0
    var maxFreq = 0

    while (fast < s.length) {
        val index = s[fast] - 'A'
        counts[index]++
        maxFreq = maxOf(maxFreq, counts[index])

        while((fast - slow + 1) - maxFreq > k ) {
            counts[s[slow] - 'A']--
            slow++
        }

        max = maxOf(max, fast - slow + 1)
        fast++
    }
    return max
}

fun main() {
    data class TestCase(val s: String, val k: Int, val expected: Int)

    val tests = listOf(
        TestCase("ABAB", 2, 4),
        TestCase("AABABBA", 1, 4),
        TestCase("AAAA", 0, 4),
        TestCase("ABCDE", 1, 2),
        TestCase("BAAAB", 2, 5),
        TestCase("ABBB", 0, 3),
        TestCase("ABAA", 0, 2),
        TestCase("ABC", 3, 3),
        TestCase("ABBBAC", 1, 4),
        TestCase("AAABBC", 2, 5),
        TestCase("ABCD", 0, 1),
        TestCase("ABCCBA", 2, 4),
        TestCase("A", 0, 1),
        TestCase("A", 1, 1),
        TestCase("AABCCBB", 2, 5)
    )

    tests.forEachIndexed { index, test ->
        val actual = runCatching { solve(test.s, test.k) }.getOrNull()
        val passed = actual == test.expected

        println(
            "Test ${index + 1}: ${if (passed) "PASS ✅" else "FAIL ❌"} " +
            "| s=\"${test.s}\", k=${test.k} " +
            "| Expected=${test.expected}, Actual=$actual"
        )
    }
}
