package twentytwentysix.day02

import readInput

fun main() {
    fun part1(input: List<String>): Int {
        val sequence = "roygbv".toList()
        val program = input[0].toList()
        var steps = 0
        var currChar = 'r'
        for (nextChar in program) {
            val currIndex = sequence.indexOf(currChar)
            val nextIndex = sequence.indexOf(nextChar)

            steps += if (nextIndex > currIndex) {
                nextIndex - currIndex
            } else {
                6 - currIndex + nextIndex
            }

            currChar = nextChar
        }
        return steps
    }

    fun part2(input: List<String>): Int {
        val sequence = "roygbv".toList()
        val groupedWaypoints = input[0].toList().groupBy { it }
        val program = groupedWaypoints['r'].orEmpty() + groupedWaypoints['v'].orEmpty() + groupedWaypoints['b'].orEmpty() + groupedWaypoints['g'].orEmpty() + groupedWaypoints['y'].orEmpty() + groupedWaypoints['o'].orEmpty()
        var steps = 0
        var currChar = 'r'
        for (nextChar in program) {
            val currIndex = sequence.indexOf(currChar)
            val nextIndex = sequence.indexOf(nextChar)

            steps += if (nextIndex > currIndex) {
                nextIndex - currIndex
            } else {
                6 - currIndex + nextIndex
            }

            currChar = nextChar
        }
        return steps
    }

    val input = readInput("twentytwentysix/day02", "Day02_input")
    println(part1(input))
    println(part2(input))
}
