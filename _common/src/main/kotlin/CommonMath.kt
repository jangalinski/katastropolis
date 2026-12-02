package io.github.jangalinski.kata.common.math

data object CommonMath {

  fun Int.primeFactors(): List<Int> = memoizedPrimeFactors(this)

  fun Int.properDivisors(): List<Int> = memoizedDivisors(this)
    .asSequence()
    .filter { it != this }
    .sorted()
    .toList()

  fun Int.isAbundant() = properDivisors().sum() > this
}
