package at.gnu.adventofcode.year2026

import kotlin.time.measureTimedValue

class Day02(private val instructions: String) {

    private val waypoints = "roygbv".repeat(2)

    fun part1() =
        instructions.calculateDistance()

    fun part2() =
        instructions.rewrite().calculateDistance()


    private fun String.calculateDistance() =
        fold(0L to 'r') { (distance, previousWaypoint), waypoint ->
            val start = waypoints.indexOf(previousWaypoint)
            val end = waypoints.indexOf(waypoint, start + 1)
            distance + (end - start) to waypoint
        }.first

    private fun String.rewrite() =
        groupingBy { it }.eachCount().let { occurrences ->
            waypoints.reversed().substring(5..10).fold("") { acc, waypoint ->
                acc + waypoint.toString().repeat(occurrences[waypoint] ?: 0)
            }
        }


    companion object {
        const val RESOURCE = "/adventofcode/year2026/Day02.txt"
    }
}


fun main() {
    val day02 = Day02(Day02::class.java.getResource(Day02.RESOURCE)!!.readText().trim())
    measureTimedValue { day02.part1() }.let { (result, time) -> println("Day02::part1 -> $result [$time]") }
    measureTimedValue { day02.part2() }.let { (result, time) -> println("Day02::part2 -> $result [$time]") }
}
