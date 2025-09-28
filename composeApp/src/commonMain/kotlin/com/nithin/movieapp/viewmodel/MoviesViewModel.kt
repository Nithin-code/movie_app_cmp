package com.nithin.movieapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nithin.movieapp.model.Movie
import com.nithin.movieapp.repository.MovieRepository
import com.nithin.movieapp.result.RequestState
import com.nithin.movieapp.view.data.HomeScreenState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MoviesViewModel(
    val repository: MovieRepository
) : ViewModel() {

//    var moviesList = MutableStateFlow(emptyList<Movie>())
//
//    init {
//        getALLMoviesList()
//    }
//
//    private fun getALLMoviesList() {
//        viewModelScope.launch {
//            repository.getALLMovies().collect { movies ->
//
//                moviesList.update {
//                    movies
//                }
//
//            }
//        }
//    }

    var homeScreenState by mutableStateOf(emptyList<HomeScreenState>())

    var responseState: RequestState<Unit> by mutableStateOf(RequestState.Loading)

    val moviesListResponse = repository
        .getAllMoviesList()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = RequestState.Loading
        )


    init {
        getAllMovies()
    }

    private fun getAllMovies() {
        viewModelScope.launch {
            moviesListResponse.collect { requestState ->
                if (requestState.isSuccess()) {
                    val response = requestState.getSuccessData().map { movie ->
                        movie.toHomeScreenData()
                    }
                    homeScreenState = response
                    responseState = RequestState.Success(Unit)
                } else if (requestState.isError())  {
                    println(requestState.getErrorMessage())
                    homeScreenState = emptyList()
                    responseState = RequestState.Error(requestState.getErrorMessage())
                }
            }
        }
    }

}

fun Movie.toHomeScreenData(): HomeScreenState {
    return HomeScreenState(
        id = id,
        createdAt = createdAt,
        title = title,
        genre = genre,
        rating = rating,
        release_date = release_date,
        poster_url = poster_url,
        duration_minutes = duration_minutes,
        director = director,
        cast = cast,
        box_office_usd = box_office_usd,
        description = description,
        isBookMarked = false
    )
}

