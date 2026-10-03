/*
Dated: Sep-27, 2026

Simplify Unix-Style Path

Given an absolute Unix-style file path, return its simplified canonical path.

Rules:
- "." means the current directory.
- ".." means move to the parent directory.
- Multiple consecutive '/' characters are treated as a single '/'.
- Any other sequence of characters is a valid directory name.
- The canonical path must:
    - start with '/'
    - contain exactly one '/' between directory names
    - not end with '/' unless the result is the root path "/"
    - contain no "." or ".." directory components

Input:
    path: A non-empty absolute Unix-style path.

Output:
    The simplified canonical path.

Constraints:
    1 <= path.length <= 3000
    path starts with '/'
*/

fun solve(path: String): String {
    val parts = path.split("/").filter { it.isNotEmpty() && it != "." }
    val stack = ArrayDeque<String>()
    for (right in 0 until parts.size) {
        if (parts[right] == "..") {
            stack.removeLastOrNull()
        } else {
            stack.addLast(parts[right])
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
            name = "Simple parent directory",
            path = "/home/user/../docs",
            expected = "/home/docs"
        ),
        TestCase(
            name = "Repeated slashes",
            path = "/a//b////c/d//",
            expected = "/a/b/c/d"
        ),
        TestCase(
            name = "Cannot move above root",
            path = "/../../a",
            expected = "/a"
        ),
        TestCase(
            name = "Current directory components",
            path = "/a/./b/./c/",
            expected = "/a/b/c"
        ),
        TestCase(
            name = "Multiple parent traversals",
            path = "/a/b/c/../../d",
            expected = "/a/d"
        ),
        TestCase(
            name = "Root only",
            path = "/",
            expected = "/"
        ),
        TestCase(
            name = "Everything cancels to root",
            path = "/a/b/../..",
            expected = "/"
        ),
        TestCase(
            name = "Dots inside directory names are valid",
            path = "/a/.../b/../c",
            expected = "/a/.../c"
        )
    )

    for (test in tests) {
        val actual = solve(test.path)
        val passed = actual == test.expected

        println("--------------------------------------")
        println("${if (passed) "PASS ✅" else "FAIL ❌"} - ${test.name}")
        println("--------------------------------------")
        println(" path     = \"${test.path}\"")
        println(" expected = \"${test.expected}\"")
        println(" actual   = \"$actual\"")
        println("--------------------------------------")
        println()
    }
}
