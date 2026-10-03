/*
LeetCode 863 - All Nodes Distance K in Binary Tree

Given the root of a binary tree, a target node, and an integer k,
return the values of all nodes that have distance k from the target node.

The answer may be returned in any order.

Constraints:
- Number of nodes: 1..500
- 0 <= Node.val <= 500
- All Node.val values are unique
- target is guaranteed to exist in the tree
- 0 <= k <= 1000
*/

class TreeNode(var value: Int) {
    var left: TreeNode? = null
    var right: TreeNode? = null
}

fun solve(root: TreeNode?, target: TreeNode?, k: Int): List<Int> {
    val path = mutableListOf<Pair<TreeNode, Int>>()
    getPath(root, target, path)
    val result = mutableListOf<Int>()

    for (i in 0 until path.size) {
        val (node, depth) = path[i]
        val ignore = if (i > 0) path[i - 1].first else null
        val nodesAtKDistance = getNodesAtDepthK(node, k - i, ignore)
        result.addAll(nodesAtKDistance)
    }

    return result
}

fun getNodesAtDepthK(
    root: TreeNode?, 
    k: Int, 
    ignore: TreeNode? = null
): List<Int> {
    if (root == null || root == ignore || k < 0) return emptyList()

    val result = mutableListOf<Int>()

    fun dfs(node: TreeNode?, currentDepth: Int) {
        // Treat ignore node as null or non existent
        if (node == null || node == ignore) return

        if (currentDepth == k) {
            result.add(node.value)
            return // no need to explore depth > k
        }

        dfs(node.left, currentDepth + 1)
        dfs(node.right, currentDepth + 1)
    }

    dfs(root, 0)
    return result
}

private fun getPath(root: TreeNode?, target: TreeNode?, path: MutableList<Pair<TreeNode, Int>>, depth: Int = 0): TreeNode? {
    if (root == null || root == target) return root?.also { path.add(it to depth) }

    val left = getPath(root.left, target, path, depth + 1)
    val right = getPath(root.right, target, path, depth + 1)

    if (left != null || right != null) {
        path.add(root to depth)
        return root
    }
    return null
}

private fun check(
    name: String,
    actual: List<Int>,
    expected: List<Int>
) {
    val passed = actual.sorted() == expected.sorted()

    println(
        "$name: ${if (passed) "PASS" else "FAIL"} " +
            "| expected=${expected.sorted()} actual=${actual.sorted()}"
    )
}

fun main() {

    // ------------------------------------------------------------
    // Test 1
    //
    //              3
    //            /   \
    //           5     1
    //          / \   / \
    //         6   2 0   8
    //            / \
    //           7   4
    //
    // target = 5, k = 2
    //
    // Nodes:
    // 5 -> 6          distance 1
    // 5 -> 2          distance 1
    // 5 -> 3          distance 1
    //
    // Distance 2:
    // 7, 4, 1
    //
    // expected = [7, 4, 1]
    // ------------------------------------------------------------
    run {
        val root = TreeNode(3)

        val n5 = TreeNode(5)
        val n1 = TreeNode(1)

        val n7 = TreeNode(7)

        root.left = n5
        root.right = n1

        n5.left = TreeNode(6)
        n5.right = TreeNode(2)

        n5.right!!.left = n7
        n5.right!!.right = TreeNode(4)

        n1.left = TreeNode(0)
        n1.right = TreeNode(8)

        check(
            "Test 1",
            solve(root, n5, 2),
            listOf(7, 4, 1)
        )
    }

    // ------------------------------------------------------------
    // Test 2
    //
    //          1
    //         / \
    //        2   3
    //
    // target = 1, k = 1
    //
    // expected = [2, 3]
    // ------------------------------------------------------------
    run {
        val root = TreeNode(1)
        val n2 = TreeNode(2)
        val n3 = TreeNode(3)

        root.left = n2
        root.right = n3

        check(
            "Test 2",
            solve(root, root, 1),
            listOf(2, 3)
        )
    }

    // ------------------------------------------------------------
    // Test 3
    //
    //          1
    //         /
    //        2
    //       /
    //      3
    //     /
    //    4
    //
    // target = 3, k = 2
    //
    // 3 -> 2 -> 1
    //
    // expected = [1]
    // ------------------------------------------------------------
    run {
        val root = TreeNode(1)
        val n2 = TreeNode(2)
        val n3 = TreeNode(3)
        val n4 = TreeNode(4)

        root.left = n2
        n2.left = n3
        n3.left = n4

        check(
            "Test 3",
            solve(root, n3, 2),
            listOf(1)
        )
    }

    // ------------------------------------------------------------
    // Test 4
    //
    //          10
    //         /  \
    //        5    15
    //
    // target = 5, k = 0
    //
    // Distance zero means the target itself.
    //
    // expected = [5]
    // ------------------------------------------------------------
    run {
        val root = TreeNode(10)
        val n5 = TreeNode(5)

        root.left = n5
        root.right = TreeNode(15)

        check(
            "Test 4",
            solve(root, n5, 0),
            listOf(5)
        )
    }

    // ------------------------------------------------------------
    // Test 5
    //
    //          1
    //         / \
    //        2   3
    //
    // target = 2, k = 10
    //
    // No node exists that far away.
    //
    // expected = []
    // ------------------------------------------------------------
    run {
        val root = TreeNode(1)
        val n2 = TreeNode(2)

        root.left = n2
        root.right = TreeNode(3)

        check(
            "Test 5",
            solve(root, n2, 10),
            emptyList()
        )
    }

    // ------------------------------------------------------------
    // Test 6
    //
    //                         10
    //                      /      \
    //                    5          15
    //                  /   \      /    \
    //                 3     7    13     18
    //                / \   / \   / \    / \
    //               2   4 6   8 12 14 17 20
    //              /               \
    //             1                16
    //
    // target = 7
    // k = 3
    //
    // Distance 1:
    // 6, 8, 5
    //
    // Distance 2:
    // 3, 10
    //
    // Distance 3:
    // 2, 4, 15
    //
    // expected = [2, 4, 15]
    // ------------------------------------------------------------
    run {
        val root = TreeNode(10)

        val n5 = TreeNode(5)
        val n15 = TreeNode(15)

        val n3 = TreeNode(3)
        val n7 = TreeNode(7)

        val n13 = TreeNode(13)
        val n18 = TreeNode(18)

        val n2 = TreeNode(2)
        val n4 = TreeNode(4)
        val n6 = TreeNode(6)
        val n8 = TreeNode(8)

        val n12 = TreeNode(12)
        val n14 = TreeNode(14)
        val n17 = TreeNode(17)
        val n20 = TreeNode(20)

        val n1 = TreeNode(1)
        val n16 = TreeNode(16)

        root.left = n5
        root.right = n15

        n5.left = n3
        n5.right = n7

        n15.left = n13
        n15.right = n18

        n3.left = n2
        n3.right = n4

        n7.left = n6
        n7.right = n8

        n13.left = n12
        n13.right = n14

        n18.left = n17
        n18.right = n20

        n2.left = n1
        n14.right = n16

        check(
            "Test 6",
            solve(root, n7, 3),
            listOf(2, 4, 15)
        )
    }
}
