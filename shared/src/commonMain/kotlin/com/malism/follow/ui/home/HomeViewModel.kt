package com.malism.follow.ui.home

import com.malism.follow.http.Config
import com.malism.follow.http.DiscoverRepository
import com.malism.follow.http.FeedRepository
import com.malism.follow.http.UserRepository
import com.malism.follow.http.response.Entries
import com.malism.widget.mvi.BaseViewModel
import com.malism.widget.mvi.FailState
import com.malism.widget.mvi.InitIntent
import com.malism.widget.mvi.Intent
import com.malism.widget.mvi.LoadingState
import com.malism.widget.mvi.StateChange
import com.malism.widget.mvi.SuccessState
import com.malism.widget.utils.Logger
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.merge
import kotlinx.coroutines.flow.onStart

class HomeViewModel: BaseViewModel<HomeViewState>() {

    override fun initial(): HomeViewState {
        return HomeViewState()
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    override fun processIntent(intent: Flow<Intent>): Flow<StateChange> {
        return merge(
            intent.filterIsInstance<InitIntent>().flatMapConcat { i ->
                FeedRepository.getEntries(Config.View.ARTICLE).map { d ->
                    SuccessState(d) as StateChange
                }
            }.onStart { emit(LoadingState()) }
                .catch { emit(FailState(it.message))}
        )
    }

    override fun reduce(
        change: StateChange,
        old: HomeViewState
    ): HomeViewState {
        Logger.d("reduce change $change old $old")
        return when (change) {
            is LoadingState -> old.copy(loading = true)
            is SuccessState<*> -> old.copy(loading = false, data = change.data as? List<Entries>?)
            else -> old.copy(loading = false)
        }
    }
}