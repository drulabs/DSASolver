/*
LeetCode 347 — Top K Frequent Elements

Given an integer array nums and an integer k, return the k elements
that occur most frequently.

You may return the answer in any order.

Input:
- nums: IntArray containing the input values
- k: number of most-frequent elements to return

Output:
- IntArray containing exactly k elements

Constraints:
- 1 <= nums.size <= 100_000
- -10_000 <= nums[i] <= 10_000
- 1 <= k <= number of unique elements
- The answer is guaranteed to be unique.
*/
import java.util.PriorityQueue

fun solve(nums: IntArray, k: Int): IntArray {
    val map = mutableMapOf<Int, Int>()
    val pq = PriorityQueue<Pair<Int, Int>>(compareBy { it.first })

    for (num in nums) {
        map[num] = (map[num] ?: 0) + 1
    }

    for ((num, freq) in map) {
        pq.offer(freq to num)
        if (pq.size > k)
            pq.poll()
    }

    return pq.map { it.second }.toIntArray()
}

fun check(
    name: String,
    nums: IntArray,
    k: Int,
    expected: IntArray
) {
    val actual = solve(nums, k).sorted()
    val expectedSorted = expected.sorted()

    if (actual == expectedSorted) {
        println("$name: PASS ✅")
    } else {
        println("$name: FAIL ❌")
        println("  nums     = ${nums.contentToString()}")
        println("  k        = $k")
        println("  expected = $expectedSorted")
        println("  actual   = $actual")
    }
}

fun main() {

    check(
        name = "Basic",
        nums = intArrayOf(1, 1, 1, 2, 2, 3),
        k = 2,
        expected = intArrayOf(1, 2)
    )

    check(
        name = "Single element",
        nums = intArrayOf(7),
        k = 1,
        expected = intArrayOf(7)
    )

    check(
        name = "Negative values",
        nums = intArrayOf(-1, -1, -1, -2, -2, 3, 3, 3, 3),
        k = 2,
        expected = intArrayOf(3, -1)
    )

    check(
        name = "K equals unique count",
        nums = intArrayOf(4, 4, 5, 5, 5, 6),
        k = 3,
        expected = intArrayOf(4, 5, 6)
    )

    check(
        name = "Frequency competition",
        nums = intArrayOf(
            10, 10, 10, 10,
            20, 20,
            30, 30, 30,
            40,
            50, 50, 50, 50, 50
        ),
        k = 3,
        expected = intArrayOf(50, 10, 30)
    )

    check(
        name = "Scattered occurrences",
        nums = intArrayOf(
            8, 3, 8, 2, 3, 8, 5,
            3, 2, 8, 3, 9, 2
        ),
        k = 2,
        expected = intArrayOf(8, 3)
    )
}