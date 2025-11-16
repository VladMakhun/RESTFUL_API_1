package com.example.routes

import com.example.models.Book
import com.example.repository.bookRepository
import io.ktor.server.routing.*
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.request.*

fun Route.bookRoutes() {

    route("/books") {

        get {
            call.respond(bookRepository.getAll())
        }

        get("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
            if (id == null) {
                call.respond("Invalid ID")
                return@get
            }

            val book = bookRepository.getById(id)
            if (book == null) {
                call.respond("Book not found")
            } else {
                call.respond(book)
            }
        }

        post {
            val newBook = call.receive<Book>()
            val added = bookRepository.add(newBook)
            call.respond(added)
        }

        delete("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
            if (id == null) {
                call.respond("Invalid ID")
                return@delete
            }

            val removed = bookRepository.delete(id)
            if (removed) call.respond("Deleted")
            else call.respond("Not found")
        }
    }
}
