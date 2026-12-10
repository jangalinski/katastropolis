package io.github.jangalinski.kata.aoc._2026

import io.github.jangalinski.kata.aoc.AocUtil
import io.github.jangalinski.kata.common.math.Common.println

fun main() {
  val goldOffest = 100_000_000_000_000L
  fun input(test: Boolean = false) : Triple<String,Int,Int> = AocUtil.Input(year = 2026, day = 8, test = test)
    .nonEmptyLines
    .map { it.substringAfter(":").trim() }
    .let {
      val (p,s,l) = it
      Triple(p, s.toInt(), l.toInt())
    }

  val input = input()

  val steps = mutableListOf<String>()
  val list = input.first.toMutableList()
  var n = 0

  while(list.size < input.second -1 + input.third) {
    list += list.subList(n, (n + ++n)).reversed()
    steps.add(String(list.toCharArray()))
  }

  list.subList(input.second -1, input.second -1 + input.third).let{String(it.toCharArray())}.println()

  steps.forEach {
    println(it)
  }
}
