package at.gnu.adventofcode.year2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import kotlin.time.measureTimedValue

class Day01Test {

    private val ids = [57, 57, 55, 57, 76, 78, 57, 45, 43, 78, 43, 76, 43, 78, 57, 45, 57, 76, 43, 43, 76]

    private val test = mapOf(
        Day01::part1 to 186276L,
        Day01::part2 to 193050L
    )

    @Test
    fun testMySolution() {
        for (function in test.keys) {
            val (result, time) = measureTimedValue { function(Day01(ids)) }
            println("Day01::${function.name}: ${ids.size} ids -> $result [$time]")
            assertEquals(test[function], result)
        }
    }
}
