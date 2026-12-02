package io.github.jangalinski.kata.pe

import io.github.jangalinski.kata.common.math.CommonCollection.allPairs
import io.github.jangalinski.kata.common.math.CommonMath.isAbundant
import io.github.jangalinski.kata.common.math.CommonMath.primeFactors
import io.github.jangalinski.kata.common.math.CommonMath.properDivisors

fun main() {
  val upper = 28123
  val all = (1 .. upper)
  val abundantNumbers = all.filter { it.isAbundant() }

  val pairs = abundantNumbers.allPairs(includeSelfPairs = true, filterBidirex = true)

  val possibleSums = pairs.map { it.first + it.second }
    .filter { it <= upper }
    .toSet()

  println(all.filter { !possibleSums.contains(it) }.sum())
}
