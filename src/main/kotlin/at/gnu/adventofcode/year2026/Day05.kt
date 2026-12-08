package at.gnu.adventofcode.year2026

import com.github.michaelbull.itertools.permutationsWithReplacement
import kotlin.time.measureTimedValue

class Day05(buttons: List<String>) {

    sealed interface Button
    data class Value(val a: Int) : Button
    data class Multiply(val a: Int) : Button
    data class Divide(val a: Int) : Button
    data class Replace(val a: Int, val b: Int) : Button
    data object Octal : Button
    data object Backspace : Button

    private val buttons = buttons.map {
        val text = it.drop(1).dropLast(1)
        when {
            text == "oct" -> Octal
            text == "bksp" -> Backspace
            text.startsWith("*") -> Multiply(text.drop(1).toInt())
            text.startsWith("/") -> Divide(text.drop(1).toInt())
            text.contains("->") -> Replace(text.substringBefore("->").toInt(), text.substringAfter("->").toInt())
            else -> Value(text.toInt())
        }
    }


    fun part1(): Int =
        buttons.permutationsWithReplacement(k = 3).fold(setOf<Int>()) { acc, buttons ->
            acc + displayAfterPressing(buttons)
        }.sum()

    fun part2(): Int {
        val visited = mutableSetOf<Int>()
        val queue = ArrayDeque<Int>()
        queue.add(0)
        while (queue.isNotEmpty()) {
            val display = queue.removeFirst()
            for (button in buttons) {
                val newDisplay = display.newValueAfterPressing(button)
                if ((newDisplay in 0..9999) && visited.add(newDisplay))
                    queue.add(newDisplay)
            }
        }
        return visited.sum()
    }


    private fun displayAfterPressing(buttons: List<Button>) =
        buttons.fold(0) { display, button -> display.newValueAfterPressing(button) }

    private fun Int.newValueAfterPressing(button: Button) =
        when (button) {
            is Value -> (10 * this) + button.a
            is Multiply -> this * button.a
            is Divide -> this / button.a
            is Replace -> this.toString().replace(button.a.toString(), button.b.toString()).toInt()
            is Backspace -> this / 10
            is Octal -> this.toString(8).toInt()
        }
}


fun main() {
    val day05 = Day05(Day05::class.java.getResource("/adventofcode/year2026/Day05.txt")!!.readText().trim().split(" "))
    measureTimedValue { day05.part1() }.let { (result, time) -> println("Day05::part1 -> $result [$time]") }
    measureTimedValue { day05.part2() }.let { (result, time) -> println("Day05::part2 -> $result [$time]") }
}
