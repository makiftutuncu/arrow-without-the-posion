package dev.akif.arrowwithouttheposion.without


data class Contact(val name: String, val age: Int, val address: Address)
data class Address(val street: Street, val city: City)
data class Street(val name: String, val number: Int?)
data class City(val name: String, val country: String)

fun Contact.withCapitalizedCountry(): Contact =
    this.copy(
        address = address.copy(
            city = address.city.copy(
                country = address.city.country.replaceFirstChar { it.uppercaseChar() }
            )
        )
    )

fun testNoOptics() {
    val contact = Contact(
        name = "Akif", age = 34, address = Address(
            street = Street(name = "Baker Street", number = 221),
            city = City(name = "London", country = "united Kingdom")
        )
    )

    println(contact.withCapitalizedCountry())
}
