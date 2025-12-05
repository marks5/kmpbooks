package com.example.cmpBookpedia

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.example.cmpBookpedia.app.App
import com.example.cmpBookpedia.di.initKoin

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Kotlin App",
    ) {
        initKoin {  }
        App()
    }
}