package com.malism.follow.ui.home

import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.malism.follow.http.Config
import com.malism.follow.http.FeedRepository
import com.malism.widget.mvi.BaseViewModel
import com.malism.widget.mvi.FailState
import com.malism.widget.mvi.InitIntent
import com.malism.widget.mvi.Intent
import com.malism.widget.mvi.LoadingState
import com.malism.widget.mvi.RefreshIntent
import com.malism.widget.mvi.StateChange
import com.malism.widget.utils.Logger
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.merge
import kotlinx.coroutines.flow.onStart

class HomeViewModel: BaseViewModel<HomeViewState>(HomeViewState()) {

    val pageEntries = FeedRepository.getEntriesPage(Config.View.ARTICLE).cachedIn(viewModelScope)

    @OptIn(ExperimentalCoroutinesApi::class)
    override fun processIntent(intent: Flow<Intent>): Flow<StateChange> {
        return merge(
//            intent.filter { it is InitIntent || it is RefreshIntent }.flatMapConcat { _ ->
//                FeedRepository.getEntries(Config.View.ARTICLE, null).map { d ->
//                    EntriesState(d) as StateChange
//                }.onStart {
//                    emit(LoadingState())
//                }.catch {
//                    emit(FailState(it))
//                }
//            }
        )
    }

    override fun reduce(
        change: StateChange,
        old: HomeViewState
    ): HomeViewState {
        Logger.d("reduce change $change old $old")
        return when (change) {
            is EntriesState -> old.copy(loading = false, data = change.data)
            is LoadingState -> old.copy(loading = true)
            else -> old.copy(loading = false)
        }
    }
}