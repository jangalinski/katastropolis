package io.github.jangalinski.kata.pe

import io.github.jangalinski.kata.common.math.CommonCollection.permutations

fun main() {

  val permutations = (0..9).toList()
    .permutations()
    .map { it.joinToString("") }
    .sorted()

  print(permutations[999999])
}
