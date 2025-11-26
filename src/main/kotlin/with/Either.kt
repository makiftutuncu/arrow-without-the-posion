package dev.akif.arrowwithouttheposion.with

import arrow.core.*
import arrow.core.raise.*

class User(val name: String, val pass: String)

class Token(val value: String)

interface Repo { fun find(name: String): User? }

val repo = object: Repo { override fun find(name: String): User? = null }

sealed interface LoginError
data object NotFound: LoginError
data object WrongPassword: LoginError

//fun login(name: String, pass: String): Either<LoginError, Token> {
//    val user = repo.find(name) ?: return NotFound.left()
//    if (user.pass != pass) return WrongPassword.left()
//    return Token("some-token").right()
//}

fun login(name: String, pass: String): Either<LoginError, Token> =
    either {
        val user = repo.find(name) ?: raise(NotFound)
        ensure(user.pass == pass) { WrongPassword }
        Token("some-token")
    }


fun testEither() {
    val message = login("akif", "pass")
        .mapLeft {
            when (it) {
                NotFound -> "user is not found"
                WrongPassword -> "password is wrong"
            }
        }
        .map { token -> "Got token: ${token.value}" }
        .getOrElse { error -> "Got error: $error" }
    println(message)
}
