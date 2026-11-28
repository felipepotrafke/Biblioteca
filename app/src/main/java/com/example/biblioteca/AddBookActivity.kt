package com.example.biblioteca

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText

class AddBookActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_book)

        val titleField = findViewById<EditText>(R.id.book_title_field)
        val authorField = findViewById<EditText>(R.id.book_author_field)
        findViewById<Button>(R.id.save_book_button).setOnClickListener {
            val title = titleField.text.toString().trim()
            if (title.isEmpty()) {
                titleField.error = getString(R.string.title_required)
                return@setOnClickListener
            }

            setResult(
                RESULT_OK,
                Intent()
                    .putExtra(EXTRA_BOOK_TITLE, title)
                    .putExtra(EXTRA_BOOK_AUTHOR, authorField.text.toString().trim())
            )
            finish()
        }
    }

    companion object {
        const val EXTRA_BOOK_TITLE = "com.example.biblioteca.BOOK_TITLE"
        const val EXTRA_BOOK_AUTHOR = "com.example.biblioteca.BOOK_AUTHOR"
    }
}
