/*
 * Dated: Jan-01, 2027
 *
 * Problem: Kth Smallest Element in a BST (LC 230)
 * Difficulty: Medium
 * Recall: Yes
 * Previous attempt: Sep-26, 2026
 *
 * Given the root of a binary search tree (BST) and an integer k,
 * return the kth smallest value among all nodes in the tree.
 *
 * The position k is 1-indexed, so k = 1 refers to the smallest value.
 * Trees are written in level order, with null for missing children.
 * Children of null entries are omitted.
 *
 * Examples:
 *
 * 1. root = [3, 1, 4, null, 2], k = 1
 *    Output: 1
 *    Explanation: The smallest value in the tree is 1.
 *
 * 2. root = [5, 3, 6, 2, 4, null, null, 1], k = 3
 *    Output: 3
 *    Explanation: Exactly two values, 1 and 2, are smaller than 3.
 *
 * Constraints:
 * - n is the number of nodes in the tree.
 * - 1 <= k <= n <= 10000
 * - 0 <= Node.val <= 10000
 * - The input tree is a valid binary search tree with unique values.
 * - No additional input preservation requirement is specified.
 */

class TreeNode(
    val value: Int,
    var left: TreeNode? = null,
    var right: TreeNode? = null
)

fun solve(root: TreeNode?, k: Int): Int {
    if (root == null) return -1
    
    val stack = ArrayDeque<TreeNode>()
    var current: TreeNode? = root
    var index = k

    while (current != null || stack.isNotEmpty()) {
        while (current != null) {
            stack.addLast(current)
            current = current.left
        }
        current = stack.removeLast()
        if (--index == 0) {
            return current.value
        }
        current = current.right
    }
    return -1
}

private data class TestCase(
    val name: String,
    val values: List<Int?>,
    val k: Int,
    val expected: Int
)

private fun buildTree(values: List<Int?>): TreeNode? {
    val root = TreeNode(values.firstOrNull() ?: return null)
    val parents = ArrayDeque<TreeNode>()
    parents.addLast(root)
    var index = 1

    while (index < values.size && parents.isNotEmpty()) {
        val parent = parents.removeFirst()

        values[index++]?.let { value ->
            val child = TreeNode(value)
            parent.left = child
            parents.addLast(child)
        }

        if (index < values.size) {
            values[index++]?.let { value ->
                val child = TreeNode(value)
                parent.right = child
                parents.addLast(child)
            }
        }
    }

    return root
}

fun main() {
    val tests = listOf(
        TestCase(
            name = "Example 1 - smallest value",
            values = listOf(3, 1, 4, null, 2),
            k = 1,
            expected = 1
        ),
        TestCase(
            name = "Example 2 - third smallest value",
            values = listOf(5, 3, 6, 2, 4, null, null, 1),
            k = 3,
            expected = 3
        ),
        TestCase(
            name = "Single node at the minimum allowed value",
            values = listOf(0),
            k = 1,
            expected = 0
        ),
        TestCase(
            name = "Two nodes with the largest valid rank",
            values = listOf(10000, 0),
            k = 2,
            expected = 10000
        ),
        TestCase(
            name = "Left-skewed tree with an interior rank",
            values = listOf(90, 70, null, 50, null, 30, null, 10),
            k = 2,
            expected = 30
        ),
        TestCase(
            name = "Right-skewed tree with an interior rank",
            values = listOf(2, null, 8, null, 19, null, 47, null, 91),
            k = 4,
            expected = 47
        ),
        TestCase(
            name = "Middle rank belongs to the root",
            values = listOf(40, 20, 60, 10, 30, 50, 70),
            k = 4,
            expected = 40
        ),
        TestCase(
            name = "Largest rank in a balanced tree",
            values = listOf(40, 20, 60, 10, 30, 50, 70),
            k = 7,
            expected = 70
        ),
        TestCase(
            name = "Smallest value in an uneven tree",
            values = listOf(100, 40, 500, 12, 75, 300, 900, 0, 25),
            k = 1,
            expected = 0
        ),
        TestCase(
            name = "Interior rank with missing children and uneven gaps",
            values = listOf(50, 20, 90, 10, 35, 70, 120, null, 15, 30, 45, 60, 80, 100, null),
            k = 9,
            expected = 70
        ),
        TestCase(
            name = "Second largest value near the upper boundary",
            values = listOf(5000, 1, 10000, 0, 2500, 9999, null, null, null, null, null, 9998),
            k = 6,
            expected = 9999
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
        println("Input: root = ${test.values.joinToString(prefix = "[", postfix = "]", limit = 20)}, k = ${test.k}")
        println("Expected: ${test.expected}")

        val outcome = try {
            val actual = solve(buildTree(test.values), test.k)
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
