/*
 * Dated: Dec-30, 2026
 *
 * Problem: Top K Frequent Words (LC 692)
 * Difficulty: Medium
 *
 * Given an array of strings words and an integer k, return the k most
 * frequent distinct words in descending order of frequency.
 *
 * Words with the same frequency must appear in ascending lexicographical
 * order. This ordering also determines which words belong in the result
 * when a tie occurs at the kth position.
 *
 * Examples:
 *
 * 1. words = ["i", "love", "leetcode", "i", "love", "coding"], k = 2
 *    Output: ["i", "love"]
 *    Explanation: "i" and "love" each occur twice. Both other words
 *    occur once. "i" comes before "love" lexicographically.
 *
 * 2. words = ["the", "day", "is", "sunny", "the", "the", "the",
 *             "sunny", "is", "is"], k = 4
 *    Output: ["the", "is", "sunny", "day"]
 *    Explanation: "the" occurs four times, "is" occurs three times,
 *    "sunny" occurs twice and "day" occurs once.
 *
 * 3. words = ["pear", "apple", "plum", "pear", "plum", "apple"], k = 2
 *    Output: ["apple", "pear"]
 *    Explanation: All three words occur twice. "apple" and "pear" are
 *    the first two words in lexicographical order.
 *
 * Constraints:
 * - 1 <= words.size <= 500
 * - 1 <= words[i].length <= 10
 * - Each words[i] consists of lowercase English letters.
 * - 1 <= k <= the number of distinct words in words.
 * - Input preservation is not required.
 * - Test fixtures below contain at most 20 elements each.
 */
import java.util.PriorityQueue

fun solve(words: Array<String>, k: Int): List<String> {
    
    val frequencyMap = words.groupingBy { it }.eachCount()
    val pq = PriorityQueue(compareBy<Pair<String, Int>> { it.second }.thenByDescending { it.first })
    
    for ((word, freq) in frequencyMap) {
        pq.offer(word to freq)
        if (pq.size > k) {
            pq.poll()
        }
    }

    return List(k) { pq.poll().first }.reversed()
}

fun main() {
    data class TestCase(
        val name: String,
        val words: Array<String>,
        val k: Int,
        val expected: List<String>
    )

    val tests = listOf(
        TestCase(
            "Standard example with tied frequencies",
            arrayOf("i", "love", "leetcode", "i", "love", "coding"),
            2,
            listOf("i", "love")
        ),
        TestCase(
            "Standard example with four different frequencies",
            arrayOf("the", "day", "is", "sunny", "the", "the", "the", "sunny", "is", "is"),
            4,
            listOf("the", "is", "sunny", "day")
        ),
        TestCase(
            "Three equally frequent words with two requested",
            arrayOf("pear", "apple", "plum", "pear", "plum", "apple"),
            2,
            listOf("apple", "pear")
        ),
        TestCase(
            "Smallest valid input",
            arrayOf("a"),
            1,
            listOf("a")
        ),
        TestCase(
            "All occurrences belong to one word",
            arrayOf("echo", "echo", "echo", "echo", "echo"),
            1,
            listOf("echo")
        ),
        TestCase(
            "One requested word with a unique highest frequency",
            arrayOf("ant", "zebra", "bee", "zebra", "ant", "zebra"),
            1,
            listOf("zebra")
        ),
        TestCase(
            "One requested word with a tie for first place",
            arrayOf("dog", "cat", "dog", "cat", "ant"),
            1,
            listOf("cat")
        ),
        TestCase(
            "All distinct words in reverse alphabetical order",
            arrayOf("zulu", "yankee", "delta", "bravo", "alpha"),
            3,
            listOf("alpha", "bravo", "delta")
        ),
        TestCase(
            "All distinct words requested",
            arrayOf("mint", "rose", "basil", "dill", "sage"),
            5,
            listOf("basil", "dill", "mint", "rose", "sage")
        ),
        TestCase(
            "Words sharing a prefix",
            arrayOf("apple", "app", "a", "ap", "apply", "ape"),
            6,
            listOf("a", "ap", "ape", "app", "apple", "apply")
        ),
        TestCase(
            "Frequency takes precedence over alphabetical order",
            arrayOf("a", "z", "b", "z", "b", "z"),
            3,
            listOf("z", "b", "a")
        ),
        TestCase(
            "Tie at the last requested position",
            arrayOf("red", "blue", "gold", "red", "green", "gold", "blue", "red", "green"),
            3,
            listOf("red", "blue", "gold")
        ),
        TestCase(
            "Multiple groups of tied frequencies",
            arrayOf("fox", "owl", "cat", "dog", "fox", "owl", "bee", "ant", "cat", "dog", "owl", "fox"),
            6,
            listOf("fox", "owl", "cat", "dog", "ant", "bee")
        ),
        TestCase(
            "Maximum length words differing at the final letter",
            arrayOf("abcdefghij", "abcdefghiс".replace('с', 'c'), "abcdefghia", "abcdefghij", "abcdefghia", "abcdefghic"),
            2,
            listOf("abcdefghia", "abcdefghic")
        ),
        TestCase(
            "Shorter prefix has a lower frequency",
            arrayOf("a", "aa", "aaa", "aa", "aaa", "aaa"),
            2,
            listOf("aaa", "aa")
        ),
        TestCase(
            "Most frequent word appears late in the input",
            arrayOf("one", "two", "one", "three", "two", "four", "four", "four"),
            2,
            listOf("four", "one")
        ),
        TestCase(
            "Twenty distinct single-letter words",
            arrayOf("t", "s", "r", "q", "p", "o", "n", "m", "l", "k",
                    "j", "i", "h", "g", "f", "e", "d", "c", "b", "a"),
            20,
            listOf("a", "b", "c", "d", "e", "f", "g", "h", "i", "j",
                   "k", "l", "m", "n", "o", "p", "q", "r", "s", "t")
        ),
        TestCase(
            "Twenty occurrences with mixed frequencies and ties",
            arrayOf("kiwi", "pear", "lime", "fig", "date", "apple", "kiwi", "pear", "lime", "fig",
                    "date", "kiwi", "pear", "lime", "fig", "kiwi", "pear", "lime", "kiwi", "pear"),
            4,
            listOf("kiwi", "pear", "lime", "fig")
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
        println("Input: words = ${test.words.contentToString()}, k = ${test.k}")
        println("Expected: ${test.expected}")

        val outcome = try {
            val actual = solve(test.words.copyOf(), test.k)
            val displayed = actual.joinToString(
                prefix = "[",
                postfix = "]",
                limit = 20
            )
            println("Actual: $displayed")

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
