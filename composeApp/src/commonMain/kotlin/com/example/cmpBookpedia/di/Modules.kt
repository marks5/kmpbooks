package com.example.cmpBookpedia.di

import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.example.cmpBookpedia.book.data.database.FavoriteBookDatabase
import com.example.cmpBookpedia.book.data.network.KtorRemoteBookDataSource
import com.example.cmpBookpedia.book.data.network.RemoteBookDataSource
import com.example.cmpBookpedia.book.data.repository.DefaultBookRepository
import com.example.cmpBookpedia.book.domain.BookRepository
import com.example.cmpBookpedia.book.presentation.SelectedBookViewModel
import com.example.cmpBookpedia.book.presentation.book_detail.BookDetailViewModel
import com.example.cmpBookpedia.book.presentation.book_list.BookListViewModel
import com.example.cmpBookpedia.core.data.HttpClientFactory
import com.example.cmpBookpedia.book.data.database.DatabaseFactory
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect val platformModule: Module

val sharedModule = module {
    single { HttpClientFactory.create(get()) }
    singleOf(::KtorRemoteBookDataSource).bind<RemoteBookDataSource>()
    singleOf(::DefaultBookRepository).bind<BookRepository>()

    single {
        get<DatabaseFactory>().create()
            .setDriver(BundledSQLiteDriver())
            .build()
    }
    single { get<FavoriteBookDatabase>().favoriteBookDao }

    viewModelOf(::BookListViewModel)
    viewModelOf(::BookDetailViewModel)
    viewModelOf(::SelectedBookViewModel)
}