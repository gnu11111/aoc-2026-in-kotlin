package at.gnu.adventofcode.year2026

import kotlin.time.measureTimedValue

class Day01(ids: List<Int>) {

    private val ids = ids.groupingBy { it }.eachCount().entries.sortedByDescending { it.value }

    fun part1() = ids.take(3).fold(1L) { acc, entry -> acc * entry.key }

    fun part2() = ids.takeLast(3).fold(1L) { acc, entry -> acc * entry.key }
}

fun main() {
    val day01 = Day01(Day01::class.java.getResource("/adventofcode/year2026/Day01.txt")!!.readText()
        .trim().split("\n", "\r\n").map(String::toInt))
    measureTimedValue { day01.part1() }.let { (result, time) -> println("Day01::part1 -> $result [$time]") }
    measureTimedValue { day01.part2() }.let { (result, time) -> println("Day01::part2 -> $result [$time]") }
}
