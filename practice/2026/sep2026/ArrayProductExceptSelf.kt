/*
Problem: Product of Array Except Self

Given an integer array nums, return an array answer such that answer[i]
is equal to the product of all elements of nums except nums[i].

Do not use division.

Examples:

Input:
nums = [1, 2, 3, 4]

Output:
[24, 12, 8, 6]


Input:
nums = [-1, 1, 0, -3, 3]

Output:
[0, 0, 9, 0, 0]


Constraints:
- 2 <= nums.size <= 100_000
- -30 <= nums[i] <= 30
- The product of any prefix or suffix of nums is guaranteed to fit in a 32-bit Int.
*/

fun solve(nums: IntArray): IntArray {
    
    val right = IntArray(nums.size)
    var productLeft = 1
    var productRight = 1

    for (i in nums.indices.reversed()) {
        productRight *= nums[i]
        right[i] = productRight
    }

    for (i in nums.indices) {
        if (i > 0) 
            productLeft *= nums[i-1]
        productRight = if (i < nums.lastIndex) right[i+1] else 1
        right[i] = productLeft * productRight
    }

    return right
}

fun main() {
    fun test(nums: IntArray, expected: IntArray) {
        val actual = solve(nums)
        val pass = actual.contentEquals(expected)

        println(
            "nums=${nums.contentToString()} | " +
                "expected=${expected.contentToString()} | " +
                "actual=${actual.contentToString()} | " +
                if (pass) "PASS ✅" else "FAIL ❌"
        )
    }

    test(
        intArrayOf(1, 2, 3, 4),
        intArrayOf(24, 12, 8, 6)
    )

    test(
        intArrayOf(-1, 1, 0, -3, 3),
        intArrayOf(0, 0, 9, 0, 0)
    )

    test(
        intArrayOf(2, 3),
        intArrayOf(3, 2)
    )

    test(
        intArrayOf(5, 5, 5, 5),
        intArrayOf(125, 125, 125, 125)
    )

    test(
        intArrayOf(0, 4, 5),
        intArrayOf(20, 0, 0)
    )

    test(
        intArrayOf(0, 0, 3, 4),
        intArrayOf(0, 0, 0, 0)
    )

    test(
        intArrayOf(-2, -3, 4),
        intArrayOf(-12, -8, 6)
    )

    test(
        intArrayOf(1, 1, 1, 1, 1),
        intArrayOf(1, 1, 1, 1, 1)
    )
}
