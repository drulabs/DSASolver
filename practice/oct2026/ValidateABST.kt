/*
 * Dated: Oct-26, 2026
 *
 * Problem: Validate Binary Search Tree (LC 98)
 * Difficulty: Medium
 *
 * Given the root of a binary tree, determine whether it is
 * a valid Binary Search Tree (BST).
 *
 * A valid BST satisfies:
 * - Every node in the left subtree has a value strictly smaller
 *   than the current node.
 * - Every node in the right subtree has a value strictly greater
 *   than the current node.
 * - Both subtrees must also be valid BSTs.
 * - Duplicate values are not allowed.
 *
 * Examples:
 *
 * 1. root = [2, 1, 3]
 *    Output: true
 *    Explanation: 1 < 2 < 3, so the tree is a valid BST.
 *
 * 2. root = [5, 1, 4, null, null, 3, 6]
 *    Output: false
 *    Explanation: The node with value 3 belongs to the right
 *    subtree of 5 but is smaller than 5.
 *
 * 3. root = [2, 2, 3]
 *    Output: false
 *    Explanation: Duplicate values violate the strict BST rules.
 *
 * Constraints:
 * - 1 <= number of nodes <= 10000
 * - -100000 <= node.value <= 100000
 * - All test trees contain at most 20 nodes.
 */

class TreeNode(
    val value: Int,
    var left: TreeNode? = null,
    var right: TreeNode? = null
)

fun isValidBST(root: TreeNode?, low: Int = Int.MIN_VALUE, hi: Int = Int.MAX_VALUE): Boolean {
    if (root == null) return true

    val isLeftBST = isValidBST(root.left, low, root.value)
    val isRightBST = isValidBST(root.right, root.value, hi)

    return isLeftBST && isRightBST && root.value < hi && root.value > low
}

fun main() {
    fun node(
        value: Int,
        left: TreeNode? = null,
        right: TreeNode? = null
    ) = TreeNode(value, left, right)

    data class TestCase(
        val name: String,
        val root: TreeNode?,
        val expected: Boolean
    )

    val tests = listOf(
        TestCase(
            "Simple valid BST",
            node(2, node(1), node(3)),
            true
        ),
        TestCase(
            "Invalid right subtree",
            node(
                5,
                node(1),
                node(4, node(3), node(6))
            ),
            false
        ),
        TestCase(
            "Duplicate on left",
            node(2, node(2), node(3)),
            false
        ),
        TestCase(
            "Duplicate on right",
            node(2, node(1), node(2)),
            false
        ),
        TestCase(
            "Single node",
            node(42),
            true
        ),
        TestCase(
            "Valid left-skewed BST",
            node(
                5,
                node(4, node(3, node(2, node(1))))
            ),
            true
        ),
        TestCase(
            "Valid right-skewed BST",
            node(
                1,
                right = node(
                    2,
                    right = node(3, right = node(4))
                )
            ),
            true
        ),
        TestCase(
            "Invalid value deep in right subtree",
            node(
                10,
                node(5),
                node(15, node(6), node(20))
            ),
            false
        ),
        TestCase(
            "Valid larger BST",
            node(
                8,
                node(
                    3,
                    node(1),
                    node(6, node(4), node(7))
                ),
                node(
                    10,
                    right = node(14, node(13))
                )
            ),
            true
        ),
        TestCase(
            "Invalid duplicate at integer boundary",
            node(
                Int.MIN_VALUE,
                right = node(Int.MIN_VALUE)
            ),
            false
        )
    )

    tests.forEachIndexed { index, test ->
        val result = runCatching {
            isValidBST(test.root)
        }

        val actual = result.getOrNull()
        val passed = result.isSuccess && actual == test.expected

        println(
            "Test ${index + 1}: " +
                if (passed) "PASS ✅" else "FAIL ❌"
        )
        println("Case: ${test.name}")
        println("Expected: ${test.expected}")
        println(
            "Actual: " + if (result.isSuccess) {
                "$actual"
            } else {
                "ERROR: ${result.exceptionOrNull()?.message}"
            }
        )
        println()
    }
}
