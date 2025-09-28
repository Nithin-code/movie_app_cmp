package com.nithin.movieapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform