package at.gnu.adventofcode.year2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import kotlin.time.measureTimedValue

class Day03Test {

    private val test = mapOf(
        Day03::part1 to ["#...#", ".....", ".....", ".....", "#...#"] to 1,
        Day03::part1 to [".#..#", ".....", ".....", ".#..#", "....."] to 1,
        Day03::part1 to [".....", ".....", ".##..", ".##..", "....."] to 1,
        Day03::part1 to ["#.###", ".##.#", "##.##", ".#.#.", ".##.#"] to 1,
        Day03::part1 to ["#..#", ".##.", ".##.", "#..#"] to 2,
        Day03::part1 to ["#...#", ".....", "..#.#", ".....", "#.#.#"] to 2,
        Day03::part1 to ["#...#..", ".......", "..#...#", ".......", "#...#..", ".......", "..#...#"] to 2,
        Day03::part1 to [".##..", ".##.#", ".....", "#.##.", "..##."] to 2,
        Day03::part1 to ["#.#.#", ".....", "#.#.#", ".....", "#.#.#"] to 5,
        Day03::part1 to ["#####", "#####", "#####", "#####", "#####"] to 30,
        Day03::part2 to ["#...#", ".....", ".....", ".....", "#...#"] to 1,
        Day03::part2 to [".#...", "....#", ".....", "#....", "...#."] to 1,
        Day03::part2 to ["..#..", ".....", "#...#", ".....", "..#.."] to 1,
        Day03::part2 to ["....#..", ".......", "#......", ".......", "......#", ".......", "..#...."] to 1,
        Day03::part2 to ["#..#..#", ".......", ".......", "#..#..#", ".......", ".......", "#..#..#"] to 6,
        Day03::part2 to ["..#....", "....#..", ".#....#", "...#...", "#....#.", "..#....", "....#.."] to 6,
        Day03::part2 to ["#.###", ".##.#", "##.##", ".#.#.", ".##.#"] to 5,
        Day03::part2 to ["#######", "#######", "#######", "#######", "#######", "#######", "#######"] to 196,
    )

    @Test
    fun testMySolution() {
        for ((function, map) in test.keys) {
            val (result, time) = measureTimedValue { function(Day03(map)) }
            println("Day03::${function.name}: ${map.size}x${map.first().length} map -> $result [$time]")
            assertEquals(test[function to map], result)
        }
    }
}
