/*
Dated: Sept-23, 2026

Minimum Number of Platforms

You are given two integer arrays:
- arrival[i] is the arrival time of the i-th train.
- departure[i] is the departure time of the i-th train.

Return the minimum number of platforms required so that no train
has to wait for a platform.

Times are represented as integers in 24-hour HHMM format.

Important:
- If one train arrives at exactly the same time another train departs,
  they require separate platforms.
- arrival.size == departure.size
- 1 <= arrival.size <= 100_000
- 0 <= arrival[i], departure[i] <= 2359
- arrival[i] <= departure[i]
*/

fun solve(arrival: IntArray, departure: IntArray): Int {
    val arrivals = arrival.sorted()
    val departures = departure.sorted()
    var platforms = 0
    var depIndex = 0
    var departureTime = departures[depIndex]

    for (arrIndex in arrivals.indices) {
        val arrivalTime = arrivals[arrIndex]
        if (arrivalTime <= departureTime) {
            platforms++
        } else {
            departureTime = departures[++depIndex]
        }
    }

    return platforms
}

fun main() {

    fun test(
        name: String,
        arrival: IntArray,
        departure: IntArray,
        expected: Int
    ) {
        val actual = solve(arrival, departure)

        println("${if (actual == expected) "PASS ✅" else "FAIL ❌"} - $name")
        println("--------------------------------------")
        println("  arrival   = ${arrival.contentToString()}")
        println("  departure = ${departure.contentToString()}")
        println("  expected  = $expected")
        println("  actual    = $actual")
        println("--------------------------------------")
    }

    test(
        "Overlapping trains",
        intArrayOf(900, 940, 950, 1100, 1500, 1800),
        intArrayOf(910, 1200, 1120, 1130, 1900, 2000),
        3
    )

    test(
        "No overlap",
        intArrayOf(900, 1100, 1300),
        intArrayOf(1000, 1200, 1400),
        1
    )

    test(
        "All trains overlap",
        intArrayOf(900, 910, 920, 930),
        intArrayOf(1200, 1210, 1220, 1230),
        4
    )

    test(
        "Arrival equals departure",
        intArrayOf(900, 1000, 1100),
        intArrayOf(1000, 1100, 1200),
        2
    )

    test(
        "Single train",
        intArrayOf(1230),
        intArrayOf(1400),
        1
    )

    test(
        "Unsorted input",
        intArrayOf(1500, 900, 1100, 930),
        intArrayOf(1600, 1000, 1200, 1130),
        2
    )

    test(
        "Several arrivals at same time",
        intArrayOf(900, 900, 900, 1000),
        intArrayOf(930, 945, 1000, 1100),
        3
    )

    test(
        "Platform becomes reusable",
        intArrayOf(900, 905, 1200, 1205, 1210),
        intArrayOf(1000, 1100, 1215, 1220, 1230),
        3
    )
}