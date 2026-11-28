package com.example.biblioteca

data class Book(val title: String, val author: String = "") {
    fun toListLabel(): String =
        if (author.isBlank()) title else "$title — $author"
}
