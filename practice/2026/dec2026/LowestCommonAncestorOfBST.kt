/*
 * Dated: Dec-31, 2026
 *
 * Problem: Lowest Common Ancestor of a Binary Search Tree (LC 235)
 * Difficulty: Medium
 * Recall: Yes
 * Previous attempt: practice/2026/sep2026/LCAinABST.kt
 *
 * Given the root of a binary search tree (BST) and two distinct nodes
 * p and q in the tree, return their lowest common ancestor (LCA).
 *
 * The lowest common ancestor is the deepest node in the tree that has
 * both p and q as descendants. A node is considered a descendant of
 * itself.
 *
 * Return the actual node from the input tree. Examples identify nodes
 * by their unique values. Trees are written in level order, with null
 * for missing children. Children of null entries are omitted.
 *
 * Examples:
 *
 * 1. root = [6, 2, 8, 0, 4, 7, 9, null, null, 3, 5], p = 2, q = 8
 *    Output: 6
 *    Explanation: Node 6 is the deepest common ancestor of nodes 2 and 8.
 *
 * 2. root = [6, 2, 8, 0, 4, 7, 9, null, null, 3, 5], p = 2, q = 4
 *    Output: 2
 *    Explanation: Node 2 is an ancestor of node 4 and of itself.
 *
 * 3. root = [2, 1], p = 2, q = 1
 *    Output: 2
 *    Explanation: Node 2 is the parent of node 1 and is itself a target.
 *
 * Constraints:
 * - 2 <= number of nodes <= 100000
 * - -1000000000 <= Node.val <= 1000000000
 * - All node values are unique.
 * - The input tree is a valid binary search tree.
 * - p != q
 * - Both p and q exist in the tree.
 * - No additional input preservation requirement is specified.
 * - Test fixture lists below contain at most 20 elements each.
 */

class TreeNode(
    val value: Int,
    var left: TreeNode? = null,
    var right: TreeNode? = null
)

fun solve(root: TreeNode?, p: TreeNode, q: TreeNode): TreeNode? {
    if (root == null) return null

    val value = root.value

    return when {
        value > p.value && value > q.value -> solve(root.left, p, q)
        value < p.value && value < q.value -> solve(root.right, p, q)
        else -> root
    }
}

private data class TestCase(
    val name: String,
    val values: List<Int?>,
    val p: Int,
    val q: Int,
    val expected: Int
)

private data class TreeFixture(
    val root: TreeNode,
    val nodes: Map<Int, TreeNode>
)

private fun buildFixture(values: List<Int?>): TreeFixture {
    val root = TreeNode(requireNotNull(values.first()))
    val nodes = mutableMapOf(root.value to root)
    val parents = java.util.ArrayDeque<TreeNode>()
    parents.addLast(root)
    var index = 1

    while (index < values.size) {
        val parent = parents.removeFirst()

        values[index++]?.let { value ->
            val child = TreeNode(value)
            parent.left = child
            nodes[value] = child
            parents.addLast(child)
        }

        if (index < values.size) {
            values[index++]?.let { value ->
                val child = TreeNode(value)
                parent.right = child
                nodes[value] = child
                parents.addLast(child)
            }
        }
    }

    return TreeFixture(root, nodes)
}

fun main() {
    val standardTree = listOf(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5)

    val tests = listOf(
        TestCase(
            "Example 1 - root is the common ancestor",
            standardTree, 2, 8, 6
        ),
        TestCase(
            "Example 2 - first target is the common ancestor",
            standardTree, 2, 4, 2
        ),
        TestCase(
            "Example 3 - smallest tree with a left child",
            listOf(2, 1), 2, 1, 2
        ),
        TestCase(
            "Smallest tree with a right child and reversed targets",
            listOf(1, null, 2), 2, 1, 1
        ),
        TestCase(
            "Sibling leaves below an internal node",
            standardTree, 3, 5, 4
        ),
        TestCase(
            "Targets at different depths with a non-root ancestor",
            standardTree, 5, 0, 2
        ),
        TestCase(
            "Sibling leaves in the right subtree",
            standardTree, 9, 7, 8
        ),
        TestCase(
            "Second target is a non-parent ancestor",
            standardTree, 3, 2, 2
        ),
        TestCase(
            "Root is the second target",
            standardTree, 5, 6, 6
        ),
        TestCase(
            "Negative values with a negative common ancestor",
            listOf(-10, -20, -5, -30, -15, -7, -1), -30, -15, -20
        ),
        TestCase(
            "Zero is an internal common ancestor",
            listOf(10, 0, 20, -4, 6, 15, 25), -4, 6, 0
        ),
        TestCase(
            "Both node value boundaries",
            listOf(0, -1_000_000_000, 1_000_000_000),
            1_000_000_000, -1_000_000_000, 0
        ),
        TestCase(
            "Minimum node value is the common ancestor",
            listOf(-1_000_000_000, null, -8, null, 0),
            -1_000_000_000, 0, -1_000_000_000
        ),
        TestCase(
            "Maximum node value is the common ancestor",
            listOf(1_000_000_000, 8, null, 3),
            3, 1_000_000_000, 1_000_000_000
        ),
        TestCase(
            "Long left-skewed tree",
            listOf(9, 8, null, 7, null, 6, null, 5, null, 4, null, 3, null, 2, null, 1),
            1, 6, 6
        ),
        TestCase(
            "Long right-skewed tree",
            listOf(1, null, 2, null, 3, null, 4, null, 5, null, 6, null, 7, null, 8, null, 9),
            4, 9, 4
        ),
        TestCase(
            "Sparse tree with a deeply nested common ancestor",
            listOf(20, 8, 30, null, 14, null, 40, 10, 17, null, null, 9, 12),
            9, 12, 10
        )
    )

    val total = tests.size
    var passed = 0
    var failed = 0
    var unimplemented = 0

    println("DSA_TOTAL: $total")

    for ((index, test) in tests.withIndex()) {
        val number = index + 1

        println("-".repeat(60))
        println("Test $number: ${test.name}")
        println("Input: root = ${test.values.take(20)}, p = ${test.p}, q = ${test.q}")
        println("Expected: ${test.expected} (original tree node)")

        val outcome = try {
            val fixture = buildFixture(test.values)
            val p = fixture.nodes.getValue(test.p)
            val q = fixture.nodes.getValue(test.q)
            val expectedNode = fixture.nodes.getValue(test.expected)
            val actual = solve(fixture.root, p, q)

            val actualDescription = when {
                actual == null -> "null"
                fixture.nodes[actual.value] === actual -> "${actual.value} (original tree node)"
                else -> "${actual.value} (node outside the input tree)"
            }
            println("Actual: $actualDescription")

            if (actual?.value == test.expected && actual === expectedNode) {
                "PASS"
            } else {
                "FAIL"
            }
        } catch (error: NotImplementedError) {
            println("Actual: not implemented")
            "UNIMPLEMENTED"
        } catch (error: Exception) {
            println("Actual: ${error.javaClass.simpleName}")
            "FAIL"
        }

        when (outcome) {
            "PASS" -> {
                passed++
                println("Result: PASS ✅")
            }
            "FAIL" -> {
                failed++
                println("Result: FAIL ❌")
            }
            "UNIMPLEMENTED" -> {
                unimplemented++
                println("Result: UNIMPLEMENTED")
            }
        }

        println("DSA_RESULT: $number $outcome")
    }

    println("=".repeat(60))
    println("Total: $total")
    println("Passed: $passed ✅")
    println("Failed: $failed ❌")
    println("Unimplemented: $unimplemented")
    println("=".repeat(60))

    println("DSA_SUMMARY: total=$total passed=$passed failed=$failed unimplemented=$unimplemented")
}
