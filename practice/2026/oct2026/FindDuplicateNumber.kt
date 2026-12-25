/*
Dated: Oct-05, 2026

Find the Duplicate Number

You are given an integer array nums containing n + 1 integers where every
integer is in the range [1, n].

There is exactly one integer that appears more than once.

Return the repeated integer.

Important:
- Do not modify the input array.
- Use only O(1) extra space.

Examples:
Input:  nums = [1, 3, 4, 2, 2]
Output: 2

Input:  nums = [3, 1, 3, 4, 2]
Output: 3

Constraints:
- 1 <= n <= 100_000
- nums.size == n + 1
- 1 <= nums[i] <= n
- Exactly one distinct value is duplicated.
- The duplicate value may appear more than twice.
*/

fun solve(nums: IntArray): Int {
    var slow = nums[0]
    var fast = nums[0]
    
    while (true) {
        slow = nums[slow]
        fast = nums[nums[fast]]
        if (slow == fast) break
    }

    slow = nums[0]
    while (slow != fast) {
        slow = nums[slow]
        fast = nums[fast]
    }
    return slow
}


// -------------------- TEST HARNESS --------------------

fun runTest(
    testNumber: Int,
    input: IntArray,
    expected: Int
) {
    try {
        val original = input.copyOf()
        val actual = solve(input)

        if (actual == expected && input.contentEquals(original)) {
            println("Test $testNumber: PASS ✅")
        } else {
            println("Test $testNumber: FAIL ❌")
            println("  Input:    ${original.toList()}")
            println("  Expected: $expected")
            println("  Actual:   $actual")

            if (!input.contentEquals(original)) {
                println("  Input array was modified ❌")
            }
        }
    } catch (e: NotImplementedError) {
        println("Test $testNumber: FAIL ❌ — solve() not implemented")
    }
}

fun main() {

    runTest(
        testNumber = 1,
        input = intArrayOf(1, 3, 4, 2, 2),
        expected = 2
    )

    runTest(
        testNumber = 2,
        input = intArrayOf(3, 1, 3, 4, 2),
        expected = 3
    )

    runTest(
        testNumber = 3,
        input = intArrayOf(1, 1),
        expected = 1
    )

    runTest(
        testNumber = 4,
        input = intArrayOf(1, 4, 6, 3, 2, 5, 6),
        expected = 6
    )

    runTest(
        testNumber = 5,
        input = intArrayOf(2, 2, 2, 2, 2),
        expected = 2
    )

    runTest(
        testNumber = 6,
        input = intArrayOf(5, 1, 4, 3, 2, 5),
        expected = 5
    )

    runTest(
        testNumber = 7,
        input = intArrayOf(7, 2, 5, 4, 6, 3, 1, 7),
        expected = 7
    )
}
