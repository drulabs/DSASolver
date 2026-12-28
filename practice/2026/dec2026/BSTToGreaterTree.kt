/*
 * Dated: Dec-25, 2026
 *
 * Problem: Convert BST to Greater Tree (LC 538)
 * Difficulty: Medium
 *
 * Given the root of a Binary Search Tree, convert it to a Greater Tree.
 *
 * Every node's new value must be its original value plus the sum of all
 * original values in the BST that are greater than it.
 *
 * Update the values in place and return the root. The shape of the tree
 * must not change. All values in the original BST are unique.
 * Trees are written in level order, with null for a missing child.
 *
 * Examples:
 *
 * 1. root = [5, 2, 13]
 *    Output: [18, 20, 13]
 *
 *    Input:           Output:
 *        5                18
 *       / \              /  \
 *      2  13            20  13
 *
 *    Explanation: 13 has nothing greater. 5 becomes 5 + 13 = 18.
 *    2 becomes 2 + 5 + 13 = 20.
 *
 * 2. root = [4, 1, 6, 0, 2, 5, 7, null, null, null, 3, null, null, null, 8]
 *    Output: [30, 36, 21, 36, 35, 26, 15, null, null, null, 33, null, null, null, 8]
 *
 *    Input:                 Output:
 *           4                       30
 *         /   \                   /    \
 *        1     6                 36     21
 *       / \   / \               / \    / \
 *      0   2 5   7             36  35  26 15
 *           \     \                \       \
 *            3     8               33       8
 *
 *    Explanation: For example, 6 becomes 6 + 7 + 8 = 21, and
 *    4 becomes 4 + 5 + 6 + 7 + 8 = 30.
 *
 * 3. root = [0, null, 1]
 *    Output: [1, null, 1]
 *
 *    Input:           Output:
 *      0                1
 *       \                \
 *        1                1
 *
 *    Explanation: 0 becomes 0 + 1 = 1. 1 has nothing greater.
 *
 * Constraints:
 * - 0 <= number of nodes <= 10000
 * - -10000 <= Node.value <= 10000
 * - Each test list contains at most 20 elements.
 *
 * Target: O(n) time. Reuse the existing nodes instead of creating a
 * new tree.
 */

class TreeNode(
    var value: Int,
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

fun toLevelOrder(root: TreeNode?): List<Int?> {
    val result = mutableListOf<Int?>()
    val queue = ArrayDeque<TreeNode?>()
    queue.addLast(root)

    while (queue.isNotEmpty()) {
        val node = queue.removeFirst()
        result.add(node?.value)
        if (node != null) {
            queue.addLast(node.left)
            queue.addLast(node.right)
        }
    }

    return result.dropLastWhile { it == null }
}

fun convertBST(root: TreeNode?): TreeNode? {
    if (root == null) return null

    helper(root)
    return root
}

fun helper(node: TreeNode?, greaterSum: Int = 0): Int {
    if (node == null) return greaterSum

    val sumAfterRight = helper(node.right, greaterSum)
    node.value += sumAfterRight
    return helper(node.left, node.value)
}

fun main() {
    fun test(
        name: String,
        values: List<Int?>,
        expected: List<Int?>
    ) {
        val root = buildTree(values)
        val result = convertBST(root)
        val actual = toLevelOrder(result)
        val sameRoot = result === root
        val passed = actual == expected && sameRoot

        println("${if (passed) "PASS ✅" else "FAIL ❌"}: $name")
        println("Expected: $expected")
        println("Actual:   $actual")
        println("Original root reused: $sameRoot")
        println()
    }

    // Standard test cases
    test("Three nodes", listOf(5, 2, 13), listOf(18, 20, 13))
    test(
        "Larger tree",
        listOf(4, 1, 6, 0, 2, 5, 7, null, null, null, 3, null, null, null, 8),
        listOf(30, 36, 21, 36, 35, 26, 15, null, null, null, 33, null, null, null, 8)
    )

    // Additional test cases
    test("Balanced tree", listOf(4, 2, 6, 1, 3, 5, 7), listOf(22, 27, 13, 28, 25, 18, 7))
    test("Left subtree has a right child", listOf(5, 1, null, null, 3), listOf(5, 9, null, null, 8))

    // Edge cases
    test("Right-skewed tree", listOf(1, null, 2, null, 3), listOf(6, null, 5, null, 3))
    test("Left-skewed tree", listOf(3, 2, null, 1), listOf(3, 5, null, 6))
    test("Negative values", listOf(-2, -3, -1), listOf(-3, -6, -1))
    test("Contains zero", listOf(0, null, 1), listOf(1, null, 1))

    // Boundary cases
    test("Empty tree", emptyList(), emptyList())
    test("Single node", listOf(7), listOf(7))
}
