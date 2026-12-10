package io.github.jangalinski.kata.common.math

data object CommonCollection {

  fun <T> Collection<T>.allPairs(
    filterBidirex: Boolean = false,
    includeSelfPairs: Boolean = false,
  ): List<Pair<T, T>> {
    val items = toList()
    return buildList {
      for (i in items.indices) {
        val firstSecondIndex = if (filterBidirex) i else 0
        for (j in firstSecondIndex until items.size) {
          if (i != j || includeSelfPairs) {
            if (includeSelfPairs || items[i] != items[j]) {
              add(items[i] to items[j])
            }
          }
        }
      }
    }
  }


  fun <T> List<T>.permutations(): Set<List<T>> {
    if (this.isEmpty()) return setOf(emptyList())

    val result: MutableSet<List<T>> = mutableSetOf()
    for (i in this.indices) {
      val list = this - this[i]
      list.permutations().forEach { item ->
        result.add(item + this[i])
      }
    }
    return result
  }

  fun <T> Set<T>.combinations(length: Int): Collection<List<T>> {

    fun iterate(result : List<T>, steps: Int) : Collection<List<T>> {
      if (steps == 0) {
        return setOf(result)
      }

      return this.flatMap { iterate(result + it, steps - 1) }
    }

    return iterate(emptyList(), length)
  }
}
