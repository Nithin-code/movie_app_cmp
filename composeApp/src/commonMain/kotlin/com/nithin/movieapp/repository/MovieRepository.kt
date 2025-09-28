package com.nithin.movieapp.repository

import com.nithin.movieapp.model.Movie
import com.nithin.movieapp.result.RequestState
import kotlinx.coroutines.flow.Flow

interface MovieRepository {

    suspend fun getALLMovies() : Flow<List<Movie>>

    fun getAllMoviesList() : Flow<RequestState<List<Movie>>>

}