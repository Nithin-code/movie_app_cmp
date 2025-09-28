package com.nithin.movieapp.repository

import com.nithin.movieapp.model.Movie
import com.nithin.movieapp.network.RestEndPoints
import com.nithin.movieapp.result.RequestState
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.flow

class MoviesRepositoryImpl(
    private val httpClient: HttpClient
) : MovieRepository {

    override suspend fun getALLMovies(): Flow<List<Movie>> {


        val response = try {
            httpClient.get(
                urlString = RestEndPoints.MOVIES_LIST_END_POINT
            )
        } catch (e: Exception) {
            return emptyList<List<Movie>>().asFlow()
        }

        return when (response.status.value) {
            in 200..299 -> {
                val responseBody = response.body<List<Movie>>()
                listOf(responseBody).asFlow()
            }

            else -> {
                emptyList<List<Movie>>().asFlow()
            }
        }

    }

    override fun getAllMoviesList(): Flow<RequestState<List<Movie>>> = flow {

        try {

            val response = httpClient.get(
                urlString = RestEndPoints.MOVIES_LIST_END_POINT
            )

            when (response.status.value) {
                in 200..299 -> {
                    val body  = response.body<List<Movie>>()
                    emit(RequestState.Success(body))
                }

                else -> {
                    emit(RequestState.Error("Error Occurred with status code : ${response.status.value}"))
                }
            }

        } catch (t: Exception) {
            emit(RequestState.Error(t.message.toString()))
        }

    }

}