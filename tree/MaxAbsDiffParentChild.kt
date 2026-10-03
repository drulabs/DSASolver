/**
 * Maximum Difference Between Node and Ancestor
 *
 * Given the root of a binary tree, find the maximum value of
 * |a.value - b.value| over all pairs of nodes (a, b) such that
 * a is an ancestor of b.
 *
 * A node is considered an ancestor of itself only if explicitly stated;
 * for this problem, use distinct ancestor-descendant nodes when comparing.
 *
 * Constraints:
 * - The number of nodes in the tree is in the range [2, 5000].
 * - 0 <= Node.val <= 10^5
 */
import kotlin.math.abs

class TreeNode(var value: Int) {
    var left: TreeNode? = null
    var right: TreeNode? = null
}

private fun solve(root: TreeNode?, min: Int = Int.MAX_VALUE, max: Int = Int.MIN_VALUE): Int {
    return helper(root).third
}

// top down approach
fun dfsMinMax(
    root: TreeNode, 
    min: Int = root.value, 
    max: Int = root.value
): Int {
    val newMin = minOf(root.value, min)
    val newMax = maxOf(root.value, max)
    var maxDiff = newMax - newMin

    root.left?.let {
        maxDiff = maxOf(maxDiff, dfsMinMax(it, newMin, newMax))
    }

    root.right?.let {
        maxDiff = maxOf(maxDiff, dfsMinMax(it, newMin, newMax))
    }

    return maxDiff
}

// bottom up approach
private fun helper(node: TreeNode?): Triple<Int?, Int?, Int> {
    if (node == null) return Triple(null, null, 0)

    val left = helper(node.left)
    val right = helper(node.right)

    val value = node.value
    val min = minOf(left.first ?: value, right.first ?: value, value)
    val max = maxOf(left.second ?: value, right.second ?: value, value)
    val maxDiff = maxOf(abs(value - min), abs (value - max), left.third, right.third)

    return Triple(min, max, maxDiff)
}

// --------------------------------------------------------------------
// Helpers
// --------------------------------------------------------------------

private fun preorder(root: TreeNode?): List<Int> {
    val result = mutableListOf<Int>()

    fun traverse(node: TreeNode?) {
        if (node == null) return

        result += node.value
        traverse(node.left)
        traverse(node.right)
    }

    traverse(root)
    return result
}

private fun countNodes(root: TreeNode?): Int {
    if (root == null) return 0

    return 1 +
        countNodes(root.left) +
        countNodes(root.right)
}

// --------------------------------------------------------------------
// Tests
// --------------------------------------------------------------------

fun main() {

    data class TestCase(
        val root: TreeNode?,
        val expected: Int
    )

    val tests = mutableListOf<TestCase>()

    // ------------------------------------------------------------
    // Test 1
    //
    //           8
    //         /   \
    //        3     10
    //       / \      \
    //      1   6      14
    //         / \     /
    //        4   7   13
    //
    // Maximum ancestor difference:
    // |8 - 1| = 7
    //
    // expected = 7
    // ------------------------------------------------------------
    run {
        val root = TreeNode(8)

        root.left = TreeNode(3)
        root.right = TreeNode(10)

        root.left!!.left = TreeNode(1)
        root.left!!.right = TreeNode(6)

        root.left!!.right!!.left = TreeNode(4)
        root.left!!.right!!.right = TreeNode(7)

        root.right!!.right = TreeNode(14)
        root.right!!.right!!.left = TreeNode(13)

        tests += TestCase(root, 7)
    }

    // ------------------------------------------------------------
    // Test 2
    //
    //           1
    //            \
    //             2
    //              \
    //               0
    //              /
    //             3
    //
    // Maximum ancestor difference:
    // |0 - 3| = 3
    //
    // expected = 3
    // ------------------------------------------------------------
    run {
        val root = TreeNode(1)

        root.right = TreeNode(2)
        root.right!!.right = TreeNode(0)
        root.right!!.right!!.left = TreeNode(3)

        tests += TestCase(root, 3)
    }

    // ------------------------------------------------------------
    // Test 3
    //
    //           10
    //          /  \
    //         5    15
    //        /      \
    //       1        20
    //
    // Maximum ancestor difference:
    // |10 - 1| = 9
    // |10 - 20| = 10
    //
    // expected = 10
    // ------------------------------------------------------------
    run {
        val root = TreeNode(10)

        root.left = TreeNode(5)
        root.right = TreeNode(15)

        root.left!!.left = TreeNode(1)
        root.right!!.right = TreeNode(20)

        tests += TestCase(root, 10)
    }

    // ------------------------------------------------------------
    // Test 4
    //
    //           5
    //          /
    //         4
    //        /
    //       3
    //      /
    //     2
    //    /
    //   1
    //
    // Maximum ancestor difference:
    // |5 - 1| = 4
    //
    // expected = 4
    // ------------------------------------------------------------
    run {
        val root = TreeNode(5)

        root.left = TreeNode(4)
        root.left!!.left = TreeNode(3)
        root.left!!.left!!.left = TreeNode(2)
        root.left!!.left!!.left!!.left = TreeNode(1)

        tests += TestCase(root, 4)
    }

    // ------------------------------------------------------------
    // Test 5
    //
    //           20
    //          /  \
    //         4    30
    //        / \   / \
    //       2  18 25 40
    //          /
    //         6
    //
    // Maximum ancestor difference:
    // |20 - 40| = 20
    //
    // expected = 20
    // ------------------------------------------------------------
    run {
        val root = TreeNode(20)

        root.left = TreeNode(4)
        root.right = TreeNode(30)

        root.left!!.left = TreeNode(2)
        root.left!!.right = TreeNode(18)
        root.left!!.right!!.left = TreeNode(6)

        root.right!!.left = TreeNode(25)
        root.right!!.right = TreeNode(40)

        tests += TestCase(root, 20)
    }

    // ------------------------------------------------------------
    // Test 6
    //
    //           7
    //          / \
    //         7   7
    //        /     \
    //       7       7
    //
    // Every ancestor-descendant difference is 0.
    //
    // expected = 0
    // ------------------------------------------------------------
    run {
        val root = TreeNode(7)

        root.left = TreeNode(7)
        root.right = TreeNode(7)

        root.left!!.left = TreeNode(7)
        root.right!!.right = TreeNode(7)

        tests += TestCase(root, 0)
    }

    tests.forEachIndexed { index, test ->

        val actual = solve(test.root)

        println("----------------------------------")
        println("Test ${index + 1}")
        println("Preorder       : ${preorder(test.root)}")
        println("Node count     : ${countNodes(test.root)}")
        println("Expected       : ${test.expected}")
        println("Actual         : $actual")

        if (actual == test.expected) {
            println("PASS ✅")
        } else {
            println("FAIL ❌")
        }
    }
}