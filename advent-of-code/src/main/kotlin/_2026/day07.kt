package io.github.jangalinski.kata.aoc._2026

import ai.hypergraph.kaliningraph.types.get
import io.github.jangalinski.kata.aoc.AocUtil
import io.github.jangalinski.kata.aoc._2026.Instruction.*
import io.github.jangalinski.kata.common.math.Common.println

private sealed interface Instruction {
  data class Coordinate(val x: Int, val y: Int) : Instruction

  data class Relative(val base: String, val x: Int, val y: Int) : Instruction {

    fun inverse(name: String) : Relative = Relative(name, -x, -y)

  }
  data class Between(val first: String, val second: String) : Instruction

  companion object {
    operator fun invoke(value: String) : Pair<String, Instruction>{
      val name = value.substringBefore(" ")
      val instruction = value.substringAfter(" ")

      return if (instruction.startsWith("is at")) {
        val (x,y) = instruction.removePrefix("is at ").trim().split(",")
        name to Coordinate(x.toInt(), y.toInt())
      } else if (instruction.startsWith("is between")) {
        val (first, second) = instruction.removePrefix("is between ").split(" and ")
        name to Between(first, second)
      } else {
        val (c, base) = instruction.removePrefix("is ").split(" from ")
        val (x,y) = c.split(",").map { it.trim().removePrefix("+") }
        name to Relative(base.trim(), x.toInt(), y.toInt())
      }
    }
  }

}

fun main() {
  fun input(test: Boolean = false): Map<String, Instruction> = AocUtil.Input(year = 2026, day = 7, test = test)
    .nonEmptyLines.associate { Instruction(it) }

  fun Map<String,Instruction>.solve(name: String): Pair<Coordinate, Map<String, Instruction>> {
    return when(val i = this[name]) {
      is Coordinate -> i to this
      is Relative -> {
        val (base, map) = solve(i.base)
        val c = Coordinate(base.x + i.x, base.y + i.y)
        c to this@solve + (name to c)
      }
      is Between -> {
        val (first, map1) = solve(i.first)
        val (second, map2) = map1.solve(i.second)

        val c = Coordinate((first.x + second.x) / 2, (first.y + second.y) / 2)

        c to this@solve + (name to c)
      }

      null -> {
        val rel = this@solve.entries.firstOrNull { it.value is Relative && (it.value as Relative).base == name }
        if (rel != null) {
          val n = rel.key
          val r = (rel.value as Relative).inverse(n)
          val map = this@solve + (n to r)
          map.solve(name)
        } else {
          TODO("$name not found: ${this@solve}")
        }
      }
    }
  }


  //input().solve("X").println()
  //input().solve("RKBB").println()
  //input().solve("WPJHB").println()
  input().entries.flatMap { (k,v)->
    when(v) {
      is Between -> setOf(k, v.first, v.second)
      is Coordinate -> setOf(k)
      is Relative -> setOf(k, v.base)
    }
  }.distinct().sorted().size.println()
}
