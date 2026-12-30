/*
 * Dated: Dec-28, 2026
 *
 * Problem: Maximum Width of Binary Tree (LC 662)
 * Difficulty: Medium
 *
 * Given the root of a binary tree, return the maximum width among all of
 * its levels.
 *
 * The width of a level is the number of positions from its leftmost
 * non-null node to its rightmost non-null node, inclusive. Missing nodes
 * between them count, as if the tree were a complete binary tree down to
 * that level.
 *
 * Additional rules and clarifications:
 * - Missing positions before the leftmost or after the rightmost node of
 *   a level do not count.
 * - The answer fits in a 32-bit signed integer.
 * - Trees below are written in level order, with null for a missing child.
 *   Children of a null entry are not listed.
 *
 * Examples:
 *
 * 1. root = [1, 3, 2, 5, 3, null, 9]
 *    Output: 4
 *    Explanation: The third level is 5, 3, null, 9.
 *
 * 2. root = [1, 3, 2, 5, null, null, 9, 6, null, 7]
 *    Output: 7
 *    Explanation: On the fourth level, 6 and 7 are 7 positions apart,
 *    counting both ends.
 *
 * 3. root = [1, 3, 2, 5]
 *    Output: 2
 *    Explanation: The second level is 3, 2.
 *
 * Constraints:
 * - 1 <= number of nodes <= 3000
 * - -100 <= Node.value <= 100
 * - Each test array/list contains at most 20 elements.
 *
 * Target: O(n) time.
 */

class TreeNode(
    var value: Int,
    var left: TreeNode? = null,
    var right: TreeNode? = null
)

fun widthOfBinaryTree(root: TreeNode?): Int {
    if (root == null) return 0

    val q = ArrayDeque<Pair<TreeNode, Int>>()
    q.addLast(root to 0)
    var maxWidth = 1

    while (q.isNotEmpty()) {
        val size = q.size
        val firstPos = q.first().second
        var dMin = Int.MAX_VALUE
        var dMax = Int.MIN_VALUE
        repeat(size) {
            val (node, pos) = q.removeFirst()
            val relativePos = pos - firstPos
            node.left?.let { q.addLast(it to (2*relativePos + 1)) }
            node.right?.let { q.addLast(it to (2*relativePos + 2)) }
            dMin = minOf(dMin, relativePos)
            dMax = maxOf(dMax, relativePos)
        }
        maxWidth = maxOf(maxWidth, dMax - dMin + 1)
    }

    return maxWidth
}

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

fun main() {
    fun test(
        name: String,
        values: List<Int?>,
        expected: Int
    ) {
        val result = runCatching { widthOfBinaryTree(buildTree(values)) }
        val passed = result.getOrNull() == expected

        println("${if (passed) "PASS ✅" else "FAIL ❌"}: $name")
        println("Input:    $values")
        println("Expected: $expected")
        println("Actual:   ${result.fold({ it.toString() }, { it.toString() })}")
        println()
    }

    // Standard test cases
    test("Gap inside the last level", listOf(1, 3, 2, 5, 3, null, 9), 4)
    test("Widely separated nodes", listOf(1, 3, 2, 5, null, null, 9, 6, null, 7), 7)
    test("Widest level is the second", listOf(1, 3, 2, 5), 2)

    // Additional test cases
    test("Complete tree", listOf(1, 2, 3, 4, 5, 6, 7), 4)
    test("Only inner grandchildren", listOf(1, 2, 3, null, 4, 5), 2)
    test("Only outer grandchildren", listOf(1, 2, 3, 4, null, null, 5), 4)
    test("Outer chains", listOf(1, 2, 3, 4, null, null, 5, 6, null, null, 7), 8)

    // Edge cases
    test("Left-skewed tree", listOf(1, 2, null, 3, null, 4), 1)
    test("Right-skewed tree", listOf(1, null, 2, null, 3, null, 4), 1)
    test("Negative and duplicate values", listOf(-100, -100, -100), 2)

    // Boundary cases
    test("Single node", listOf(1), 1)
}
