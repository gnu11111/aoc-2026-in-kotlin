package at.gnu.adventofcode.year2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import kotlin.time.measureTimedValue

class Day04Test {

    private val barcodes = [["rgbrgbrgbr", "?rv", "o??v???y", "??bg?v??", "??b?????", "???"], ["rro??", "?g", "?g???",
        "??r?????", "??g?", "??", "yy?v?o", "???v", "b?g??", "?y??v?or", "????r?o", "??", "?????", "?r??v?r"]]

    private val test = mapOf(
        Day04::part1 to barcodes[0] to 16,
        Day04::part2 to barcodes[1] to 16
    )

    @Test
    fun testMySolution() {
        for ((function, barcodes) in test.keys) {
            val (result, time) = measureTimedValue { function(Day04(barcodes)) }
            println("Day04::${function.name}: ${barcodes.size} barcodes -> $result [$time]")
            assertEquals(test[function to barcodes], result)
        }
    }
}
