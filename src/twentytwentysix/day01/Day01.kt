package twentytwentysix.day01

import readInput

fun main() {
  fun part1(input: List<String>): Int {
    val idMap = mutableMapOf<Int, Int>()

    for (id in input) {
      val idInt = id.toInt()
        idMap[idInt] = idMap.getOrDefault(idInt, 0) + 1
    }

    val sorted = idMap.entries.sortedByDescending { it.value }
    return sorted[0].key * sorted[1].key * sorted[2].key
  }

  fun part2(input: List<String>): Int {
    val idMap = mutableMapOf<Int, Int>()

    for (id in input) {
      val idInt = id.toInt()
      idMap[idInt] = idMap.getOrDefault(idInt, 0) + 1
    }

    val sorted = idMap.entries.sortedBy { it.value }
    return sorted[0].key * sorted[1].key * sorted[2].key
  }

  val input = readInput("twentytwentysix/day01", "Day01_input")
  println(part1(input))
  println(part2(input))
}
