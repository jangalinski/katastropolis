package io.github.jangalinski.kata.aoc._2026

import io.github.jangalinski.kata.aoc.AocUtil
import io.github.jangalinski.kata.common.math.Common.println
import io.toolisticon.lib.krid.Krid
import io.toolisticon.lib.krid.Krids
import io.toolisticon.lib.krid.Krids.cell
import io.toolisticon.lib.krid.ascii
import io.toolisticon.lib.krid.model.Cell

/**
 * Thought process:
 *
 * - min path from @ to S
 * - Krids are large, but clearly separated into subkrids, no overlap
 * - split each multi krid in n subkrids, solve BFS (breadth first) for each
 */
fun main() {
  // parse input
  fun input(test: Boolean = false): List<Krid<Char>> = AocUtil.Input(year = 2026, day = 10, test = test)
    .linesChunkedByEmpty()
    .map { it.joinToString("\n") }
    .map { Krids.krid(it, '.') }

  // check if a subkrid contains @ and S
  fun Krid<Char>.requireValid() = apply {
    require(this.cellValues().map { it.value }.toSet() == setOf('.','#','@','S')) { "Invalid Krid: ${this.ascii()}" }
  }

  // split krid add vertical walls
  fun Krid<Char>.split() =  this.columns().filter { it.values.all { v -> v == '#' } }.map { it.index }
      .windowed(2,1).map { r ->
        val (tl,br) = r.zip(listOf(0, this.height-1)).map { cell(it.first, it.second) }
        this.subKrid(tl, br).requireValid()
      }

  // calc shortest path
  fun Krid<Char>.bfs(): Long {
    val start = this.cellValues().single { it.value == '@' }.cell
    val goal = this.cellValues().single { it.value == 'S' }.cell

    val explored = mutableSetOf(start)
    val q = ArrayDeque<Pair<Cell, Int>>().apply {
      add(start to 0)
    }

    while (q.isNotEmpty()) {
      val current = q.removeFirst()
      if (current.first == goal) {
        return current.second.toLong()
      }
      val neighbors = this.orthogonalAdjacentCellValues(current.first)
        .filter { it.value != '#' && it.cell !in explored }.map { it.cell }
      q.addAll(neighbors.map { it to current.second + 1 })
      explored.addAll(neighbors)
    }
    TODO("never reached when we can find a solution")
  }

  // silver - each krid to subkrid, sum up bfs for each subkrid, multiply - print
  input(true).map { it.split() }.map { it.sumOf(Krid<Char>::bfs) }.fold(1L) { acc, it -> acc * it }.println()

  val i = input()
}
