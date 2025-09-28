package com.nithin.movieapp.utils

import io.ktor.client.request.invoke
import kotlinx.datetime.Instant
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format
import kotlinx.datetime.format.DateTimeFormat
import kotlinx.datetime.format.char
import kotlinx.datetime.toLocalDateTime

object Utils {



}

// u can use format: String = "dd/MM/yyyy HH:mm:ss"
fun Long.toFormattedDate(
    format: String = "dd/MM/yyyy"
): String{

    val instant = Instant.fromEpochSeconds(this)
    val localDateTime = instant.toLocalDateTime(TimeZone.currentSystemDefault())


    // You can define a custom format or use predefined ones
    val customFormat = LocalDate.Format {
        dayOfMonth()
        char('/')
        monthNumber()
        char('/')
        year()
    }

    return localDateTime.toString()

}