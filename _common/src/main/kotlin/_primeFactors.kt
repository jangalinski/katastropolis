package io.github.jangalinski.kata.common.math

import arrow.core.MemoizedDeepRecursiveFunction


internal val memoizedPrimeFactors = MemoizedDeepRecursiveFunction<Int, List<Int>> { n ->
  require(n > 0) { "n must be positive" }

  if (n == 1) {
    emptyList()
  } else {
    var divisor = 2
    while (divisor <= n / divisor && n % divisor != 0) divisor++

    if (divisor > n / divisor) {
      listOf(n)
    } else {
      listOf(divisor) + callRecursive(n / divisor)
    }
  }
}
