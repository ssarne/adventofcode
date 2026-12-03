package aoc.aoc2026

import aoc.ktutils.*
import kotlin.math.*

fun main() {
    execute1(testLines()).let { println("Test:   $it") ; check(it, 1L) }
    execute1(readLines()).let { println("Result: $it") ; check(it, answer(1)) }

    execute2(testLines(1)).let { println("Test:   $it") ; check(it, 1L) }
    execute2(testLines(2)).let { println("Test:   $it") ; check(it, 6L) }
    execute2(testLines(3)).let { println("Test:   $it") ; check(it, 6L) }
    execute2(testLines(4)).let { println("Test:   $it") ; check(it, 5L) }
    execute2(testLines(5)).let { println("Test:   $it") ; check(it, 196L) }
    execute2(testLines(6)).let { println("Test:   $it") ; check(it, 1L) }
    execute2(readLines()).let { println("Result: $it") ; check(it, answer(2)) }
}

private fun execute1(input: List<String>): Long {
    val map = parseCharacterGridToMap(input, '#')
    val size = mapSize(map)
    var squares = 0
    for (x in size.first.x .. size.second.x) {
        for (y in size.first.y .. size.second.y) {
            if (map.get(Point(x, y)) == '#') {
                for (i in 1 .. size.second.x - x) {
                    if (map.get(Point(x + i, y)) == '#'
                        && map.get(Point(x, y + i)) == '#'
                        && map.get(Point(x + i, y + i)) == '#') {
                        squares++
                    }
                }

            }

        }
    }
    return squares.toLong()
}

private fun execute2(input: List<String>): Long {
    val map = parseCharacterGridToMap(input, '#')
    val size = mapSize(map)
    var squares = 0
    for (x in size.first.x .. size.second.x) {
        for (y in size.first.y .. size.second.y) {
            if (map.get(Point(x, y)) == '#') {
                for (dx in 1 .. size.second.x - x) {
                    for (dy in 0 .. size.second.y - y) {
                        if (map.get(Point(x + dx, y + dy)) == '#') {
                            if (map.get(Point(x + dx - dy, y + dx + dy)) == '#') {
                                if (map.get(Point(x - dy, y + dx)) == '#') {
                                    squares++
                                }
                            }
                        }
                    }
                }
            }

        }
    }
    return squares.toLong()
}