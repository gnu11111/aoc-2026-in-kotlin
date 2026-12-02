package at.gnu.adventofcode.year2026

import kotlin.time.measureTimedValue

class Day02(private val instructions: String) {

    private val waypoints = "roygbv"

    fun part1(): Long =
        calculateDistance(instructions)

    fun part2(): Long =
        calculateDistance(instructions.rewrite())


    private fun calculateDistance(instructions: String): Long {
        var lastInstruction = 'r'
        var distance = 0L
        for (instruction in instructions) {
            val start = waypoints.indexOf(lastInstruction)
            val end = waypoints.indexOf(instruction)
            distance += (end - start) + if (start >= end) waypoints.length.toLong() else 0L
            lastInstruction = instruction
        }
        return distance
    }

    private fun String.rewrite(): String {
        val groups = this.groupingBy { it }.eachCount()
        return "r".repeat(groups['r'] ?: 0) + "v".repeat(groups['v'] ?: 0) + "b".repeat(groups['b'] ?: 0) +
                "g".repeat(groups['g'] ?: 0) + "y".repeat(groups['y'] ?: 0) + "o".repeat(groups['o'] ?: 0)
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
