package at.gnu.adventofcode.year2026

import kotlin.time.measureTimedValue

class Day03(private val map: List<String>) {

    private val maxX = map.first().length
    private val maxY = map.size

    fun part1(): Int {
        var squares = 0
        for (size in 1 until minOf(maxX, maxY)) {
            for (x in 0 until (maxX - size)) {
                for (y in 0 until (maxY - size)) {
                    if (tree(x, y) && tree(x + size, y) && tree(x + size, y + size) && tree(x, y + size))
                        squares++
                }
            }
        }
        return squares
    }

    fun part2(): Int {
        var squares = 0
        for (size in 1 until minOf(maxX, maxY)) {
            for (x in 0 until (maxX - size)) {
                for (y in 0 until (maxY - size)) {
                    for (offset in 0 until minOf(maxX, maxY)) {
                        if (tree(x, y) &&
                            tree(x + size, y + offset) &&
                            tree(x + size - offset, y + size + offset) &&
                            tree(x - offset, y + size))
                            squares++
                    }
                }
            }
        }
        return squares
    }

    private fun tree(x: Int, y: Int): Boolean =
        map.getOrNull(y)?.getOrNull(x)?.toString()?.equals("#") ?: false
}

fun main() {
    val day03 = Day03(Day03::class.java.getResource("/adventofcode/year2026/Day03.txt")!!.readText()
        .trim().split("\n", "\r\n"))
    measureTimedValue { day03.part1() }.let { (result, time) -> println("Day03::part1 -> $result [$time]") }
    measureTimedValue { day03.part2() }.let { (result, time) -> println("Day03::part2 -> $result [$time]") }
}
