package dev.akif.arrowwithouttheposion.without

class User(val name: String, val pass: String)

class Token(val value: String)

interface Repo {
    fun find(name: String): User?
}

val repo = object: Repo {
    override fun find(name: String): User? = null
}

sealed class LoginError(override val message: String): Exception()
class NotFound: LoginError("Not Found")
class WrongPassword: LoginError("Wrong Password")

fun login(name: String, pass: String): Token {
    val user = repo.find(name) ?: throw NotFound()
    if (user.pass != pass) throw WrongPassword()
    return Token("some-token")
}

fun testLogin() {
    val token = login("akif", "pass")
    println("Got token: ${token.value}")
}
