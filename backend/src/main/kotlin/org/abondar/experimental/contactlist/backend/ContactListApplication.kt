package org.abondar.experimental.contactlist.backend

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class ContactListApplication

fun main(args: Array<String>) {
    runApplication<ContactListApplication>(*args)
}
