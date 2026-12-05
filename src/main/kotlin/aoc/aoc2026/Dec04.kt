package aoc.aoc2026

import aoc.ktutils.*
import java.util.LinkedList
import kotlin.math.*

fun main() {
    execute1(testLines(1)).let { println("Test:   $it"); check(it, 16L) }
    execute1(readLines()).let { println("Result: $it") ; check(it, answer(1)) }
    execute2(testLines(2)).let { println("Test:   $it"); check(it, 16L) }
    execute2(readLines()).let { println("Result: $it") ; check(it, answer(2)) }
}

private fun execute1(input: List<String>): Long {

    var total = 0L
    for (line in input) {
        total += instructions(line).length
    }
    return total
}

// BFS - build all possible barcodes, use first match
private fun instructions(barcode: String): String {
    val colors = "roygbv"
    val candidates = LinkedList<String>()
    candidates.add("")
    while (!candidates.isEmpty()) {
        val candidate = candidates.removeFirst()
        if (match(barcode, candidate))
            return candidate
        for (c in colors) {
            candidates.add(candidate + c)
        }
    }
    return ""
}

private fun match(barcode: String, instructions: String): Boolean {
    for (start in 0 until instructions.length) {
        if (match(barcode, instructions, start))
            return true
    }
    return false
}

private fun match(barcode: String, instructions: String, start: Int): Boolean {
    for ((i, c) in barcode.withIndex()) {
        if (c == '?') continue
        if (c == instructions[(start + i) % instructions.length]) continue
        return false
    }
    return true
}

private fun execute2(input: List<String>): Long {

    var barcode = ""
    for (line in input) {
        barcode += line
    }

    // Build index with all required chars
    val index = ArrayList<Pair<Char, Int>>()
    for ((i, c) in barcode.withIndex())
        if (c != '?')
            index.add(c to i)

    // Build up the needed instruction, starting at length 1
    // Use constraint if two chars conflict on the same position
    for (n in 1..barcode.length) {
        val instructions = HashMap<Int, Char>()
        var match = true
        for ((c, i) in index) {
            val pos = i % n
            if (instructions.containsKey(pos) && instructions[pos] != c) {
                match = false
                break
            } else {
                instructions[pos] = c
            }
        }

        if (match)
            return n.toLong()
    }
    return 0L
}