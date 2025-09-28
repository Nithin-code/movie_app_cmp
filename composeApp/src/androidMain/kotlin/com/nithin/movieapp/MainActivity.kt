package com.nithin.movieapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import com.nithin.movieapp.network.createHttpClient
import com.nithin.movieapp.repository.MoviesRepositoryImpl
import io.ktor.client.engine.okhttp.OkHttp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            App(
                repository = remember {
                    MoviesRepositoryImpl(
                        httpClient = createHttpClient(engine = OkHttp.create())
                    )
                }
            )
        }
    }
}

