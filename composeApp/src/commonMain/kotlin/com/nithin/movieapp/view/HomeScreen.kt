package com.nithin.movieapp.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nithin.movieapp.model.Movie
import com.nithin.movieapp.repository.MovieRepository
import com.nithin.movieapp.result.DisplayResult
import com.nithin.movieapp.view.components.MovieItem
import com.nithin.movieapp.viewmodel.MoviesViewModel
import kotlin.collections.emptyList

@Composable
fun HomeScreen(
    movieRepository: MovieRepository
) {

    val moviesViewModel = remember {
        MoviesViewModel(repository = movieRepository)
    }

    val moviesResponse = moviesViewModel.responseState

    val movieData = moviesViewModel.homeScreenState


    moviesResponse.DisplayResult(
        modifier = Modifier
            .fillMaxSize(),

        onLoading = {
            LoadingScreen(errorMessage = null)
        },

        onError = { it ->

            LoadingScreen(
                errorMessage = it
            )
        },

        onSuccess = {

            Scaffold { paddingValues ->
                LazyColumn(
                    modifier = Modifier
                        .padding(top = paddingValues.calculateTopPadding(), bottom = paddingValues.calculateBottomPadding())
                        .padding(horizontal = 16.dp)
                        .fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {

                    items(movieData) { item ->

                        MovieItem(
                            modifier = Modifier.fillParentMaxWidth(),
                            movie = item
                        )

                    }

                }
            }

        },
    )

}