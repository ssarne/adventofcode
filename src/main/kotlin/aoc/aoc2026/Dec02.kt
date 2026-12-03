package aoc.aoc2026

import aoc.ktutils.*

fun main() {
    execute1(testLines()).let { println("Test:   $it") ; check(it, 16L) }
    execute1(readLines()).let { println("Result: $it") ; check(it, answer(1)) }

    execute2(testLines()).let { println("Test:   $it") ; check(it, 25L) }
    execute2(readLines()).let { println("Result: $it") ; check(it, answer(2)) }
}

private fun execute1(input: List<String>): Long {
    return distance(input.first())
}

private fun distance(program: String): Long {
    val waypoints = "roygbv"
    var sum = 0L
    var pos = 0
    for (c in program.toCharArray()) {
        val i = waypoints.indexOf(c.toString())
        sum += if (i > pos) i - pos else i + waypoints.length - pos
        pos = i
    }
    return sum
}

private fun execute2(input: List<String>): Long {
    val waypoints = "roygbv"
    val selection = waypoints.first() + waypoints.substring(1).reversed()
    val numbers = frequency(input.first())
    var program = ""

    for (c in selection) {
        if (numbers.containsKey(c)) {
            for (i in 0 until numbers[c]!!) {
                program += c
            }
        }
    }

    return distance(program)
}
