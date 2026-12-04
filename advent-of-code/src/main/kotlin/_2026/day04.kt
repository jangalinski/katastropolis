package io.github.jangalinski.kata.aoc._2026

import io.github.jangalinski.kata.aoc.AocUtil
import io.github.jangalinski.kata.common.math.Common.println
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope

// red (r), orange (o), yellow (y), green (g), blue (b), and violet (v).
suspend fun main() {
  fun input(test: Boolean = false, part: Int = 1): List<String> =
    AocUtil.Input(year = 2026, day = 4, part = if (part == 2 && !test) 1 else part, test = test).nonEmptyLines.let {
      if (part == 2) listOf(it.joinToString(separator = "")) else it
    }

  /**
   * Produces a barcode from an instruction and checks if it can match the given barcode.
   */
  suspend fun canProduce(barcode: String, instruction: String): Boolean {
    require(barcode.isNotBlank() && instruction.isNotBlank() && instruction.length <= barcode.length)
    val produced = instruction.repeat(1 + (barcode.length / instruction.length)).substring(0, barcode.length)

    return barcode.zip(produced).all { it.first == it.second || it.first == '?' }
  }

  /**
   * Barcode can contain '?', but they dont matter if a repetition of the beginning of the string can reproduce.
   */
  suspend fun solve(barcode: String): String? {
    val max = barcode.indexOfFirst { it == '?' }.takeUnless { it == -1 } ?: barcode.length
    for (i in 1..max) {
      val instruction = barcode.substring(0, i)
      if (canProduce(barcode, instruction)) {
        return instruction
      }
      //if (barcode == instruction) return instruction
    }
    return null
  }

  // returns the shortest instruction possible to print the barcode. Once found, other posible solutions with <= length are ignored.
  suspend fun instructions(
    barcode: String,
    containedColors: Set<Char> = barcode.toCharArray().filter { it != '?' }.toSet(),
    replacement: Char? = null
  ): String =
    coroutineScope {
      require(barcode.isNotBlank())

      // shortcut only applicable when we are not in a replacement recursion
      if (replacement == null && containedColors.size <= 1) {
        return@coroutineScope "${containedColors.firstOrNull() ?: 'r'}"
      }

      // try to solve - no ? left or matched by prefix
      solve(barcode)?.let { return@coroutineScope it }

      // now we are recursing by replacing the first ?
      containedColors.map { color ->
        async {
          instructions(
            barcode = barcode.replaceFirst('?', color),
            containedColors = containedColors,
            replacement = color)
        }
      }.awaitAll().minBy { it.length }
    }

  // silver
  // input().sumOf { instructions(it).length }.println()

  // gold
  input(test = true, part = 2).sumOf { instructions(it).length }.println()

}
