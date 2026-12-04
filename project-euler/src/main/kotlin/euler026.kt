package io.github.jangalinski.kata.pe

import java.math.BigDecimal
import java.math.RoundingMode

fun main() {
  val numbers = (2..<1000)
    .asSequence()
    .filter { it % 2 != 0 }
    .filter { it % 5 != 0 }
    .map { BigDecimal.valueOf(it.toDouble()) }
    .map { it to BigDecimal.ONE.divide(it, 2000, RoundingMode.HALF_UP) }
    .map { it.first to it.second.movePointRight(2000).toString().reversed() }
    .toList()

  fun String.findSequence() {
    val half = this.length / 2
//    sequence {
//      (0..half).forEach {
//        this@findSequence.substring(it, it + 1)
//      }
//    }
  }
}

