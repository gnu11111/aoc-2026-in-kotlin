package at.gnu.adventofcode.year2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import kotlin.time.measureTimedValue

class Day02Test {

    private val test = mapOf(
        Day02::part1 to "roygbv" to 11L,
        Day02::part1 to "vbgyor" to 30L,
        Day02::part1 to "vvvvvv" to 35L,
        Day02::part2 to "vrvbvg" to 33L,
        Day02::part2 to "groovyyoyo" to 55L,
        Day02::part2 to "roygbvroygbvroygbv" to 103L
    )

    @Test
    fun testMySolution() {
        for ((function, instructions) in test.keys) {
            val (result, time) = measureTimedValue { function(Day02(instructions)) }
            println("Day02::${function.name}: instructions '$instructions'  -> $result [$time]")
            assertEquals(test[function to instructions], result)
        }
    }
}
