package io.github.jangalinski.kata.common.math

import arrow.core.Cache4kMemoizationCache
import arrow.core.MemoizedDeepRecursiveFunction
import arrow.core.MemoizationCache
import arrow.core.buildCache4K

// TEMP: remove after inspecting memoization behavior.
private class LoggingMemoizationCache<K : Any, V>(
  private val delegate: MemoizationCache<K, V>,
) : MemoizationCache<K, V> {
  override fun get(key: K): V? = delegate.get(key).also { value ->
    println("divisors cache ${if (value == null) "MISS" else "HIT"}: $key")
  }

  override fun set(key: K, value: V): V = delegate.set(key, value)
}

private val divisorsCache = LoggingMemoizationCache(
  Cache4kMemoizationCache(
    buildCache4K<Int, Set<Int>> {
      maximumCacheSize(100_000)
    },
  ),
)

internal val memoizedDivisors = MemoizedDeepRecursiveFunction<Int, Set<Int>> { n ->
  require(n > 0) { "n must be positive" }

  if (n == 1) {
    setOf(1)
  } else {
    var prime = 2
    while (prime <= n / prime && n % prime != 0) prime++
    if (prime > n / prime) prime = n

    var cofactor = n
    var primePower = 1
    while (cofactor % prime == 0) {
      cofactor /= prime
      primePower *= prime
    }

    val cofactorDivisors = callRecursive(cofactor)
    val result = mutableSetOf<Int>()
    var multiplier = 1
    while (true) {
      cofactorDivisors.forEach { result += it * multiplier }
      if (multiplier == primePower) break
      multiplier *= prime
    }
    result
  }
}

internal fun sumOfProperDivisors(n: Int) = memoizedDivisors(n).sum()
