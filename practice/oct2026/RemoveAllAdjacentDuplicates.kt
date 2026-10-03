/*
Dated: Oct-01, 2026

Remove All Adjacent Duplicates in String II

Given a string s and an integer k, repeatedly remove every group of
k adjacent equal characters until no such group remains.

Return the final string after all possible removals.

Removals may cause characters that were previously separated to become
adjacent and form a new removable group.

Examples:
    s = "deeedbbcccbdaa", k = 3
    output = "aa"

    s = "pbbcggttciiippooaais", k = 2
    output = "ps"

Input:
    s: String containing lowercase English letters
    k: number of adjacent equal characters required for removal

Output:
    The final String after all possible removals.

Constraints:
    1 <= s.length <= 100_000
    2 <= k <= 10_000
    s contains only lowercase English letters.
*/

data class Entry(
    val char: Char,
    var count: Int
)

fun solve(s: String, k: Int): String {
    val stack = ArrayDeque<Entry>()

    for (c in s) {
        if (stack.isNotEmpty() && stack.last().char == c) {
            stack.last().count++

            if (stack.last().count == k) {
                stack.removeLast()
            }
        } else {
            stack.addLast(Entry(c, 1))
        }
    }
    val sb = StringBuilder()
    for (item in stack) {
        sb.append(item.char.toString().repeat(item.count))
    }
    return sb.toString()
}

fun main() {
    data class TestCase(
        val name: String,
        val s: String,
        val k: Int,
        val expected: String
    )

    val tests = listOf(
        TestCase(
            name = "Chain reaction",
            s = "deeedbbcccbdaa",
            k = 3,
            expected = "aa"
        ),
        TestCase(
            name = "Multiple cascading removals",
            s = "pbbcggttciiippooaais",
            k = 2,
            expected = "ps"
        ),
        TestCase(
            name = "No removable group",
            s = "abcdef",
            k = 3,
            expected = "abcdef"
        ),
        TestCase(
            name = "Entire string removed",
            s = "aaaa",
            k = 4,
            expected = ""
        ),
        TestCase(
            name = "Removal joins matching characters",
            s = "aabbbacd",
            k = 3,
            expected = "cd"
        ),
        TestCase(
            name = "Groups larger than k",
            s = "aaaaa",
            k = 3,
            expected = "aa"
        ),
        TestCase(
            name = "Several independent removals",
            s = "aaabbbcccddd",
            k = 3,
            expected = ""
        ),
        TestCase(
            name = "Single character",
            s = "x",
            k = 2,
            expected = "x"
        )
    )

    for (test in tests) {
        val actual = solve(test.s, test.k)
        val passed = actual == test.expected

        println("--------------------------------------")
        println("${if (passed) "PASS ✅" else "FAIL ❌"} - ${test.name}")
        println("--------------------------------------")
        println(" s        = \"${test.s}\"")
        println(" k        = ${test.k}")
        println(" expected = \"${test.expected}\"")
        println(" actual   = \"$actual\"")
        println("--------------------------------------")
        println()
    }
}
