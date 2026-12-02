package at.gnu.adventofcode.year2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import kotlin.time.measureTimedValue

class Day02Test {

    private val instructions = ["roygbv", "vbgyor", "vvvvvv", "vrvbvg", "groovyyoyo", "roygbvroygbvroygbv"]

    private val test = mapOf(
        Day02::part1 to instructions[0] to 11L,
        Day02::part1 to instructions[1] to 30L,
        Day02::part1 to instructions[2] to 35L,
        Day02::part2 to instructions[3] to 33L,
        Day02::part2 to instructions[4] to 55L,
        Day02::part2 to instructions[5] to 103L
    )

    @Test
    fun testMySolution() {
        for ((function, instructions) in test.keys) {
            val (result, time) = measureTimedValue { function(Day02(instructions)) }
            println("Day02::${function.name}: instrctions '$instructions'  -> $result [$time]")
            assertEquals(test[function to instructions], result)
        }
    }
}
