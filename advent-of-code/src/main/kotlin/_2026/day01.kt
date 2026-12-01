package io.github.jangalinski.kata.aoc._2026

import io.github.jangalinski.kata.aoc.AocUtil
import java.util.SortedMap

fun main() {

  fun read(test: Boolean = false): List<Int> = AocUtil.Input(year = 2026, day = 1, test = test)
    .nonEmptyLines
    .map(String::toInt)

  fun silver(input: List<Int>) = input.groupingBy { it }.eachCount()
    .toList()
    .sortedByDescending { it.second }
    .take(3)
    .map { it.first }
    .fold(1L) { acc, it -> acc * it }

  fun gold(input: List<Int>) = input.groupingBy { it }.eachCount()
    .toList()
    .sortedBy { it.second }
    .take(3)
    .map { it.first }
    .fold(1L) { acc, it -> acc * it }


  //println(silver(read(false)))
  println(gold(read()))
}
