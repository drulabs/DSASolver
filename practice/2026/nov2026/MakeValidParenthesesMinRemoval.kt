/*
 * LC 1249 — Minimum Remove to Make Valid Parentheses
 *
 * Examples:
 * "lee(t(c)o)de)" -> "lee(t(c)o)de"
 * "a)b(c)d"       -> "ab(c)d"
 * "))(("          -> ""
 *
 * Remove the fewest parentheses necessary.
 * Multiple valid answers may exist.
 * Letters must remain in their original order.
 */
private data class Bracket(
    val isOpen: Boolean,
    val index: Int
)

fun minRemoveToMakeValid(s: String): String {
    val stack = ArrayDeque<Bracket>()
    for (i in s.indices) {
        val c = s[i]
        when {
            c == '(' -> stack.addLast(Bracket(true, i))
            c == ')' -> {
                if (stack.isNotEmpty() && stack.last().isOpen) {
                    stack.removeLast()
                } else {
                    stack.addLast(Bracket(false, i))
                }
            }
        }
    }
    val removals: Set<Int> = stack.map { it.index }.toSet()
    return s.filterIndexed { index, _ -> index !in removals }
}

fun main() {
    fun isValid(s: String): Boolean {
        var balance = 0
        for (c in s) {
            if (c == '(') balance++
            if (c == ')') {
                balance--
                if (balance < 0) return false
            }
        }
        return balance == 0
    }

    fun test(name: String, input: String, expected: String) {
        val actual = minRemoveToMakeValid(input)

        val expectedRemoved = input.length - expected.length
        val actualRemoved = input.length - actual.length

        var i = 0
        val preservesOrder = actual.all { c ->
            while (i < input.length && input[i] != c) i++
            if (i == input.length) false else {
                i++
                true
            }
        }

        val lettersPreserved =
            input.filter { it.isLetter() } ==
                actual.filter { it.isLetter() }

        val passed = isValid(actual) &&
            actualRemoved == expectedRemoved &&
            preservesOrder &&
            lettersPreserved

        println("${if (passed) "PASS ✅" else "FAIL ❌"}: $name")
        println("Expected: $expected")
        println("Actual:   $actual")
        println()
    }

    test("Extra closing at end", "lee(t(c)o)de)", "lee(t(c)o)de")
    test("Extra closing in middle", "a)b(c)d", "ab(c)d")
    test("No valid pairs", "))((", "")
    test("Already valid", "(abc)", "(abc)")
    test("Only letters", "leetcode", "leetcode")
    test("Empty string", "", "")
    test("Single opening", "(", "")
    test("Single closing", ")", "")
    test("Nested parentheses", "((abc))", "((abc))")
    test("Extra opening", "((abc)", "(abc)")
    test("Extra closing", "(abc))", "(abc)")
    test("Alternating invalid", ")a(b)c(", "a(b)c")
    test("Multiple extra openings", "a(((b)", "a(b)")
    test("Multiple extra closings", "a)b)c)d", "abcd")
    test("Balanced groups", "(a)(b)(c)", "(a)(b)(c)")
    test("Mixed parentheses", "x(y(z)a)b)c", "x(y(z)a)bc")
}
