package dev.akif.arrowwithouttheposion.without

fun <A> List<A>.firstOrElse(default: () -> A): A =
    firstOrNull() ?: default()

fun main() {
    emptyList<Int?>().firstOrElse { -1 }  // -1
    listOf(1, null, 3).firstOrElse { -1 } // 1
    listOf(null, 2, 3).firstOrElse { -1 } // -1
}
