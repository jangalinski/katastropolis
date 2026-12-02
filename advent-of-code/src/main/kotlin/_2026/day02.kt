package io.github.jangalinski.kata.aoc._2026

import io.github.jangalinski.kata.aoc.AocUtil

fun main() {
  // roygbv -> 012345

  /**
   * Read the test line or the secret puzzle input and transform it to a list of ints
   */
  fun input(test: String? = null): List<Int> {
    val seq = "roygbv"
    val input = test ?: AocUtil.Input(2026, 2).nonEmptyLines.single()

    return input.map { seq.indexOf(it) }
  }

  /**
   * Represents a step from one color to another including the distance between them
   */
  fun step(start: Int, end: Int) = Triple(start, end, (end - start).let { if (it > 0) it else it + 6 })

  fun loop(test: String? = null, sort: Boolean = false): Int {
    val input = input(test).toMutableList()
    var cur = 0

    return sequence {
      while (input.isNotEmpty()) {
        if (sort) {
          input.sortByDescending { step(cur, it).third }
        }
        val step = step(cur, input.removeFirst())
        yield(step)
        cur = step.second
      }
    }.sumOf { it.third }
  }

  fun silver(test: String? = null): Int = loop(test)

  fun gold(test: String? = null): Int = loop(test = test, sort = true)


//  silver("roygbv")
//  silver("vbgyor")
//  silver("vvvvvv")
  println(silver())
  //rybryb
//  println(gold("rybryb"))
//  println(gold("vrvbvg"))
//  println(gold("groovyyoyo"))
//  println(gold("roygbvroygbvroygbv"))
  println(gold())
}
