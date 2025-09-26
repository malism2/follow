package com.malism.follow.ui.found

import com.malism.follow.http.DiscoverRepository
import com.malism.follow.http.response.Trending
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

class FoundViewModel: BaseViewModel<FoundViewState>() {
    override fun initial() = FoundViewState()

    override fun processIntent(intent: Flow<Intent>): Flow<StateChange> {
        return merge(
            intent.filterIsInstance<InitIntent>().flatMapConcat { i ->
                DiscoverRepository.getTrending(-1).map { d ->
                    SuccessState(d) as StateChange
                }
            }.onStart { emit(LoadingState()) }
                .catch { emit(FailState(it.message))}
        )
    }

    override fun reduce(
        change: StateChange,
        old: FoundViewState
    ): FoundViewState {
        return when(change) {
            is SuccessState<*> -> old.copy(isLoading = false, trending = change.data as? List<Trending>?)
            is LoadingState -> old.copy(isLoading = true)
            else -> old.copy(isLoading = false)
        }
    }
}