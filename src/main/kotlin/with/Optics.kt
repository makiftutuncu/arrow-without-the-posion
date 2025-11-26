package dev.akif.arrowwithouttheposion.with

import arrow.optics.*

@optics
data class Contact(val name: String, val age: Int, val address: Address) {
    companion object
}

@optics
data class Address(val street: Street, val city: City) {
    companion object
}

@optics
data class Street(val name: String, val number: Int?) {
    companion object
}

@optics
data class City(val name: String, val country: String) {
    companion object
}

fun Contact.withCapitalizedCountry(): Contact =
    Contact.address.city.country.modify(this) { country ->
        country.replaceFirstChar { it.uppercaseChar() }
    }

fun testOptics() {
    val contact = Contact(
        name = "Akif", age = 34, address = Address(
            street = Street(name = "Baker Street", number = 221),
            city = City(name = "London", country = "united Kingdom")
        )
    )

    println(contact.withCapitalizedCountry())
}
