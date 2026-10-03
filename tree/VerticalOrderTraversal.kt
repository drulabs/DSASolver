/*
LeetCode 987 - Vertical Order Traversal of a Binary Tree

Given the root of a binary tree, return its vertical order traversal.

For each node at position (row, col):

- The root is at (0, 0)
- The left child of a node at (row, col) is at (row + 1, col - 1)
- The right child is at (row + 1, col + 1)

Nodes are reported column by column from left to right.

Within the same column:
- Nodes with smaller row come first.
- If two nodes have the same row and column,
  the smaller value comes first.

Constraints:
- Number of nodes: 1..1000
- 0 <= Node.val <= 1000
*/

class TreeNode(var value: Int) {
    var left: TreeNode? = null
    var right: TreeNode? = null
}

fun solve(root: TreeNode?): List<List<Int>> {
    if (root == null) return emptyList()

    val result = mutableMapOf<Int, MutableList<Pair<Int, Int>>>()

    val stack = ArrayDeque<Triple<TreeNode, Int, Int>>()
    var current: Triple<TreeNode, Int, Int>? = Triple(root, 0, 0)

    var minCol = 0
    var maxCol = 0

    while (current != null || stack.isNotEmpty()) {
        while(current != null) {
            val (node, row, col) = current
            result.getOrPut(col) { mutableListOf() }.add(node.value to row)
            stack.addLast(Triple(node, row, col))
            current = node.left?.let {
                Triple(it, row+1, col-1)
            }
            minCol = minOf(minCol, col)
            maxCol = maxOf(maxCol, col)
        }
        val (node, row, col) = stack.removeLast()
        current = node.right?.let {
            Triple(it, row+1, col+1)
        }
    }

    val verticalOrder = mutableListOf<List<Int>>()
    for (i in minCol..maxCol) {
        result[i]?.let { nodeList ->
            verticalOrder.add(
                nodeList.sortedWith(compareBy({ it.second }, { it.first }))
                    .map { it.first }
            ) 
        }
    }

    return verticalOrder
}

private fun check(
    name: String,
    actual: List<List<Int>>,
    expected: List<List<Int>>
) {
    val passed = actual == expected

    println(
        "$name: ${if (passed) "PASS [🔥✅]" else "FAIL [😭❌]"} " +
            "| expected=$expected actual=$actual"
    )
}

fun main() {

    // ------------------------------------------------------------
    // Test 1
    //
    //           3
    //          / \
    //         9   20
    //            /  \
    //           15   7
    //
    // Coordinates:
    //
    // 3  -> (0, 0)
    // 9  -> (1,-1)
    // 20 -> (1, 1)
    // 15 -> (2, 0)
    // 7  -> (2, 2)
    //
    // Columns:
    //
    // -1 -> [9]
    //  0 -> [3, 15]
    //  1 -> [20]
    //  2 -> [7]
    //
    // expected = [[9], [3,15], [20], [7]]
    // ------------------------------------------------------------
    run {
        val root = TreeNode(3)

        root.left = TreeNode(9)
        root.right = TreeNode(20)

        root.right!!.left = TreeNode(15)
        root.right!!.right = TreeNode(7)

        check(
            "Test 1",
            solve(root),
            listOf(
                listOf(9),
                listOf(3, 15),
                listOf(20),
                listOf(7)
            )
        )
    }

    // ------------------------------------------------------------
    // Test 2
    //
    //              1
    //             / \
    //            2   3
    //           / \ / \
    //          4  6 5  7
    //
    // Nodes 6 and 5 both land at:
    //
    // row = 2
    // col = 0
    //
    // Therefore value decides their order:
    //
    // 5 before 6
    //
    // expected =
    //
    // [
    //   [4],
    //   [2],
    //   [1,5,6],
    //   [3],
    //   [7]
    // ]
    // ------------------------------------------------------------
    run {
        val root = TreeNode(1)

        root.left = TreeNode(2)
        root.right = TreeNode(3)

        root.left!!.left = TreeNode(4)
        root.left!!.right = TreeNode(6)

        root.right!!.left = TreeNode(5)
        root.right!!.right = TreeNode(7)

        check(
            "Test 2",
            solve(root),
            listOf(
                listOf(4),
                listOf(2),
                listOf(1, 5, 6),
                listOf(3),
                listOf(7)
            )
        )
    }

    // ------------------------------------------------------------
    // Test 3
    //
    //              10
    //             /  \
    //            5    15
    //             \   /
    //              8 12
    //
    // Both 8 and 12 are at:
    //
    // row = 2
    // col = 0
    //
    // Value order => 8, 12
    //
    // expected =
    //
    // [
    //   [5],
    //   [10,8,12],
    //   [15]
    // ]
    // ------------------------------------------------------------
    run {
        val root = TreeNode(10)

        root.left = TreeNode(5)
        root.right = TreeNode(15)

        root.left!!.right = TreeNode(8)
        root.right!!.left = TreeNode(12)

        check(
            "Test 3",
            solve(root),
            listOf(
                listOf(5),
                listOf(10, 8, 12),
                listOf(15)
            )
        )
    }

    // ------------------------------------------------------------
    // Test 4
    //
    //       42
    //
    // expected = [[42]]
    // ------------------------------------------------------------
    run {
        val root = TreeNode(42)

        check(
            "Test 4",
            solve(root),
            listOf(
                listOf(42)
            )
        )
    }

    // ------------------------------------------------------------
    // Test 5
    //
    //              1
    //             /
    //            2
    //           /
    //          3
    //         /
    //        4
    //
    // Every node belongs to a different column.
    //
    // expected =
    //
    // [
    //   [4],
    //   [3],
    //   [2],
    //   [1]
    // ]
    // ------------------------------------------------------------
    run {
        val root = TreeNode(1)

        root.left = TreeNode(2)
        root.left!!.left = TreeNode(3)
        root.left!!.left!!.left = TreeNode(4)

        check(
            "Test 5",
            solve(root),
            listOf(
                listOf(4),
                listOf(3),
                listOf(2),
                listOf(1)
            )
        )
    }
}
