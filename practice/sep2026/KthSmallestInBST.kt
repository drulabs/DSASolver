/*
Dated: Sept-26, 2026

Kth Smallest Element in a BST

Given the root of a Binary Search Tree (BST) and an integer k,
return the k-th smallest value in the tree.

k is 1-indexed:
- k = 1 means the smallest value.
- k = 2 means the second smallest value.
- and so on.

All node values are unique, and k is guaranteed to be valid.

Input:
- root: root node of a BST
- k: position of the desired value

Output:
- The k-th smallest value in the BST.

Constraints:
- 1 <= number of nodes <= 10_000
- 1 <= k <= number of nodes
- -10_000 <= node value <= 10_000
- All values are unique.
*/

class TreeNode(
    val value: Int,
    var left: TreeNode? = null,
    var right: TreeNode? = null
)

fun solve(root: TreeNode?, k: Int): Int {
    if (root == null) return -1

    var counter = 0
    var current: TreeNode? = root
    val stack = ArrayDeque<TreeNode>()

    while (current != null || stack.isNotEmpty()) {
        while (current != null) {
            stack.addLast(current)
            current = current.left
        }
        current = stack.removeLast()
        counter++
        if (counter == k) {
            return current.value
        }

        current = current.right
    }

    return -1
}

fun main() {

    fun test(
        name: String,
        root: TreeNode?,
        k: Int,
        expected: Int
    ) {
        val actual = solve(root, k)

        println("$name: ${if (actual == expected) "PASS ✅" else "FAIL ❌"}")
        println("--------------------------------------")
        println("  k        = $k")
        println("  expected = $expected")
        println("  actual   = $actual")
        println("--------------------------------------")
    }

    /*
             5
            / \
           3   7
          / \ / \
         2  4 6  9
        /
       1
    */
    val tree1 = TreeNode(
        5,
        TreeNode(
            3,
            TreeNode(2, TreeNode(1)),
            TreeNode(4)
        ),
        TreeNode(
            7,
            TreeNode(6),
            TreeNode(9)
        )
    )

    test(
        "Middle element",
        tree1,
        4,
        4
    )

    test(
        "Smallest element",
        tree1,
        1,
        1
    )

    test(
        "Largest element",
        tree1,
        8,
        9
    )

    /*
        10
          \
           20
             \
              30
                \
                 40
    */
    val rightSkewed = TreeNode(
        10,
        right = TreeNode(
            20,
            right = TreeNode(
                30,
                right = TreeNode(40)
            )
        )
    )

    test(
        "Right-skewed tree",
        rightSkewed,
        3,
        30
    )

    /*
              40
             /
            30
           /
          20
         /
        10
    */
    val leftSkewed = TreeNode(
        40,
        TreeNode(
            30,
            TreeNode(
                20,
                TreeNode(10)
            )
        )
    )

    test(
        "Left-skewed tree",
        leftSkewed,
        2,
        20
    )

    /*
            0
           / \
         -10  8
         /   / \
       -20  3  15
    */
    val negativeTree = TreeNode(
        0,
        TreeNode(
            -10,
            TreeNode(-20)
        ),
        TreeNode(
            8,
            TreeNode(3),
            TreeNode(15)
        )
    )

    test(
        "Negative values",
        negativeTree,
        3,
        0
    )

    test(
        "Single node",
        TreeNode(42),
        1,
        42
    )
}