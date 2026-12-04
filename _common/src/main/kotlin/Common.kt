package io.github.jangalinski.kata.common.math

data object Common {

  fun <T: Any?> T.println(fn: (T) -> String = { it.toString() }) : T = also { println(fn(it)) }

}
