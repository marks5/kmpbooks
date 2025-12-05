package com.example.cmpBookpedia.book.data.network

import com.example.cmpBookpedia.book.data.dto.BookWorkDto
import com.example.cmpBookpedia.book.data.dto.SearchResponseDto
import com.example.cmpBookpedia.core.domain.DataError
import com.example.cmpBookpedia.core.domain.Result


interface RemoteBookDataSource {
    suspend fun searchBooks(
        query: String,
        resultLimit: Int? = null
    ): Result<SearchResponseDto, DataError.Remote>

    suspend fun getBookDetails(bookWorkId: String): Result<BookWorkDto, DataError.Remote>
}