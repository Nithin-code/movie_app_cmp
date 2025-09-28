package com.nithin.movieapp.view.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.nithin.movieapp.model.Movie
import com.nithin.movieapp.utils.toFormattedDate
import com.nithin.movieapp.view.data.HomeScreenState
import kotlinx.datetime.Clock

@Composable
fun MovieItem(
    movie: HomeScreenState,
    modifier: Modifier = Modifier
){

    Surface(
        shape = RoundedCornerShape(12.dp),
        color = Color.LightGray.copy(alpha = 0.2f)
    ) {

        Row(
            modifier = modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            ImageWithLoader(
                imageUrl = movie.poster_url,
                contentDescription = movie.id
            )

            Spacer(
                modifier = Modifier.width(16.dp)
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Text(
                    text = movie.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )


                Text(
                    text = movie.release_date.toFormattedDate(),
                    fontWeight = FontWeight.Normal,
                    fontSize = 18.sp
                )

                Text(
                    text = "Rating: ${movie.rating.imdb}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )

            }

            IconButton(
                onClick = {

                }
            ){
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "favorite_icon"
                )
            }

        }
    }

}