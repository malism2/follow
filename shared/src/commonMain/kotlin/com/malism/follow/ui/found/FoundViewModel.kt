package com.malism.follow.ui.found

import com.malism.follow.http.DiscoverRepository
import com.malism.widget.mvi.BaseViewModel
import com.malism.widget.mvi.FailState
import com.malism.widget.mvi.InitIntent
import com.malism.widget.mvi.Intent
import com.malism.widget.mvi.LoadingState
import com.malism.widget.mvi.RefreshIntent
import com.malism.widget.mvi.StateChange
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.merge
import kotlinx.coroutines.flow.onStart

class FoundViewModel: BaseViewModel<FoundViewState>(FoundViewState()) {

    override fun processIntent(intent: Flow<Intent>): Flow<StateChange> {
        return merge(
            intent.filter { it is InitIntent || it is RefreshIntent }.flatMapConcat { _ ->
                DiscoverRepository.getTrending(-1).map { d ->
                    FoundTradingState(d) as StateChange
                }.onStart {
                    emit(LoadingState())
                }.catch {
                    emit(FailState(it))
                }
            }
        )
    }

    override fun reduce(
        change: StateChange,
        old: FoundViewState
    ): FoundViewState {
        return when(change) {
            is FoundTradingState -> old.copy(isLoading = false, trending = change.data)
            is LoadingState -> old.copy(isLoading = true)
            else -> old.copy(isLoading = false)
        }
    }
}