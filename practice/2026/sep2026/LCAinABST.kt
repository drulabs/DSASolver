/*
 * Daily DSA Drill — Lowest Common Ancestor of a Binary Search Tree
 *
 * Given the root of a Binary Search Tree and two nodes `p` and `q`,
 * return their lowest common ancestor (LCA).
 *
 * The lowest common ancestor is the lowest node in the tree that has
 * both `p` and `q` as descendants. A node may be a descendant of itself.
 *
 * Input:
 *   root: TreeNode? — root of the BST
 *   p: TreeNode     — first target node
 *   q: TreeNode     — second target node
 *
 * Output:
 *   TreeNode? — the lowest common ancestor of p and q
 *
 * Constraints:
 *   2 <= number of nodes <= 100_000
 *   All node values are unique.
 *   p and q are guaranteed to exist in the tree.
 *   The input tree satisfies BST ordering rules.
 */

class TreeNode(
    val `val`: Int,
    var left: TreeNode? = null,
    var right: TreeNode? = null
)

fun solve(root: TreeNode?, p: TreeNode, q: TreeNode): TreeNode? {
    if (root == null) return root

    return when {
        root.`val` > p.`val` && root.`val` > q.`val` -> solve(root.left, p, q)
        root.`val` < p.`val` && root.`val` < q.`val` -> solve(root.right, p, q)
        else -> root
    }
}

// fun solve(root: TreeNode?, p: TreeNode, q: TreeNode): TreeNode? {
//     if (root == null || root == p || root == q) return root

//     val left = solve(root.left, p, q)
//     val right = solve(root.right, p, q)

//     return if (left != null && right != null)
//         root
//     else left ?: right
// }

fun buildTree(): TreeNode {
    /*
     *          6
     *        /   \
     *       2     8
     *      / \   / \
     *     0   4 7   9
     *        / \
     *       3   5
     */

    val root = TreeNode(6)

    root.left = TreeNode(2)
    root.right = TreeNode(8)

    root.left!!.left = TreeNode(0)
    root.left!!.right = TreeNode(4)

    root.left!!.right!!.left = TreeNode(3)
    root.left!!.right!!.right = TreeNode(5)

    root.right!!.left = TreeNode(7)
    root.right!!.right = TreeNode(9)

    return root
}

fun find(root: TreeNode?, value: Int): TreeNode? {
    if (root == null) return null
    if (root.`val` == value) return root

    return find(root.left, value) ?: find(root.right, value)
}

data class TestCase(
    val pValue: Int,
    val qValue: Int,
    val expected: Int
)

fun main() {
    val tests = listOf(
        TestCase(
            pValue = 2,
            qValue = 8,
            expected = 6
        ),
        TestCase(
            pValue = 2,
            qValue = 4,
            expected = 2
        ),
        TestCase(
            pValue = 3,
            qValue = 5,
            expected = 4
        ),
        TestCase(
            pValue = 0,
            qValue = 5,
            expected = 2
        ),
        TestCase(
            pValue = 7,
            qValue = 9,
            expected = 8
        ),
        TestCase(
            pValue = 3,
            qValue = 9,
            expected = 6
        ),
        TestCase(
            pValue = 6,
            qValue = 9,
            expected = 6
        )
    )

    tests.forEachIndexed { index, test ->
        val root = buildTree()
        val p = find(root, test.pValue)!!
        val q = find(root, test.qValue)!!

        val actual = solve(root, p, q)?.`val`
        val passed = actual == test.expected

        if (passed) {
            println(
                "Test ${index + 1}: PASS ✅ | " +
                    "expected=${test.expected}, actual=$actual"
            )
        } else {
            println(
                "Test ${index + 1}: FAIL ❌ | " +
                    "expected=${test.expected}, actual=$actual"
            )
        }
    }
}