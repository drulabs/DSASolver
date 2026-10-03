/*
Problem: Binary Tree Longest Consecutive Sequence II

Given the root of a binary tree, return the length of the longest
consecutive path.

A consecutive path:
- Uses connected parent-child edges.
- May move from a child to its parent and then to another child.
- Must increase by exactly 1 at every step OR decrease by exactly 1
  at every step when read from one endpoint to the other.
- May start and end at any nodes.
- Cannot reuse a node.

Constraints:
- 0 <= number of nodes <= 30_000
- -30_000 <= node.`val` <= 30_000
*/

class TreeNode(var `val`: Int) {
    var left: TreeNode? = null
    var right: TreeNode? = null
}

data class Result(
    val longest: Int = 0,
    val incGain: Int = 0,
    val decGain: Int = 0
)

class Solution {
    val INVALID = -30009
    fun longestConsecutive(root: TreeNode?): Int {
        return helper(root).longest
    }

    private fun helper(node: TreeNode?): Result {
        if (node == null) return Result()
        if (node.left == null && node.right == null) return Result(1, 1, 1)

        val left = helper(node.left)
        val right = helper(node.right)

        val leftVal = node.left?.`val` ?: INVALID
        val rightVal = node.right?.`val` ?: INVALID

        val incGainLeft = if (node.`val` == leftVal + 1) left.incGain + 1 else 1
        val decGainLeft = if (node.`val` + 1 == leftVal) left.decGain + 1 else 1
        val incGainRight = if (node.`val` == rightVal + 1) right.incGain + 1 else 1
        val decGainRight = if (node.`val` + 1 == rightVal) right.decGain + 1 else 1

        val longest = maxOf(
            left.longest,
            right.longest,
            incGainLeft + decGainRight - 1,
            incGainRight + decGainLeft - 1,
        )

        return Result(
            longest,
            maxOf(incGainLeft, incGainRight),
            maxOf(decGainLeft, decGainRight)
        )
    }
}

private data class TestCase(
    val root: TreeNode?,
    val expected: Int
)

fun main() {
    val tests = mutableListOf<TestCase>()

    // ------------------------------------------------------------
    // Test 1
    //
    //         2
    //        / \
    //       1   3
    //
    // Longest:
    // 1 -> 2 -> 3
    //
    // expected = 3
    // ------------------------------------------------------------
    run {
        val root = TreeNode(2)
        root.left = TreeNode(1)
        root.right = TreeNode(3)

        tests += TestCase(root, 3)
    }

    // ------------------------------------------------------------
    // Test 2
    //
    //           3
    //          / \
    //         2   4
    //        /     \
    //       1       5
    //
    // Longest:
    // 1 -> 2 -> 3 -> 4 -> 5
    //
    // expected = 5
    // ------------------------------------------------------------
    run {
        val root = TreeNode(3)

        root.left = TreeNode(2)
        root.left!!.left = TreeNode(1)

        root.right = TreeNode(4)
        root.right!!.right = TreeNode(5)

        tests += TestCase(root, 5)
    }

    // ------------------------------------------------------------
    // Test 3
    //
    //          5
    //         / \
    //        4   4
    //       /     \
    //      3       3
    //
    // You cannot combine both sides:
    //
    // 3 -> 4 -> 5 -> 4 -> 3
    //
    // is NOT monotonic consecutive.
    //
    // Best:
    // 5 -> 4 -> 3
    //
    // expected = 3
    // ------------------------------------------------------------
    run {
        val root = TreeNode(5)

        root.left = TreeNode(4)
        root.left!!.left = TreeNode(3)

        root.right = TreeNode(4)
        root.right!!.right = TreeNode(3)

        tests += TestCase(root, 3)
    }

    // ------------------------------------------------------------
    // Test 4
    //
    //            8
    //           / \
    //          7   9
    //         /     \
    //        6       10
    //       /          \
    //      5            11
    //
    // Longest:
    // 5 -> 6 -> 7 -> 8 -> 9 -> 10 -> 11
    //
    // expected = 7
    // ------------------------------------------------------------
    run {
        val root = TreeNode(8)

        root.left = TreeNode(7)
        root.left!!.left = TreeNode(6)
        root.left!!.left!!.left = TreeNode(5)

        root.right = TreeNode(9)
        root.right!!.right = TreeNode(10)
        root.right!!.right!!.right = TreeNode(11)

        tests += TestCase(root, 7)
    }

    // ------------------------------------------------------------
    // Test 5
    //
    //          10
    //         /  \
    //        9    20
    //       /    /  \
    //      8    19  21
    //     /
    //    7
    //
    // Best:
    // 10 -> 9 -> 8 -> 7
    //
    // expected = 4
    // ------------------------------------------------------------
    run {
        val root = TreeNode(10)

        root.left = TreeNode(9)
        root.left!!.left = TreeNode(8)
        root.left!!.left!!.left = TreeNode(7)

        root.right = TreeNode(20)
        root.right!!.left = TreeNode(19)
        root.right!!.right = TreeNode(21)

        tests += TestCase(root, 4)
    }

    // ------------------------------------------------------------
    // Test 6
    //
    //        1
    //       /
    //      2
    //     /
    //    3
    //   /
    //  4
    //
    // Longest:
    // 1 -> 2 -> 3 -> 4
    //
    // expected = 4
    // ------------------------------------------------------------
    run {
        val root = TreeNode(1)
        root.left = TreeNode(2)
        root.left!!.left = TreeNode(3)
        root.left!!.left!!.left = TreeNode(4)

        tests += TestCase(root, 4)
    }

    // ------------------------------------------------------------
    // Test 7
    //
    //          5
    //         / \
    //        3   8
    //       /   / \
    //      2   7   10
    //
    // Valid fragments:
    // 2 -> 3
    // 7 -> 8
    //
    // expected = 2
    // ------------------------------------------------------------
    run {
        val root = TreeNode(5)

        root.left = TreeNode(3)
        root.left!!.left = TreeNode(2)

        root.right = TreeNode(8)
        root.right!!.left = TreeNode(7)
        root.right!!.right = TreeNode(10)

        tests += TestCase(root, 2)
    }

    // ------------------------------------------------------------
    // Test 8
    //
    // Single node
    //
    // expected = 1
    // ------------------------------------------------------------
    tests += TestCase(
        TreeNode(42),
        1
    )

    // ------------------------------------------------------------
    // Test 9
    //
    // Empty tree
    //
    // expected = 0
    // ------------------------------------------------------------
    tests += TestCase(
        null,
        0
    )

    tests.forEachIndexed { index, test ->
        val actual = Solution().longestConsecutive(test.root)

        println(
            "Test ${index + 1}: " +
                if (actual == test.expected)
                    "PASS"
                else
                    "FAIL (expected=${test.expected}, actual=$actual)"
        )
    }
}
