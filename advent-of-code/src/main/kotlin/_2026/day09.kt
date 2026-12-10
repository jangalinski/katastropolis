package io.github.jangalinski.kata.aoc._2026

import io.github.jangalinski.kata.aoc.AocUtil
import io.github.jangalinski.kata.aoc._2026.Tile.BottomLeft
import io.github.jangalinski.kata.aoc._2026.Tile.BottomRight
import io.github.jangalinski.kata.aoc._2026.Tile.Companion.ALL_DIRECTIONS
import io.github.jangalinski.kata.aoc._2026.Tile.Horizontal
import io.github.jangalinski.kata.aoc._2026.Tile.TopLeft
import io.github.jangalinski.kata.aoc._2026.Tile.TopRight
import io.github.jangalinski.kata.aoc._2026.Tile.Trace
import io.github.jangalinski.kata.aoc._2026.Tile.Vertical
import io.github.jangalinski.kata.common.math.Common.println
import io.toolisticon.lib.krid.Krid
import io.toolisticon.lib.krid.Krids
import io.toolisticon.lib.krid.Krids.cell
import io.toolisticon.lib.krid.ascii
import io.toolisticon.lib.krid.getValue
import io.toolisticon.lib.krid.model.Cell
import io.toolisticon.lib.krid.model.CellValue
import io.toolisticon.lib.krid.model.step.Direction
import io.toolisticon.lib.krid.plus
import kotlin.collections.setOf

sealed interface Tile {
  sealed interface Trace : Tile {
    val time: Int
  }

  val displayChar: Char

  val connections: Set<Direction>
  val forbidden : Set<Direction> get() = ALL_DIRECTIONS - connections

  data class Broken(val candidates: Set<Trace> = emptySet()) : Tile {
    override val displayChar = '\u2219'

    override val connections: Set<Direction> = candidates.takeUnless { it.isEmpty() }?.flatMap { it.connections }?.toSet() ?: ALL_DIRECTIONS
  }

  data object Vertical : Trace {
    override val time = 2
    override val displayChar: Char = '\u2502'
    override val connections = setOf(Direction.UP, Direction.DOWN)
  }

  data object Horizontal : Trace {
    override val time = 3
    override val displayChar: Char = '\u2500'
    override val connections = setOf(Direction.LEFT, Direction.RIGHT)
  }

  data object TopLeft : Trace {
    override val time = 5
    override val displayChar: Char = '\u250C'
    override val connections = setOf(Direction.DOWN, Direction.RIGHT)
  }

  data object TopRight : Trace {
    override val time = 7
    override val displayChar: Char = '\u2510'
    override val connections = setOf(Direction.DOWN, Direction.LEFT)
  }

  data object BottomRight : Trace {
    override val time = 13
    override val displayChar: Char = '\u2518'
    override val connections = setOf(Direction.UP, Direction.LEFT)
  }

  data object BottomLeft : Trace {
    override val time = 11
    override val displayChar: Char = '\u2514'
    override val connections = setOf(Direction.UP, Direction.RIGHT)
  }

  data object Obstruction : Tile {
    override val displayChar = '\u25A0'
    override val connections = emptySet<Direction>()
  }

  companion object {
    val ALL_DIRECTIONS = setOf(Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT)

    operator fun invoke(krid: String) = Krids.krid(krid, Broken()) { c ->
      when (c) {
        '#' -> Obstruction
        '|' -> Vertical
        '-' -> Horizontal
        '7' -> TopRight
        'L' -> BottomLeft
        'J' -> BottomRight
        'F' -> TopLeft
        else -> Broken()
      }
    }


  }
}

fun main() {

  fun Krid<Tile>.println(): Krid<Tile> = println {
    ascii { it.displayChar }
  }

  fun input(krid: String? = null): Krid<Tile> = Tile((krid ?: AocUtil.Input(year = 2026, day = 9, test = false).contentTrimmed))

  fun Krid<Tile>.neighbors(cell: Cell, withoutObstruction: Boolean = false): List<Pair<Direction, CellValue<Tile>>> =
    ALL_DIRECTIONS.map {
      it to it.singleStep(cell)
    }.filter { this.dimension.isInBounds(it.second) }
      .map { it.first to this.getValue(it.second) }
      .filter { !withoutObstruction || it.second.value !is Tile.Obstruction }

  val traces = setOf(TopLeft, TopRight, BottomLeft, BottomRight, Vertical, Horizontal)
    .associateBy { it.connections }

  fun Krid<Tile>.solve(cell: Cell): Krid<Tile> {
    val v = this.getValue(cell)

    if (v.value !is Tile.Broken) {
      return this
    }

    val neighbors = neighbors(cell, withoutObstruction = true).println()
    val impossible =  neighbors.flatMap { it.second.value.forbidden }.toSet().println()
    val directions = neighbors.map {
      it.first
    }.filterNot { it in impossible}.toSet().println()

    val solution = traces[directions].println()
    if (solution != null) {
      return this + v.copy(value = solution)
    }

    return this
  }

  val krid = input(
    """
    ...#..
......
F...F.
L..7..
......
...#..
  """.trimIndent()
  )//.println()

  krid.solve(cell(0, 0)).println()

  krid.cellValues().fold(krid) { krid, cellValue ->
    krid.solve(cellValue.cell)
  }.println()
  //input().println()
}
