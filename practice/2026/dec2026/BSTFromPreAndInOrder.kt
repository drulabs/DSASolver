/*
 * Dated: Dec-28, 2026
 *
 * Problem: Construct Binary Tree from Preorder and Inorder Traversal (LC 105)
 * Difficulty: Medium
 *
 * Given two integer arrays preorder and inorder, where preorder is the
 * preorder traversal of a binary tree and inorder is the inorder traversal
 * of the same tree, construct the tree and return its root.
 *
 * Additional rules and clarifications:
 * - All values are unique.
 * - The two arrays always describe a valid binary tree.
 * - Do not modify the input arrays.
 * - Trees below are written in level order, with null for a missing child.
 *
 * Examples:
 *
 * 1. preorder = [3, 9, 20, 15, 7], inorder = [9, 3, 15, 20, 7]
 *    Output: [3, 9, 20, null, null, 15, 7]
 *    Explanation: 3 is the root, 9 is its left child, and 20 is its right
 *    child with children 15 and 7.
 *
 * 2. preorder = [1, 2], inorder = [2, 1]
 *    Output: [1, 2]
 *    Explanation: 2 is the left child of 1.
 *
 * 3. preorder = [1, 2], inorder = [1, 2]
 *    Output: [1, null, 2]
 *    Explanation: 2 is the right child of 1.
 *
 * Constraints:
 * - 1 <= preorder.length <= 3000
 * - inorder.length == preorder.length
 * - -3000 <= preorder[i], inorder[i] <= 3000
 * - Each test array/list contains at most 20 elements.
 *
 * Target: O(n) time.
 */

class TreeNode(
    var value: Int,
    var left: TreeNode? = null,
    var right: TreeNode? = null
)

fun buildTree(preorder: IntArray, inorder: IntArray): TreeNode? {
    if (preorder.isEmpty()) return null

    val inOrderIndex = inorder.withIndex().associate { it.value to it.index }

    fun build(
        preorderStart: Int,
        preorderEnd: Int,
        inorderStart: Int,
        inorderEnd: Int,
    ): TreeNode? {
        if (preorderStart > preorderEnd || inorderStart > inorderEnd) {
            return null
        }

        val rootValue = preorder[preorderStart]
        val rootIndex = inOrderIndex[rootValue] ?: error("Invalid input")

        val leftTreeSize = rootIndex - inorderStart

        return TreeNode(rootValue).apply {
            left = build(
                preorderStart + 1,
                preorderStart + leftTreeSize,
                inorderStart,
                rootIndex - 1

            )
            right = build(
                preorderStart + leftTreeSize + 1,
                preorderEnd,
                rootIndex + 1,
                inorderEnd
            )
        }
    }

    return build(
        preorderStart = 0,
        preorderEnd = preorder.lastIndex,
        inorderStart = 0,
        inorderEnd = inorder.lastIndex
    )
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

fun main() {
    fun test(
        name: String,
        preorder: IntArray,
        inorder: IntArray,
        expected: List<Int?>
    ) {
        val preorderInput = preorder.copyOf()
        val inorderInput = inorder.copyOf()
        val result = runCatching { toLevelOrder(buildTree(preorderInput, inorderInput)) }
        val unchanged = preorderInput.contentEquals(preorder) && inorderInput.contentEquals(inorder)
        val passed = result.getOrNull() == expected && unchanged

        println("${if (passed) "PASS ✅" else "FAIL ❌"}: $name")
        println("Input:    preorder = ${preorder.contentToString()}, inorder = ${inorder.contentToString()}")
        println("Expected: $expected")
        println("Actual:   ${result.fold({ it.toString() }, { it.toString() })}")
        println("Inputs unchanged: $unchanged")
        println()
    }

    // Standard test cases
    test(
        "Mixed tree",
        intArrayOf(3, 9, 20, 15, 7),
        intArrayOf(9, 3, 15, 20, 7),
        listOf(3, 9, 20, null, null, 15, 7)
    )
    test("Left child only", intArrayOf(1, 2), intArrayOf(2, 1), listOf(1, 2))
    test("Right child only", intArrayOf(1, 2), intArrayOf(1, 2), listOf(1, null, 2))

    // Additional test cases
    test(
        "Complete tree",
        intArrayOf(1, 2, 4, 5, 3, 6, 7),
        intArrayOf(4, 2, 5, 1, 6, 3, 7),
        listOf(1, 2, 3, 4, 5, 6, 7)
    )
    test(
        "Zigzag shape",
        intArrayOf(1, 2, 3, 4),
        intArrayOf(2, 3, 4, 1),
        listOf(1, 2, null, null, 3, null, 4)
    )

    // Edge cases
    test("Left-skewed tree", intArrayOf(4, 3, 2, 1), intArrayOf(1, 2, 3, 4), listOf(4, 3, null, 2, null, 1))
    test("Right-skewed tree", intArrayOf(1, 2, 3, 4), intArrayOf(1, 2, 3, 4), listOf(1, null, 2, null, 3, null, 4))
    test("Negative values", intArrayOf(-1, -2, -3), intArrayOf(-2, -1, -3), listOf(-1, -2, -3))

    // Boundary cases
    test("Single node", intArrayOf(-1), intArrayOf(-1), listOf(-1))
    test("Extreme values", intArrayOf(3000, -3000), intArrayOf(-3000, 3000), listOf(3000, -3000))
}
