/*
Dated: Oct-22, 2026

LC 103 — Binary Tree Zigzag Level Order Traversal

Given the root of a binary tree, return the values of its nodes
level by level, alternating the traversal direction.

- Level 0: Left to right
- Level 1: Right to left
- Level 2: Left to right
- Level 3: Right to left
- And so on.

Example:

Input:
        3
       / \
      9   20
         /  \
        15   7

Output: [[3], [20, 9], [15, 7]]

Constraints:
0 <= Number of nodes <= 2000
-100 <= Node.val <= 100

Return an empty list for an empty tree.
*/

class TreeNode(
    var value: Int,
    var left: TreeNode? = null,
    var right: TreeNode? = null
)

fun solve(root: TreeNode?): List<List<Int>> {
    if (root == null) return emptyList()

    val result = mutableListOf<List<Int>>()
    var isEvenLevel = false
    val q = ArrayDeque<TreeNode>()
    q.addLast(root)

    while (q.isNotEmpty()) {
        val nodes = mutableListOf<Int>()
        repeat(q.size) {
            val node = if (isEvenLevel) q.removeLast() else q.removeFirst()
            nodes.add(node.value)
            if (isEvenLevel) {
                node.right?.let { q.addFirst(it) }
                node.left?.let { q.addFirst(it) }
            } else {
                node.left?.let { q.addLast(it) }
                node.right?.let { q.addLast(it) }
            }
        }
        isEvenLevel = !isEvenLevel
        result.add(nodes)
    }
    return result
}

// Test utilities
fun buildTree(values: List<Int?>): TreeNode? {
    if (values.isEmpty() || values[0] == null) return null

    val root = TreeNode(values[0]!!)
    val queue = ArrayDeque<TreeNode>()
    queue.addLast(root)

    var index = 1

    while (queue.isNotEmpty() && index < values.size) {
        val node = queue.removeFirst()

        if (index < values.size) {
            values[index++]?.let {
                node.left = TreeNode(it)
                queue.addLast(node.left!!)
            }
        }

        if (index < values.size) {
            values[index++]?.let {
                node.right = TreeNode(it)
                queue.addLast(node.right!!)
            }
        }
    }

    return root
}

fun main() {
    data class TestCase(
        val input: List<Int?>,
        val expected: List<List<Int>>
    )

    val tests = listOf(
        TestCase(
            listOf(3, 9, 20, null, null, 15, 7),
            listOf(listOf(3), listOf(20, 9), listOf(15, 7))
        ),
        TestCase(
            listOf(1),
            listOf(listOf(1))
        ),
        TestCase(
            emptyList(),
            emptyList()
        ),
        TestCase(
            listOf(1, 2, 3),
            listOf(listOf(1), listOf(3, 2))
        ),
        TestCase(
            listOf(1, 2, 3, 4, 5, 6, 7),
            listOf(
                listOf(1),
                listOf(3, 2),
                listOf(4, 5, 6, 7)
            )
        ),
        TestCase(
            listOf(1, 2, null, 3, null, 4),
            listOf(
                listOf(1),
                listOf(2),
                listOf(3),
                listOf(4)
            )
        ),
        TestCase(
            listOf(1, null, 2, null, 3, null, 4),
            listOf(
                listOf(1),
                listOf(2),
                listOf(3),
                listOf(4)
            )
        ),
        TestCase(
            listOf(1, 2, 3, null, 4, 5, null),
            listOf(
                listOf(1),
                listOf(3, 2),
                listOf(4, 5)
            )
        ),
        TestCase(
            listOf(1, 2, 3, 4, null, null, 5, 6, null, null, 7),
            listOf(
                listOf(1),
                listOf(3, 2),
                listOf(4, 5),
                listOf(7, 6)
            )
        ),
        TestCase(
            listOf(0, -1, 1, -2, null, null, 2),
            listOf(
                listOf(0),
                listOf(1, -1),
                listOf(-2, 2)
            )
        ),
        TestCase(
            listOf(1, 2, 3, null, null, 4, 5, 6, 7, null, 8),
            listOf(
                listOf(1),
                listOf(3, 2),
                listOf(4, 5),
                listOf(8, 7, 6)
            )
        ),
        TestCase(
            listOf(1, 2, 3, 4, 5, null, 6, null, null, 7, 8),
            listOf(
                listOf(1),
                listOf(3, 2),
                listOf(4, 5, 6),
                listOf(8, 7)
            )
        ),
        TestCase(
            listOf(1, null, 2, 3, 4, 5, null, null, 6),
            listOf(
                listOf(1),
                listOf(2),
                listOf(3, 4),
                listOf(6, 5)
            )
        ),
        TestCase(
            listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15),
            listOf(
                listOf(1),
                listOf(3, 2),
                listOf(4, 5, 6, 7),
                listOf(15, 14, 13, 12, 11, 10, 9, 8)
            )
        ),
        TestCase(
            listOf(10, 5, 15, 3, 7, 12, 18, null, 4, 6, 8, 11, 13, 17, 20),
            listOf(
                listOf(10),
                listOf(15, 5),
                listOf(3, 7, 12, 18),
                listOf(20, 17, 13, 11, 8, 6, 4)
            )
        )
    )

    var passed = 0

    tests.forEachIndexed { index, test ->
        try {
            val root = buildTree(test.input)
            val actual = solve(root)

            if (actual == test.expected) {
                passed++
                println("Test ${index + 1}: PASS ✅")
            } else {
                println("Test ${index + 1}: FAIL ❌")
            }
            println("-----------------------------------")
            println("  Input:    ${test.input}")
            println("  Expected: ${test.expected}")
            println("  Actual:   $actual")
            println("-----------------------------------")
        } catch (e: Throwable) {
            println("Test ${index + 1}: FAIL ❌")
            println("  Error: ${e.message}")
        }
    }

    println("\nResult: $passed/${tests.size} passed")
}
