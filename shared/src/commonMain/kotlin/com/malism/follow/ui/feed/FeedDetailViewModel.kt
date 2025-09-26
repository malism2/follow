package com.malism.follow.ui.feed

import com.malism.follow.http.FeedRepository
import com.malism.follow.http.response.Entries
import com.malism.widget.mvi.BaseViewModel
import com.malism.widget.mvi.FailState
import com.malism.widget.mvi.InitIntent
import com.malism.widget.mvi.Intent
import com.malism.widget.mvi.LoadingState
import com.malism.widget.mvi.StateChange
import com.malism.widget.mvi.SuccessState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.merge
import kotlinx.coroutines.flow.onStart

class FeedDetailViewModel(private val id: String): BaseViewModel<FeedDetailViewState>() {
    override fun initial() = FeedDetailViewState()

    override fun processIntent(intent: Flow<Intent>): Flow<StateChange> {
        return merge(
            intent.filterIsInstance<InitIntent>().flatMapConcat { i ->
                FeedRepository.getEntry(id).map { d ->
                    SuccessState(d) as StateChange
                }.onStart { emit(LoadingState()) }
                    .catch { emit(FailState(it.message))}
            }
        )
    }

    override fun reduce(
        change: StateChange,
        old: FeedDetailViewState
    ): FeedDetailViewState {
        return when(change) {
            is SuccessState<*> -> {
                old.copy(isLoadingState = false, data = change.data as? Entries)
            }
            is LoadingState -> old.copy(isLoadingState = true)
            else -> old.copy(isLoadingState = false)
        }
    }
}