package io.github.jangalinski.kata.pe

import arrow.core.MemoizedDeepRecursiveFunction
import java.math.BigInteger

fun main() {
  val threshold = BigInteger("9".repeat(999))

  val fibonacci = MemoizedDeepRecursiveFunction<Int, BigInteger> { n ->
    when (n) {
      0 -> BigInteger.ZERO
      1 -> BigInteger.ONE
      else -> callRecursive(n - 1) + callRecursive(n - 2)
    }
  }

  var i = 1
  while (fibonacci(i) < threshold) {
    i++
  }

  println(i)

}
