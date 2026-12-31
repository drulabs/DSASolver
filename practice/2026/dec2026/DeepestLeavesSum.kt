/*
 * Dated: Dec-31, 2026
 *
 * Problem: Deepest Leaves Sum (LC 1302)
 * Difficulty: Medium
 *
 * Given the root of a binary tree, return the sum of the values of
 * all leaves at the greatest depth in the tree.
 *
 * A leaf is a node with no children. The depth of a node is the
 * number of edges between the root and that node.
 *
 * Trees are written in level order, with null for missing children.
 * Children of null entries are omitted.
 *
 * Examples:
 *
 * 1. root = [1, 2, 3, 4, 5, null, 6, 7, null, null, null, null, 8]
 *    Output: 15
 *    Explanation: The deepest leaves have values 7 and 8.
 *    Their sum is 7 + 8 = 15. The leaf with value 5 is shallower.
 *
 * 2. root = [6, 7, 8, 2, 7, 1, 3, 9, null, 1, 4, null, null, null, 5]
 *    Output: 19
 *    Explanation: The deepest leaves have values 9, 1, 4 and 5.
 *    Their sum is 9 + 1 + 4 + 5 = 19.
 *
 * 3. root = [42]
 *    Output: 42
 *    Explanation: The root is the only leaf in the tree.
 *
 * Constraints:
 * - 1 <= number of nodes <= 10000
 * - 1 <= Node.val <= 100
 * - No additional input preservation requirement is specified.
 * - Test fixture lists below contain at most 20 elements each.
 */

class TreeNode(
    val `val`: Int,
    var left: TreeNode? = null,
    var right: TreeNode? = null
)

fun solve(root: TreeNode?): Int {
    return helper(root).first
}

private fun helper(node: TreeNode?): Pair<Int, Int> {
    if (node == null) return 0 to 0
    if (node.left == null && node.right == null) return node.`val` to 1
    
    val left = helper(node.left)
    val right = helper(node.right)

    return when {
        left.second > right.second -> (left.first to left.second + 1)
        left.second < right.second -> (right.first to right.second + 1)
        else -> (left.first + right.first) to right.second + 1
    }
}

private data class TestCase(
    val name: String,
    val values: List<Int?>,
    val expected: Int
)

private fun buildTree(values: List<Int?>): TreeNode {
    val root = TreeNode(requireNotNull(values.first()))
    val parents = java.util.ArrayDeque<TreeNode>()
    parents.addLast(root)
    var index = 1

    while (index < values.size) {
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
            "Deepest leaves on opposite sides",
            listOf(1, 2, 3, 4, 5, null, 6, 7, null, null, null, null, 8),
            15
        ),
        TestCase(
            "Four deepest leaves in a sparse tree",
            listOf(6, 7, 8, 2, 7, 1, 3, 9, null, 1, 4, null, null, null, 5),
            19
        ),
        TestCase(
            "Single node with minimum value",
            listOf(1),
            1
        ),
        TestCase(
            "Single node with maximum value",
            listOf(100),
            100
        ),
        TestCase(
            "Two leaf children with different values",
            listOf(90, 12, 34),
            46
        ),
        TestCase(
            "Left-only chain",
            listOf(10, 20, null, 30, null, 40, null, 50),
            50
        ),
        TestCase(
            "Right-only chain",
            listOf(100, null, 80, null, 60, null, 40, null, 1),
            1
        ),
        TestCase(
            "Large shallow leaf and smaller deepest siblings",
            listOf(9, 100, 8, null, null, 2, 3),
            5
        ),
        TestCase(
            "Only the left subtree contains deepest leaves",
            listOf(10, 20, 90, 30, 40, 80, 70, 5, 6, null, 7),
            18
        ),
        TestCase(
            "Equal values at every depth",
            listOf(7, 7, 7, 7, 7, 7, 7),
            28
        ),
        TestCase(
            "Complete tree with eight maximum-value leaves",
            listOf(1, 2, 3, 4, 5, 6, 7, 100, 100, 100, 100, 100, 100, 100, 100),
            800
        ),
        TestCase(
            "Single deepest leaf beneath alternating children",
            listOf(8, 4, 20, null, 6, 15, 25, 3, null, null, null, null, null, null, 11),
            11
        ),
        TestCase(
            "Repeated deepest values under different parents",
            listOf(50, 10, 20, 5, null, 5, 9),
            19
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
        println("Input: root = ${test.values.joinToString(prefix = "[", postfix = "]", limit = 20)}")
        println("Expected: ${test.expected}")

        val outcome = try {
            val actual = solve(buildTree(test.values))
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
