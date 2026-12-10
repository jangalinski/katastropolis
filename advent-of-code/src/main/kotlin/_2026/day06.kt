package io.github.jangalinski.kata.aoc._2026

import io.github.jangalinski.kata.aoc.AocUtil
import io.github.jangalinski.kata.common.math.Common.println
import io.github.jangalinski.kata.common.math.CommonCollection.allPairs
import org.jgrapht.Graph
import org.jgrapht.alg.connectivity.KosarajuStrongConnectivityInspector
import org.jgrapht.alg.interfaces.StrongConnectivityAlgorithm
import org.jgrapht.alg.shortestpath.DijkstraShortestPath
import org.jgrapht.graph.DefaultDirectedGraph
import org.jgrapht.graph.DefaultEdge


fun main() {
  fun input(test: Boolean = false) = AocUtil.Input(year = 2026, day = 6, test = test)
    .nonEmptyLines
    .map {
      val (id, csv) = it.split("-")
      val ids = csv.split(",").map { it.toInt() }
      id.toInt() to ids
    }


  fun MutableMap<Int, MutableSet<Int>>.add(id: Int, ids: List<Int>) {
    if (this[id] == null) this[id] = mutableSetOf()
    this[id]!!.addAll(ids)
  }

  val c = input(true).fold(mutableMapOf<Int, MutableSet<Int>>()) { acc, (id, ids) ->
    acc.add(id, ids)
    ids.forEach { acc.add(it, listOf(id)) }
    acc
  }

//  c.forEach { println(it) }
//  c.size.println()


  //input(true).println()
//
  val g = input(true).fold(DefaultDirectedGraph<Int, DefaultEdge>(DefaultEdge::class.java)) { graph, (s, t) ->
    graph.apply {
      addVertex(s)
      t.forEach {
        addVertex(it)
        addEdge(s, it)
        addEdge(it, s)
      }
    }
  }

  val edges = c.filter { it.value.size == 2 }.map { it.key  }.allPairs(filterBidirex = true)


  // Prints the shortest path from vertex i to vertex c. This certainly
  // exists for our particular directed graph.
  println("Shortest path from i to c:")
  val dijkstraAlg = DijkstraShortestPath<Int?, DefaultEdge?>(g)
  val iPaths = dijkstraAlg.getPaths(4)
  println(iPaths.getPath(7).toString() + "\n")

  println(edges)


  """
  4--9--2
  |  |  |
  1--6--5
  |  |  |
  3--8--7""".trimIndent().println()
}
