package io.github.jangalinski.kata.aoc._2026

import arrow.core.MemoizedDeepRecursiveFunction
import io.github.jangalinski.kata.aoc.AocUtil
import io.github.jangalinski.kata.common.math.Common.println
import io.github.jangalinski.kata.common.math.CommonCollection.combinations

private sealed interface Button : (String) -> String {

  data object NOOP : Button {
    override fun invoke(input: String): String = input
  }

  // [A]: When pressed, appends A to the displayed value. (If the displayed value was 0, it is replaced with A instead.) So, if the screen currently shows 0, pushing [3] once would change the value to 3, and pushing it a second time would change the value to 33.
  @JvmInline
  value class APPEND(val value: String) : Button {
    override fun invoke(input: String): String = if (input == "0")
      value
    else if (input.length == 4) NOOP(input)
    else input + value
  }

  //[*A]: When pressed, multiplies the displayed value by A. If the screen currently shows 0, pushing [*11] once would leave the value as 0; if the screen currently shows 123, pushing [*11] would change the value to 1353.
  @JvmInline
  value class MULTIPLY(val value: Int) : Button {
    override fun invoke(input: String): String = (input.toInt() * value).takeIf { it < 10000 }?.toString() ?: NOOP(input)
  }

  //[/A]: When pressed, divides the displayed value by A, rounded down. If the screen currently shows 118, pushing [/7] would change the value to 16; pushing [/7] again would change the value to 2.
  @JvmInline
  value class DIVIDE(val value: Int) : Button {
    override fun invoke(input: String): String = (input.toInt() / value).toString()
  }

  //[A->B]: When pressed, replaces all instances of A in the displayed value with B. If the screen currently shows 101, pushing [1->8] would change the value to 808. If the screen currently shows 0, pushing [0->8] would change the value to 8.
  data class REPLACE(val source: Char, val target: Char) : Button {
    override fun invoke(input: String): String = input.replace(source, target)
  }

  //[oct]: When pressed, replaces the displayed value with the digits of its octal representation. If the screen currently shows 123, pushing [oct] would change the value to 173; pushing [oct] a second time would change the value to 255.
  data object OCT : Button {
    override fun invoke(input: String): String = input.toInt().toString(8).takeIf { it.length <= 4 } ?: NOOP(input)
  }

  //[bksp]: When pressed, removes the rightmost digit of the displayed value.
  // (If the displayed value only had one digit, the value becomes 0 instead.) If the screen currently shows 26, pushing [bksp] would change the value to 2; pushing [bksp] a second time would change the value to 0, and pushing [bksp] again would leave the value as 0.
  data object BKSP : Button {
    override fun invoke(input: String): String = if (input.length == 1) "0" else input.dropLast(1)
  }

  companion object {

    val stepper = MemoizedDeepRecursiveFunction<Pair<Button, String>, String> {
        (b,i) -> b.invoke(i)
    }

    operator fun invoke(input: String): Button {
      return if ("bksp" == input) {
        BKSP
      } else if ("oct" == input) {
        OCT
      } else if (input.contains('>')) {
        val (s, t) = input.split("->")
        REPLACE(s.single(), t.single())
      } else if (input.startsWith("/")) {
        DIVIDE(input.removePrefix("/").single().digitToInt())
      } else if (input.startsWith("*")) {
        MULTIPLY(input.removePrefix("*").single().digitToInt())
      } else {
        APPEND(input)
      }
    }
  }
}


fun main() {
  fun input(test: Boolean = false) = AocUtil.Input(year = 2026, day = 5, test = test).contentTrimmed
  fun String.parse(): List<Button> = split(" ").map { it.removePrefix("[").removeSuffix("]").lowercase() }
    .map { Button(it) }

  fun silver(test: Boolean = false) = (input().parse() + Button.NOOP).toSet()
    .combinations(3)
    .map {
      it.fold("0") { acc, button -> Button.stepper(button to acc) }.toInt()
    }.distinct().sum()


  val step = MemoizedDeepRecursiveFunction<Pair<Button, String>, String> {
      (b,i) -> b.invoke(i)
  }



  silver().println()
}

//35332647
