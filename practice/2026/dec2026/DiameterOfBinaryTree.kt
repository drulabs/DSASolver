/*
 * Dated: Dec-25, 2026
 *
 * Problem: Diameter of Binary Tree (LC 543)
 * Difficulty: Easy
 *
 * Given the root of a binary tree, return the length of its diameter.
 *
 * The diameter is the longest path between any two nodes in the tree.
 * The path may or may not pass through the root.
 *
 * Length is measured in edges, not nodes. An empty tree has diameter 0.
 * Trees are written in level order, with null for a missing child.
 *
 * Examples:
 *
 * 1. root = [1, 2, 3, 4, 5]
 *    Output: 3
 *
 *          1
 *         / \
 *        2   3
 *       / \
 *      4   5
 *
 *    Explanation: One longest path is 4 -> 2 -> 1 -> 3, which has 3 edges.
 *
 * 2. root = [1, 2, null, 3, 4, 5, null, null, 6]
 *    Output: 4
 *
 *            1
 *           /
 *          2
 *         / \
 *        3   4
 *       /     \
 *      5       6
 *
 *    Explanation: The longest path is 5 -> 3 -> 2 -> 4 -> 6.
 *    It does not pass through the root.
 *
 * 3. root = [1]
 *    Output: 0
 *
 *      1
 *
 *    Explanation: A single node has no edges.
 *
 * Constraints:
 * - 0 <= number of nodes <= 10000
 * - -100 <= Node.value <= 100
 * - Each test list contains at most 20 elements.
 *
 * Target: O(n) time, visiting each node once.
 */

class TreeNode(
    val value: Int,
    var left: TreeNode? = null,
    var right: TreeNode? = null
)

fun buildTree(values: List<Int?>): TreeNode? {
    val rootValue = values.firstOrNull() ?: return null
    val root = TreeNode(rootValue)
    val queue = ArrayDeque<TreeNode>()
    queue.addLast(root)
    var i = 1

    while (i < values.size) {
        val node = queue.removeFirst()
        values[i++]?.let { value ->
            node.left = TreeNode(value).also { queue.addLast(it) }
        }
        if (i < values.size) {
            values[i++]?.let { value ->
                node.right = TreeNode(value).also { queue.addLast(it) }
            }
        }
    }

    return root
}

fun diameterOfBinaryTree(root: TreeNode?): Int {
    return diameter(root).first
}

private fun diameter(node: TreeNode?): Pair<Int, Int> {
    if (node == null) return 0 to 0

    val left = diameter(node.left)
    val right = diameter(node.right)

    val dia = maxOf(left.first, right.first, left.second + right.second)
    val max = 1 + maxOf(left.second, right.second)

    return dia to max
}

fun main() {
    fun test(
        name: String,
        values: List<Int?>,
        expected: Int
    ) {
        val actual = diameterOfBinaryTree(buildTree(values))
        val passed = actual == expected

        println("${if (passed) "PASS ✅" else "FAIL ❌"}: $name")
        println("Expected: $expected")
        println("Actual:   $actual")
        println()
    }

    // Standard test cases
    test("Path through the root", listOf(1, 2, 3, 4, 5), 3)
    test("Path avoids the root", listOf(1, 2, null, 3, 4, 5, null, null, 6), 4)

    // Additional test cases
    test("Perfect tree", listOf(1, 2, 3, 4, 5, 6, 7), 4)
    test("Deep on both sides", listOf(1, 2, 3, 4, null, 5, 6, 7, null, null, null, null, 8), 6)

    // Edge cases
    test("Right-skewed tree", listOf(1, null, 2, null, 3, null, 4), 3)
    test("Left-skewed tree", listOf(1, 2, null, 3, null, 4), 3)
    test("Duplicate values", listOf(1, 1, 1), 2)

    // Boundary cases
    test("Empty tree", emptyList(), 0)
    test("Single node", listOf(1), 0)
    test("Two nodes", listOf(1, 2), 1)
}
