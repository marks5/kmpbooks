package com.example.cmpBookpedia.book.presentation.book_detail

import com.example.cmpBookpedia.book.domain.Book


sealed interface BookDetailAction {
    data object OnBackClick: BookDetailAction
    data object OnFavoriteClick: BookDetailAction
    data class OnSelectedBookChange(val book: Book): BookDetailAction
}