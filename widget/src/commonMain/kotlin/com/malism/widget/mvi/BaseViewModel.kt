package com.malism.widget.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.onFailure
import kotlinx.coroutines.channels.onSuccess
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.filterNot
import kotlinx.coroutines.flow.merge
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.scan
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.launch

interface ViewState

abstract class BaseViewModel<S: ViewState>(initialValue: S): ViewModel() {
    private val eventChannel = Channel<SingleEvent>(Channel.UNLIMITED)
    private val intentMutableFlow = MutableSharedFlow<Intent>(extraBufferCapacity = Int.MAX_VALUE)
    private val intentFlow: Flow<Intent> get() = intentMutableFlow.asSharedFlow()

    val singleEvent: Flow<SingleEvent> = eventChannel.receiveAsFlow()
    val viewState: StateFlow<S>

    init {
        viewState = toState(processIntent(merge(
            intentFlow.filterIsInstance<InitIntent>().take(1),
            intentFlow.filterNot { it is InitIntent }
        )).onEach {
            processEvent(it)?.apply { sendEvent(this) }
        }.scan(initialValue) {vs, change ->
            reduce(change, vs)
        }, initialValue)
        sendIntent(InitIntent())
    }

    override fun onCleared() {
        super.onCleared()
        eventChannel.close()
    }

    fun sendIntent(intent: Intent) {
        viewModelScope.launch(Dispatchers.IO) {
            intentMutableFlow.emit(intent)
        }
    }

    protected abstract fun processIntent(intent: Flow<Intent>): Flow<StateChange>
    protected open fun processEvent(change: StateChange): SingleEvent? {
        if (change is FailState) {
            return FailEvent(
                code = if (change.throwable is DataException) change.throwable.code else -1,
                msg = change.throwable.message ?: ""
            )
        }
        return null
    }
    protected abstract fun reduce(change: StateChange, old: S): S

    private fun toState(st: Flow<S>, initialValue: S) = st.stateIn(
        viewModelScope,
        SharingStarted.Eagerly,
        initialValue
    )

    private suspend fun sendEvent(e: SingleEvent) {
        eventChannel.trySend(e)
            .onSuccess{ }
            .onFailure {  }
            .getOrThrow()
    }
}