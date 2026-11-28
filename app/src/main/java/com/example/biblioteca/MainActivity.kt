package com.example.biblioteca

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView

class MainActivity : Activity() {
    private val books = mutableListOf(
        Book("📘 Título 1"),
        Book("📗 Título 2"),
        Book("📕 Título 3"),
        Book("📖 Título 4"),
        Book("📘 Título 5"),
        Book("📗 Título 6"),
        Book("📕 Título 7"),
        Book("📖 Título 8")
    )
    private val visibleBooks = mutableListOf<String>()
    private lateinit var adapter: ArrayAdapter<String>
    private lateinit var searchField: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        searchField = findViewById(R.id.search_field)
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, visibleBooks)
        findViewById<ListView>(R.id.book_list).adapter = adapter
        findViewById<Button>(R.id.add_book_button).setOnClickListener {
            startActivityForResult(Intent(this, AddBookActivity::class.java), ADD_BOOK_REQUEST)
        }

        searchField.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                showBooks(s?.toString().orEmpty())
            }
            override fun afterTextChanged(s: Editable?) = Unit
        })
        showBooks()
    }

    @Deprecated("Use a modern activity result API when adding AndroidX Activity")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == ADD_BOOK_REQUEST && resultCode == RESULT_OK) {
            val title = data?.getStringExtra(AddBookActivity.EXTRA_BOOK_TITLE).orEmpty().trim()
            val author = data?.getStringExtra(AddBookActivity.EXTRA_BOOK_AUTHOR).orEmpty().trim()
            if (title.isNotEmpty()) {
                books.add(Book(title, author))
                showBooks(searchField.text.toString())
            }
        }
    }

    private fun showBooks(query: String = "") {
        val normalizedQuery = query.trim()
        val matches = books
            .filter { it.title.contains(normalizedQuery, ignoreCase = true) ||
                it.author.contains(normalizedQuery, ignoreCase = true) }
            .map(Book::toListLabel)
        adapter.clear()
        adapter.addAll(matches)
    }

    companion object {
        private const val ADD_BOOK_REQUEST = 1
    }
}
