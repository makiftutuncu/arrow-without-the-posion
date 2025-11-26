package dev.akif.arrowwithouttheposion.with

import arrow.core.*
import arrow.core.raise.*

sealed interface ValidationError
data object EmptyName: ValidationError
data class WrongAge(val age: Int): ValidationError

@ConsistentCopyVisibility
data class Person private constructor(val name: String, val age: Int) {
    companion object {
        @OptIn(ExperimentalRaiseAccumulateApi::class)
        operator fun invoke(name: String, age: Int): EitherNel<ValidationError, Person> =
            either {
                accumulate {
                    ensureOrAccumulate(name.isNotEmpty()) { EmptyName }
                    ensureOrAccumulate(age >= 0) { WrongAge(age) }
                    Person(name, age)
                }
            }
    }
}

fun testEitherNel() {
    val p1 = Person("", -1)     // Left(nonEmptyListOf(EmptyName, NegativeAge(-1)))
    val p2 = Person("Akif", -1) // Left(nonEmptyListOf(NegativeAge(-1)))
    val p3 = Person("Akif", 34) // Right(Person(...))

    p3.getOrElse { throw Exception("Cannot construct person: $it") }
}
