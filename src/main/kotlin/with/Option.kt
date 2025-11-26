package dev.akif.arrowwithouttheposion.with

import arrow.core.*

fun <A> List<A>.firstOrElse(default: () -> A): A =
    when (val first = firstOrNone()) {
        is None -> default()
        is Some<A> -> first.value
    }

fun testOption() {
    emptyList<Int?>().firstOrElse { -1 }  // -1
    listOf(1, null, 3).firstOrElse { -1 } // 1
    listOf(null, 2, 3).firstOrElse { -1 } // null
}
