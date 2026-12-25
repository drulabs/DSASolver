/*
 * Daily DSA Drill — Next Greater Element II
 *
 * Given a circular integer array `nums`, return an array `result` where
 * result[i] is the first value greater than nums[i] encountered while moving
 * forward through the array.
 *
 * Because the array is circular, after the last element you may continue
 * searching from index 0.
 *
 * If no greater value exists for an element, result[i] should be -1.
 *
 * Examples:
 *   nums = [1,2,1]       -> [2,-1,2]
 *   nums = [1,2,3,4,3]   -> [2,3,4,-1,4]
 *
 * Constraints:
 *   1 <= nums.size <= 100_000
 *   -1_000_000_000 <= nums[i] <= 1_000_000_000
 */

fun solve(nums: IntArray): IntArray {
    val size = nums.size
    val result = IntArray(size) { -1 }
    val stack = ArrayDeque<Int>()

    for (i in 2*size - 1 downTo 0) {
        val num = nums[i % size]
        while (stack.isNotEmpty() && stack.last() <= num) {
            stack.removeLast()
        }
        if (i < size && stack.isNotEmpty()) {
            result[i] = stack.last()
        }
        stack.addLast(num)
    }

    return result
}

data class TestCase(
    val nums: IntArray,
    val expected: IntArray
)

fun main() {
    val tests = listOf(
        TestCase(
            nums = intArrayOf(1, 2, 1),
            expected = intArrayOf(2, -1, 2)
        ),
        TestCase(
            nums = intArrayOf(1, 2, 3, 4, 3),
            expected = intArrayOf(2, 3, 4, -1, 4)
        ),
        TestCase(
            nums = intArrayOf(5, 4, 3, 2, 1),
            expected = intArrayOf(-1, 5, 5, 5, 5)
        ),
        TestCase(
            nums = intArrayOf(2, 2, 2),
            expected = intArrayOf(-1, -1, -1)
        ),
        TestCase(
            nums = intArrayOf(7),
            expected = intArrayOf(-1)
        ),
        TestCase(
            nums = intArrayOf(3, 1, 2),
            expected = intArrayOf(-1, 2, 3)
        ),
        TestCase(
            nums = intArrayOf(1, 5, 3, 6, 4, 8),
            expected = intArrayOf(5, 6, 6, 8, 8, -1)
        ),
        TestCase(
            nums = intArrayOf(-2, -1, -3),
            expected = intArrayOf(-1, -1, -2)
        )
    )

    tests.forEachIndexed { index, test ->
        val actual = solve(test.nums)
        val passed = actual.contentEquals(test.expected)

        println(
            if (passed) {
                "Test ${index + 1}: PASS ✅"
            } else {
                "Test ${index + 1}: FAIL ❌ | expected=${test.expected.contentToString()}, actual=${actual.contentToString()}"
            }
        )
    }
}