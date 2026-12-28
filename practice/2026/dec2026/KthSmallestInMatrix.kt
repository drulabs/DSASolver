/*
 * Dated: Dec-25, 2026
 *
 * Problem: Kth Smallest Element in a Sorted Matrix (LC 378)
 * Difficulty: Medium
 *
 * Given an n x n matrix where every row and every column is sorted in
 * non-decreasing order, return the kth smallest element in the matrix.
 *
 * This is the kth smallest in sorted order, counting duplicates. It is
 * not the kth distinct element. k is 1-based.
 *
 * Examples:
 *
 * 1. matrix = [[1, 5, 9], [10, 11, 13], [12, 13, 15]], k = 8
 *    Output: 13
 *
 *           sorted -->
 *          +----+----+----+
 *      s   |  1 |  5 |  9 |
 *      o   +----+----+----+
 *      r   | 10 | 11 | 13 |
 *      t   +----+----+----+
 *      |   | 12 | 13 | 15 |
 *      v   +----+----+----+
 *
 *    Explanation: In sorted order the elements are
 *    [1, 5, 9, 10, 11, 12, 13, 13, 15], and the 8th is 13.
 *
 * 2. matrix = [[1, 2], [1, 3]], k = 2
 *    Output: 1
 *
 *      +---+---+
 *      | 1 | 2 |
 *      +---+---+
 *      | 1 | 3 |
 *      +---+---+
 *
 *    Explanation: Sorted order is [1, 1, 2, 3]. Both 1s are counted.
 *
 * 3. matrix = [[-5]], k = 1
 *    Output: -5
 *    Explanation: The matrix has only one element.
 *
 * Constraints:
 * - 1 <= n <= 300
 * - -1000000000 <= matrix[i][j] <= 1000000000
 * - 1 <= k <= n * n
 * - Each test matrix contains at most 20 elements in total.
 *
 * Target: Use less than O(n^2) extra space. Do not flatten and sort
 * the whole matrix.
 */

fun kthSmallest(matrix: Array<IntArray>, k: Int): Int {
    val n = matrix.size
    var low = matrix[0][0]
    var high = matrix[n-1][n-1]

    while (low < high) {
        val mid = (low + high)/2
        val count = countTargetOrLess(matrix, mid)
        if (count < k) {
            low = mid + 1
        } else {
            high = mid
        }
    }

    return low
}

private fun countTargetOrLess(matrix: Array<IntArray>, target: Int): Int {
    val n = matrix.size
    var i = n - 1
    var j = 0
    var count = 0

    while (i >= 0 && j < n) {
        if (matrix[i][j] <= target) {
            count += i + 1
            j++
        } else {
            i--
        }
    }
    return count
}

fun main() {
    fun test(
        name: String,
        matrix: Array<IntArray>,
        k: Int,
        expected: Int
    ) {
        val actual = kthSmallest(matrix, k)
        val passed = actual == expected

        println("${if (passed) "PASS ✅" else "FAIL ❌"}: $name")
        println("Expected: $expected")
        println("Actual:   $actual")
        println()
    }

    val standard = arrayOf(
        intArrayOf(1, 5, 9),
        intArrayOf(10, 11, 13),
        intArrayOf(12, 13, 15)
    )

    val interleaved = arrayOf(
        intArrayOf(1, 3, 5, 7),
        intArrayOf(2, 4, 6, 8),
        intArrayOf(3, 5, 7, 9),
        intArrayOf(4, 6, 8, 10)
    )

    // Standard test cases
    test("Standard example", standard, 8, 13)
    test("Middle element", standard, 5, 11)

    // Additional test cases
    test("Interleaved rows, k = 4", interleaved, 4, 3)
    test("Interleaved rows, k = 11", interleaved, 11, 7)
    test(
        "First column smaller than first row",
        arrayOf(intArrayOf(1, 10, 20), intArrayOf(2, 11, 21), intArrayOf(3, 12, 22)),
        3,
        3
    )

    // Edge cases
    test("Duplicates are counted", arrayOf(intArrayOf(1, 2), intArrayOf(1, 3)), 2, 1)
    test("All elements equal", arrayOf(intArrayOf(4, 4), intArrayOf(4, 4)), 3, 4)
    test("Negative values", arrayOf(intArrayOf(-9, -4), intArrayOf(-6, 0)), 3, -4)

    // Boundary cases
    test("Single element", arrayOf(intArrayOf(-5)), 1, -5)
    test("k = 1 is the minimum", standard, 1, 1)
    test("k = n * n is the maximum", standard, 9, 15)
    test(
        "Extreme values",
        arrayOf(intArrayOf(-1000000000, 0), intArrayOf(0, 1000000000)),
        4,
        1000000000
    )
}
