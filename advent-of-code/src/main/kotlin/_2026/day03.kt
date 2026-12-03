package io.github.jangalinski.kata.aoc._2026

import io.github.jangalinski.kata.aoc.AocUtil
import io.github.jangalinski.kata.common.math.Common.println
import io.toolisticon.lib.krid.Krid
import io.toolisticon.lib.krid.Krids
import io.toolisticon.lib.krid.getValue
import io.toolisticon.lib.krid.model.Cell
import io.toolisticon.lib.krid.model.Dimension
import kotlin.math.max

fun main() {

  // transform input to boolean krid
  fun String.booleanKrid(): Krid<Boolean> = Krids.krid(string = this, emptyElement = false) { it == '#' }

  // find all trees in krid
  fun Krid<Boolean>.trees() = this.cellValues().filter { it.value }.map { it.cell }.toSet()

  // for set reduction, sort cells from top left to bottom right
  fun Collection<Cell>.sortSquares(): List<Cell> = sortedBy { it.x }.sortedBy { it.y }

  // filter cells that are within bounds of dimension
  fun List<Cell>.filterInBound(dimension: Dimension) = if (all { dimension.isInBounds(it) }) this else emptyList()

  fun potentialSquares(cell: Cell, size: Int, rotation: Int): List<Cell> {
    //if (size <= 1 || rotation > size - 1) return emptyList()

    return listOf(
      cell,
      cell + Cell(size - rotation, rotation),
      cell + Cell(size - (2 * rotation), size),
      cell + Cell(-rotation, size - rotation),
    ).sortSquares()
  }

  fun Krid<Boolean>.squares(cell: Cell, rotation: Boolean = false): List<List<Cell>> = buildList {
    (2..max(this@squares.dimension.width, this@squares.dimension.height)).forEach { size ->
      add(potentialSquares(cell, size, 0).filterInBound(this@squares.dimension))

      if (rotation) {
        (1..<size).forEach { rotation ->
          add(potentialSquares(cell, size, rotation).filterInBound(this@squares.dimension))
        }
      }
    }
  }.filter { it.isNotEmpty() }
    .filter { list -> list.all { this@squares.getValue(it).value } }

  fun Krid<Boolean>.squares(rotation: Boolean = false): List<List<Cell>> =
    trees().flatMap { squares(it, rotation) }


  val y = AocUtil.Input(2026,3).contentTrimmed.booleanKrid().squares(true)
  val x = """
   #####
#####
#####
#####
#####
  """.trimIndent().booleanKrid().squares().also {
    it.forEach { println(it) }
  }

  println(x.size)
  println(y.size)

//println(trees.flatMap { squares(it) })
//println(input(11).ascii { if (it) '#' else '.' })

  //input().squares()

  /*"""
    #.###
    .##.#
    ##.##
    .#.#.
    .##.#
  """.trimIndent().booleanKrid().squares(rotation = true)//.also { println(it) }

  """
    #...#
.....
.....
.....
#...#
  """.trimIndent().booleanKrid().trees()//.also { println(it) }

  // r=0 [Cell(x=0, y=0), Cell(x=4, y=0), Cell(x=0, y=4), Cell(x=4, y=4)]
  // r=1 [Cell(x=0, y=0), Cell(x=3, y=1), Cell(x=-1, y=3), Cell(x=2, y=4)]
  // r=2 [Cell(x=0, y=0), Cell(x=-2, y=2), Cell(x=2, y=2), Cell(x=0, y=4)]
  // r=4 [Cell(x=0, y=0), Cell(x=-4, y=2), Cell(x=2, y=4), Cell(x=-2, y=6)]

  fun squares(cell: Cell, size: Int, rotation: Int): List<Cell> {
    if (size <= 1 || rotation > size - 2) return emptyList()

    return listOf(
      cell,
      cell + Cell(size - rotation, rotation),
      cell + Cell(size - (2 * rotation), size),
      cell + Cell(-rotation, size - rotation),
    ).sortSquares()
  }



  require(
    """
    #...#
    .....
    .....
    .....
    #...#
  """.trimIndent().booleanKrid().trees().sortSquares().also { println(it) }
      ==
      squares(Cell(0, 0), 4, 0).also { println(it) })
  println("==")
  require(
    """
    .#...
    ....#
    .....
    #....
    ...#.
  """.trimIndent().booleanKrid().trees().sortSquares().also { println(it) }
      ==
      squares(Cell(1, 0), 4, 1).also { println(it) })

  println("==")
  require(
    """
    ....#..
.......
#......
.......
......#
.......
..#....
  """.trimIndent().booleanKrid().trees().sortSquares().also { println(it) }
      ==
      squares(Cell(4, 0), 6, 4).also { println(it) })
*/

}
