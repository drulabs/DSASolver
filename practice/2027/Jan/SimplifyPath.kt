/*
 * Dated: Jan-01, 2027
 * Recall: Yes
 * Previous attempt: Sep-27, 2026
 *
 * Problem: Simplify Path (LC 71)
 * Difficulty: Medium
 *
 * Given a string path representing an absolute Unix-style file system
 * path, return its simplified canonical path.
 *
 * The following rules define the meaning of the path:
 * - A single period "." represents the current directory.
 * - A double period ".." represents the parent directory.
 * - The parent of the root directory is the root directory itself.
 * - Consecutive slashes represent a single directory separator.
 * - All other directory names, including "..." and "....", are literal.
 *
 * The canonical path must:
 * - Begin with exactly one slash '/'.
 * - Have exactly one slash between consecutive directory names.
 * - Have no trailing slash unless the path is the root directory "/".
 * - Contain no directory components equal to "." or "..".
 *
 * Examples:
 *
 * 1. path = "/home/"
 *    Output: "/home"
 *    Explanation: The canonical path has no trailing slash.
 *
 * 2. path = "/home//foo/"
 *    Output: "/home/foo"
 *    Explanation: The consecutive slashes represent one separator.
 *
 * 3. path = "/home/user/Documents/../Pictures"
 *    Output: "/home/user/Pictures"
 *    Explanation: The parent of Documents is the user directory.
 *
 * 4. path = "/../"
 *    Output: "/"
 *    Explanation: The parent of the root directory is still root.
 *
 * 5. path = "/.../a/../b/c/../d/./"
 *    Output: "/.../b/d"
 *    Explanation: "..." is a literal directory name. The parent of a
 *    is the directory named "...", the parent of c is b, and the final
 *    period refers to the current directory d.
 *
 * Constraints:
 * - 1 <= path.length <= 3000
 * - path consists of English letters, digits, '.', '/', and '_'.
 * - path is a valid absolute Unix-style path beginning with '/'.
 *
 * Input mutation:
 * - The input is an immutable Kotlin String.
 * - Return the canonical path as a String.
 */

fun solve(path: String): String {
    val pathParts = path.split("/")
    val stack = ArrayDeque<String>()

    for (pathPart in pathParts) {
        if (pathPart == "..") {
            stack.removeLastOrNull()
        } else if (pathPart.isNotEmpty() && pathPart != ".") {
            stack.addLast(pathPart)
        }
    }

    return "/${stack.joinToString("/")}"
}

fun main() {
    data class TestCase(
        val name: String,
        val path: String,
        val expected: String
    )

    val tests = listOf(
        TestCase(
            "Trailing slash",
            "/home/",
            "/home"
        ),
        TestCase(
            "Consecutive separators",
            "/home//foo/",
            "/home/foo"
        ),
        TestCase(
            "Parent directory followed by a sibling",
            "/home/user/Documents/../Pictures",
            "/home/user/Pictures"
        ),
        TestCase(
            "Parent of root",
            "/../",
            "/"
        ),
        TestCase(
            "Literal three-dot name with mixed navigation",
            "/.../a/../b/c/../d/./",
            "/.../b/d"
        ),
        TestCase(
            "Minimum length root path",
            "/",
            "/"
        ),
        TestCase(
            "Already canonical path",
            "/usr/local/bin",
            "/usr/local/bin"
        ),
        TestCase(
            "Only current directory components",
            "/././.",
            "/"
        ),
        TestCase(
            "Leading, internal and trailing repeated slashes",
            "///alpha////beta///gamma////",
            "/alpha/beta/gamma"
        ),
        TestCase(
            "Nested directories returning exactly to root",
            "/a/b/c/../../..",
            "/"
        ),
        TestCase(
            "Excess parent references followed by a directory",
            "/a/../../../b/../c",
            "/c"
        ),
        TestCase(
            "Repeated directory names remain distinct",
            "/same/same/same/..",
            "/same/same"
        ),
        TestCase(
            "Periods embedded in literal names",
            "/.hidden/..data/file.txt/name./a..b",
            "/.hidden/..data/file.txt/name./a..b"
        ),
        TestCase(
            "Three and four periods are literal names",
            "/.../...././...../..",
            "/.../...."
        ),
        TestCase(
            "Case, digits and underscores are preserved",
            "/User_01/user_01/../V2/_cache9",
            "/User_01/V2/_cache9"
        ),
        TestCase(
            "Current directory at the end without a trailing slash",
            "/a/./b/.",
            "/a/b"
        ),
        TestCase(
            "Parent reference at the end without a trailing slash",
            "/a/b/..",
            "/a"
        ),
        TestCase(
            "Multiple parent references between ordinary directories",
            "/a/./b/../../c/d/../e//./f",
            "/c/e/f"
        ),
        TestCase(
            "Maximum length path consisting entirely of slashes",
            "/".repeat(3000),
            "/"
        ),
        TestCase(
            "Maximum length path with a final directory name",
            "/".repeat(2996) + "home",
            "/home"
        )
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
        println("Input: \"${test.path}\"")
        println("Expected: \"${test.expected}\"")

        val outcome = try {
            val actual = solve(test.path)
            println("Actual: \"$actual\"")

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
