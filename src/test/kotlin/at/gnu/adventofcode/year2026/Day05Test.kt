package at.gnu.adventofcode.year2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import kotlin.time.measureTimedValue

class Day05Test {

    private val buttons = ["[9]", "[*9]", "[/2]", "[1->9]", "[oct]", "[bksp]"]

    private val test = mapOf(
        Day05::part1 to 4268,
        Day05::part2 to 35332647
    )

    @Test
    fun testMySolution() {
        for (function in test.keys) {
            val (result, time) = measureTimedValue { function(Day05(buttons)) }
            println("Day05::${function.name}: ${buttons.size} buttons -> $result [$time]")
            assertEquals(test[function], result)
        }
    }
}
