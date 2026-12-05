package aoc.aoc2026

import aoc.ktutils.*
import java.util.LinkedList
import kotlin.math.*
import kotlin.text.split

fun main() {
    execute1(testLines()).let { println("Test:   $it"); check(it, 4268L) }
    execute1(readLines()).let { println("Result: $it"); check(it, answer(1)) }

    execute2(testLines()).let { println("Test:   $it"); check(it, 35332647L) }
    execute2(readLines()).let { println("Result: $it"); check(it, answer(2)) }
}

private fun execute1(input: List<String>): Long {
    val buttons = input.first().split(" ")
    val results = HashSet<Int>()
    press(buttons, results, "", 3, 0)
    return results.sumOf { it.toLong() }
}

private fun press(buttons: List<String>, results: HashSet<Int>, trace: String, presses: Int, current: Int) {

    // println(trace + ": " + current)
    results.add(current)
    if (presses == 0)
        return

    // [*6] [1->9] [9] [3] [0->4] [oct] [bksp] [/3] [*5]
    for (b1 in buttons) {
        if (b1.contains("*"))
            press(buttons, results, trace + b1, presses - 1, current * b1[2].digitToInt())
        else if (b1.contains("/"))
            press(buttons, results, trace + b1, presses - 1, current / b1[2].digitToInt())
        else if (b1.contains("->"))
            press(buttons, results, trace + b1, presses - 1, current.toString().replace(b1[1], b1[4]).toInt())
        else if (b1.contains("oct"))
            press(buttons, results, trace + b1, presses - 1, decimalToOctal(current))
        else if (b1.contains("bksp"))
            press(buttons, results, trace + b1, presses - 1, current / 10)
        else
            press(buttons, results, trace + b1, presses - 1, current * 10 + b1[1].digitToInt())
    }
}

private fun execute2(input: List<String>): Long {

    val buttons = input.first().split(" ")
    val results = HashSet<Int>()
    val queue = LinkedList<Int>()
    queue.add(0)

    while (queue.isNotEmpty()) {
        val current = queue.removeFirst()

        // [*6] [1->9] [9] [3] [0->4] [oct] [bksp] [/3] [*5]
        for (b1 in buttons) {
            val next = when {
                (b1.contains("*")) -> current * b1[2].digitToInt()
                (b1.contains("/")) -> current / b1[2].digitToInt()
                (b1.contains("->")) -> current.toString().replace(b1[1], b1[4]).toInt()
                (b1.contains("oct")) -> decimalToOctal(current)
                (b1.contains("bksp")) -> current / 10
                else -> current * 10 + b1[1].digitToInt()
            }

            if (!results.contains(next) && next <= 9999) {
                results.add(next)
                queue.add(next)
            }
        }
    }

    return results.sumOf { it.toLong() }
}