package com.malism.widget.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.malism.widget.utils.Logger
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
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.filterNot
import kotlinx.coroutines.flow.merge
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.scan
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

interface ViewState

abstract class BaseViewModel<S: ViewState>: ViewModel() {
    private val eventChannel = Channel<SingleEvent>(Channel.UNLIMITED)
    private val intentMutableFlow = MutableSharedFlow<Intent>(extraBufferCapacity = Int.MAX_VALUE)
    private val intentFlow: Flow<Intent> get() = intentMutableFlow.asSharedFlow()

    val singleEvent: Flow<SingleEvent> = eventChannel.receiveAsFlow()
    val viewState: StateFlow<S>

    init {
        val initialValue = initial()
        viewState = toState(processIntent(merge(
            intentFlow.filterIsInstance<InitIntent>().take(1),
            intentFlow.filterNot { it is InitIntent }
        )).onEach {
            Logger.d("stateChange: ${it}")
            processEvent(it)?.apply { sendEvent(this) }
        }.scan(initialValue) {vs, change ->
            reduce(change, vs).apply {
                Logger.d("reduce: ${this}")
            }
        }, initialValue)
        viewModelScope.launch {
            sendIntent(InitIntent())
        }
    }

    abstract fun initial(): S
    override fun onCleared() {
        super.onCleared()
        eventChannel.close()
    }

    suspend fun sendIntent(intent: Intent) = withContext(Dispatchers.IO) {
        intentMutableFlow.emit(intent)
    }

    protected abstract fun processIntent(intent: Flow<Intent>): Flow<StateChange>
    protected open fun processEvent(change: StateChange): SingleEvent? {
        return null
    }
    protected abstract fun reduce(change: StateChange, old: S): S

    fun toState(st: Flow<S>, initialValue: S) = st.stateIn(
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