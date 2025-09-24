package com.malism.widget.mvi

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.flowWithLifecycle
import kotlinx.coroutines.flow.Flow

interface SingleEvent

class FailEvent(val code: Int = -1, val msg: String): SingleEvent
class SuccessEvent<T>(val data: T): SingleEvent

@Composable
fun EventListener(
    eventFlow: Flow<SingleEvent>,
    onEach: suspend (event: SingleEvent) -> Unit,
) {
    val lifecycleOwner = LocalLifecycleOwner.current
    LaunchedEffect(Unit) {
        eventFlow
            .flowWithLifecycle(lifecycleOwner.lifecycle, Lifecycle.State.STARTED)
            .collect(onEach)
    }
}