package io.github.jangalinski.kata.common.math

data object Common {

  fun <T> T.println() = also { println(it) }

}
