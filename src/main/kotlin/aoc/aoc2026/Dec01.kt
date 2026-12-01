package aoc.aoc2026

import aoc.ktutils.*
import kotlin.math.*

fun main() {
    execute1(testLines()).let { println("Test:   $it") ; check(it, 186276L) }
    execute1(readLines()).let { println("Result: $it") ; check(it, answer(1)) }

    execute2(testLines()).let { println("Test:   $it") ; check(it, 193050L) }
    execute2(readLines()).let { println("Result: $it") ; check(it, answer(2)) }
}

private fun execute1(input: List<String>): Long {
    val numbers = frequency(input)
    val sorted = numbers.toList().sortedByDescending { it.second }
    return 1L * sorted[0].first * sorted[1].first * sorted[2].first
}

private fun execute2(input: List<String>): Long {
    val numbers = frequency(input)
    val sorted = numbers.toList().sortedBy { it.second }
    return 1L * sorted[0].first * sorted[1].first * sorted[2].first
}
