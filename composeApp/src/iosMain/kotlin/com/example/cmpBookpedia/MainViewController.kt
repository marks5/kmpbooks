package com.example.cmpBookpedia

import androidx.compose.ui.window.ComposeUIViewController
import com.example.cmpBookpedia.app.App
import com.example.cmpBookpedia.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) {
    App()
}