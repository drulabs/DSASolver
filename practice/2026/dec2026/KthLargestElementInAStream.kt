/*
 * Dated: Dec-31, 2026
 *
 * Problem: Kth Largest Element in a Stream (LC 703)
 * Difficulty: Easy
 * Recall: Yes
 * Previous attempt: Sep-20, 2026
 *
 * Implement the KthLargest class to report the kth largest element
 * in a stream of integers after each new value arrives.
 *
 * - KthLargest(k, nums) initializes the stream with the values in nums.
 * - add(value) adds value to the stream and returns the kth largest
 *   element among all values received so far, including value itself.
 *
 * The rank k is 1-based. Duplicate values count as separate elements.
 * Every call to add will have at least k elements available after the
 * new value is added.
 *
 * The outputs below represent the return values of successive calls
 * to add on the same instance. The constructor has no output.
 * There is no requirement to preserve the contents of nums.
 *
 * Examples:
 *
 * 1. k = 3, nums = [4, 5, 8, 2], additions = [3, 5, 10, 9, 4]
 *    Output: [4, 5, 5, 8, 8]
 *    Explanation:
 *    - add(3) returns 4 because only 8 and 5 are larger than 4.
 *    - add(5) returns 5 because the two occurrences of 5 count separately.
 *    - add(10) returns 5 because 10 and 8 occupy the first two ranks.
 *    - add(9) returns 8 because 10 and 9 are larger than 8.
 *    - add(4) returns 8 because the third largest value is unchanged.
 *
 * 2. k = 4, nums = [7, 7, 7, 7, 8, 3], additions = [2, 10, 9, 9]
 *    Output: [7, 7, 7, 8]
 *    Explanation: The fourth largest value remains 7 through the first
 *    three additions. After the final addition, the four highest values
 *    are 10, 9, 9 and 8, so the answer is 8.
 *
 * 3. k = 1, nums = [], additions = [-3, -5, 2]
 *    Output: [-3, -3, 2]
 *    Explanation: The first arrival is the only value. Adding -5 leaves
 *    -3 as the largest value, and adding 2 makes 2 the largest.
 *
 * Constraints:
 * - 0 <= nums.size <= 10000
 * - 1 <= k <= nums.size + 1
 * - -10000 <= nums[i] <= 10000
 * - -10000 <= value <= 10000
 * - At most 10000 calls will be made to add.
 *
 * Source: https://leetcode.com/problems/kth-largest-element-in-a-stream/description/
 */
import java.util.PriorityQueue

class KthLargest(private val k: Int, nums: IntArray) {

    private val pq = PriorityQueue<Int>()
    init {
        for(num in nums) {
            pq.offer(num)
            if (pq.size > k) {
                pq.poll()
            }
        }
    }

    fun add(value: Int): Int {
        pq.offer(value)
        if (pq.size > k) {
            pq.poll()
        }
        return pq.peek()
    }
}

private data class TestCase(
    val name: String,
    val k: Int,
    val nums: IntArray,
    val additions: IntArray,
    val expected: List<Int>
)

fun main() {
    val tests = listOf(
        TestCase(
            name = "Standard stream with changing third largest value",
            k = 3,
            nums = intArrayOf(4, 5, 8, 2),
            additions = intArrayOf(3, 5, 10, 9, 4),
            expected = listOf(4, 5, 5, 8, 8)
        ),
        TestCase(
            name = "Duplicate initial values and repeated additions",
            k = 4,
            nums = intArrayOf(7, 7, 7, 7, 8, 3),
            additions = intArrayOf(2, 10, 9, 9),
            expected = listOf(7, 7, 7, 8)
        ),
        TestCase(
            name = "Empty initial stream with negative first arrival",
            k = 1,
            nums = intArrayOf(),
            additions = intArrayOf(-3, -5, 2),
            expected = listOf(-3, -3, 2)
        ),
        TestCase(
            name = "Smallest stream with a single arrival",
            k = 1,
            nums = intArrayOf(),
            additions = intArrayOf(0),
            expected = listOf(0)
        ),
        TestCase(
            name = "First addition brings the stream size to k",
            k = 4,
            nums = intArrayOf(8, 2, 6),
            additions = intArrayOf(1, 9, 4, 10),
            expected = listOf(1, 2, 4, 6)
        ),
        TestCase(
            name = "Largest value with an existing initial stream",
            k = 1,
            nums = intArrayOf(6, 2, 9, 1),
            additions = intArrayOf(7, 9, 12, 3, 15),
            expected = listOf(9, 9, 12, 12, 15)
        ),
        TestCase(
            name = "All values are equal",
            k = 3,
            nums = intArrayOf(5, 5),
            additions = intArrayOf(5, 5, 5, 5),
            expected = listOf(5, 5, 5, 5)
        ),
        TestCase(
            name = "Entirely negative stream",
            k = 2,
            nums = intArrayOf(-8, -3, -6),
            additions = intArrayOf(-10, -4, -1, -2, -1),
            expected = listOf(-6, -4, -3, -2, -1)
        ),
        TestCase(
            name = "Increasing arrivals cross zero",
            k = 3,
            nums = intArrayOf(-4, -3),
            additions = intArrayOf(-2, -1, 0, 1, 2, 3),
            expected = listOf(-4, -3, -2, -1, 0, 1)
        ),
        TestCase(
            name = "Decreasing arrivals below the existing third largest",
            k = 3,
            nums = intArrayOf(12, 10, 8, 6),
            additions = intArrayOf(7, 5, 3, 1, -1),
            expected = listOf(8, 8, 8, 8, 8)
        ),
        TestCase(
            name = "Minimum and maximum permitted integer values",
            k = 2,
            nums = intArrayOf(-10000),
            additions = intArrayOf(10000, -10000, 0, 9999, 10000),
            expected = listOf(-10000, -10000, 0, 9999, 10000)
        ),
        TestCase(
            name = "Repeated values at the requested rank",
            k = 3,
            nums = intArrayOf(9, 6, 6, 2),
            additions = intArrayOf(6, 7, 7, 9, 9),
            expected = listOf(6, 6, 7, 7, 9)
        ),
        TestCase(
            name = "Rank equals the initial stream size",
            k = 5,
            nums = intArrayOf(11, 3, 8, 1, 6),
            additions = intArrayOf(-2, 4, 12, 7, 5),
            expected = listOf(1, 3, 4, 6, 6)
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
        println("Input: k=${test.k}, nums=${test.nums.contentToString()}, additions=${test.additions.contentToString()}")
        println("Expected: ${test.expected}")

        val outcome = try {
            val stream = KthLargest(test.k, test.nums.copyOf())
            val actual = test.additions.map { value -> stream.add(value) }
            println("Actual: $actual")

            if (actual == test.expected) {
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
