package com.example.cmpBookpedia.book.presentation.book_detail

import com.example.cmpBookpedia.book.domain.Book


data class BookDetailState(
    val isLoading: Boolean = true,
    val isFavorite: Boolean = false,
    val book: Book? = null
)