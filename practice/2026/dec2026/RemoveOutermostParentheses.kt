/*
 * Dated: Dec-31, 2026
 *
 * Problem: Remove Outermost Parentheses (LC 1021)
 * Difficulty: Easy
 *
 * Given a valid parentheses string s, return the string obtained by
 * removing the outermost pair of parentheses from each primitive part
 * of s, preserving the original order of the remaining characters.
 *
 * A valid parentheses string is an empty string, a valid parentheses
 * string enclosed in a pair of parentheses, or the concatenation of
 * two valid parentheses strings.
 *
 * A primitive parentheses string is a non-empty valid parentheses
 * string that cannot be split into two non-empty valid parentheses
 * strings.
 *
 * Examples:
 *
 * 1. s = "(()())(())"
 *    Output: "()()()"
 *    Explanation: The primitive parts are "(()())" and "(())".
 *    Removing their outermost pairs leaves "()()" and "()".
 *
 * 2. s = "(()())(())(()(()))"
 *    Output: "()()()()(())"
 *    Explanation: The primitive parts are "(()())", "(())" and
 *    "(()(()))". Their remaining contents are "()()", "()" and
 *    "()(())", respectively.
 *
 * 3. s = "()()"
 *    Output: ""
 *    Explanation: Both primitive parts are "()". Neither contains
 *    any characters after its outermost pair is removed.
 *
 * Constraints:
 * - 1 <= s.length <= 100000
 * - Each character of s is either '(' or ')'.
 * - s is a valid parentheses string.
 * - Strings are immutable. No input mutation is needed.
 */

fun solve(s: String): String {
    var openings = 0
    val result = StringBuilder()
     
    for (i in s.indices) {
        if (s[i] == '(') {
            if (openings > 0) {
                result.append('(')
            }
            openings++
        } else {
            openings--
            if (openings > 0) {
                result.append(')')
            }
        }
    }
    return result.toString()
}

fun main() {
    data class TestCase(
        val name: String,
        val s: String,
        val expected: String
    )

    val tests = listOf(
        TestCase("Example 1 - two primitive parts", "(()())(())", "()()()"),
        TestCase("Example 2 - mixed nesting", "(()())(())(()(()))", "()()()()(())"),
        TestCase("Example 3 - empty result", "()()", ""),
        TestCase("Smallest valid input", "()", ""),
        TestCase("One enclosed pair", "(())", "()"),
        TestCase("Single deeply nested primitive", "((((()))))", "(((())))"),
        TestCase("Multiple inner pairs", "(()()())", "()()()"),
        TestCase("Repeated identical primitives", "(())(())(())", "()()()"),
        TestCase("Empty parts at both ends", "()((()))()", "(())"),
        TestCase("Empty part between nested parts", "(())()((()))", "()(())"),
        TestCase("Different inner groups in order", "((())())", "(())()"),
        TestCase("Nested groups in reverse order", "(()(()))", "()(())"),
        TestCase("Many individual pairs", "()()()()()()()()()()", ""),
        TestCase("Maximum length of individual pairs", "()".repeat(50000), ""),
        TestCase(
            "Maximum length of nested pairs",
            "(".repeat(50000) + ")".repeat(50000),
            "(".repeat(49999) + ")".repeat(49999)
        )
    )

    fun format(value: String): String {
        return if (value.length <= 20) {
            "\"$value\""
        } else {
            "\"${value.take(10)}...${value.takeLast(10)}\" (length=${value.length})"
        }
    }

    val total = tests.size
    var passed = 0
    var failed = 0
    var unimplemented = 0

    println("DSA_TOTAL: $total")

    for ((index, test) in tests.withIndex()) {
        val number = index + 1

        println("-".repeat(60))
        println("Test $number: ${test.name}")
        println("Input: ${format(test.s)}")
        println("Expected: ${format(test.expected)}")

        val outcome = try {
            val actual = solve(test.s)
            println("Actual: ${format(actual)}")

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
