package at.gnu.adventofcode.year2026

import kotlin.time.measureTimedValue

class Day04(private val barcodes: List<String>) {

    fun part1() = barcodes.sumOf { it.shortestPeriod() }

    fun part2() = barcodes.joinToString("").shortestPeriod()


    fun String.shortestPeriod() =
        (1..length).first { period ->
            withIndex()
                .filter { (_, c) -> c != '?' }
                .groupBy({ (i, _) -> i % period }, { (_, c) -> c })
                .all { (_, colors) -> colors.toSet().size == 1 }
    }
}

fun main() {
    val day04 = Day04(Day04::class.java.getResource("/adventofcode/year2026/Day04.txt")!!.readText()
        .trim().split("\n", "\r\n"))
    measureTimedValue { day04.part1() }.let { (result, time) -> println("Day04::part1 -> $result [$time]") }
    measureTimedValue { day04.part2() }.let { (result, time) -> println("Day04::part2 -> $result [$time]") }
}
