package com.nithin.movieapp

import androidx.compose.runtime.remember
import androidx.compose.ui.window.ComposeUIViewController
import com.nithin.movieapp.network.createHttpClient
import com.nithin.movieapp.repository.MoviesRepositoryImpl
import io.ktor.client.engine.darwin.Darwin

fun MainViewController() = ComposeUIViewController {
    App(
        repository = remember {
            MoviesRepositoryImpl(
                httpClient = createHttpClient(engine = Darwin.create())
            )
        }
    )
}