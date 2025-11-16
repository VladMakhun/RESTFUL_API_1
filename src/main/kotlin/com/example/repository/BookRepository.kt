package com.example.repository

import com.example.models.Book

class BookRepository {

    private val books = mutableListOf(
        Book(1, "Harry Potter", "J. K. Rowling"),
        Book(2, "The Hobbit", "J. R. R. Tolkien")
    )

    fun getAll(): List<Book> = books

    fun getById(id: Int): Book? = books.find { it.id == id }

    fun add(book: Book): Book {
        books.add(book)
        return book
    }

    fun delete(id: Int): Boolean {
        return books.removeIf { it.id == id }
    }
}

val bookRepository = BookRepository()
