package com.nithin.movieapp.result

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun <T> RequestState<T>.DisplayResult(
    modifier: Modifier = Modifier,
    onIdle: (@Composable () -> Unit)? = null,
    onLoading: (@Composable () -> Unit)? = null,
    onError: (@Composable (String) -> Unit)? = null,
    onSuccess: (@Composable (T) -> Unit)? = null,
    animeSpec: ContentTransform = scaleIn(tween(durationMillis = 400))
            + fadeIn(tween(durationMillis = 400)) togetherWith scaleOut(tween(durationMillis = 400))
            + fadeOut(tween(durationMillis = 400)),
    backgroundColor: Color? = null

) {
    AnimatedContent(
        modifier = modifier
            .fillMaxSize()
            .background(color = backgroundColor ?: Color.Unspecified),
        targetState = this,
        transitionSpec = { animeSpec }

    ) { state ->
        Box(
            modifier = modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            when (state) {
                is RequestState.Error -> {
                    onError?.invoke(getErrorMessage())
                }

                RequestState.Idle -> {
                    onIdle?.invoke()
                }

                RequestState.Loading -> {
                    onLoading?.invoke()
                }

                is RequestState.Success -> {
                    onSuccess?.invoke(state.getSuccessData())
                }
            }

        }

    }
}