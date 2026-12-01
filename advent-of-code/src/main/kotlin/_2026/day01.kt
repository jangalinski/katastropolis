package io.github.jangalinski.kata.aoc._2026

import io.github.jangalinski.kata.aoc.AocUtil

fun main() {

  fun read(test: Boolean = false): List<Int> = AocUtil.Input(year = 2026, day = 1, test = test)
    .nonEmptyLines
    .map(String::toInt)

  fun List<Int>.take3(asc: Boolean): List<Int> {
    val sortedPairs = this.groupingBy { it }.eachCount()
      .toList()
      .sortedByDescending { it.second }
      .map { it.first }

    return if (asc) sortedPairs.take(3) else sortedPairs.takeLast(3)
  }

  fun List<Int>.multiply() = this.fold(1L) { acc, it -> acc * it }

  fun silver(input: List<Int>) = input.take3(true).multiply()

  fun gold(input: List<Int>) = input.take3(false).multiply()


  println("silver: " + silver(read(false)))
  println("gold: " + gold(read(false)))
}
