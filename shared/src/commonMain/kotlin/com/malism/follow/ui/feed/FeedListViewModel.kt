package com.malism.follow.ui.feed

import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.malism.follow.http.FeedRepository
import com.malism.follow.ui.Router
import com.malism.widget.mvi.BaseViewModel
import com.malism.widget.mvi.FailState
import com.malism.widget.mvi.InitIntent
import com.malism.widget.mvi.Intent
import com.malism.widget.mvi.LoadingState
import com.malism.widget.mvi.RefreshIntent
import com.malism.widget.mvi.StateChange
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.merge
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch

class FeedListViewModel(
) : BaseViewModel<FeedListViewState>(FeedListViewState()) {

    // 1. 保存当前分类参数（默认为"全部"）
    private val _currentFeed = MutableStateFlow(Router.FeedList())
    val currentFeed: StateFlow<Router.FeedList> = _currentFeed.asStateFlow()

    @OptIn(ExperimentalCoroutinesApi::class)
    val pageFeed = currentFeed.flatMapLatest { f ->
        FeedRepository.getEntriesPage(f.view, f.id)
    }.cachedIn(viewModelScope)

    @OptIn(ExperimentalCoroutinesApi::class)
    override fun processIntent(intent: Flow<Intent>): Flow<StateChange> {
        return merge(
            intent.filter { it is InitIntent || it is RefreshIntent }.flatMapConcat { _ ->
//                UserRepository.config()
//                UserRepository.getSession()
                FeedRepository.getSubscriptions().map { d ->
                    SubsState(d) as StateChange
                }.onStart {
                    emit(LoadingState(tag = 0))
                }.catch {
                    emit(FailState(throwable = it, tag = 0))
                }
            },
            intent.filterIsInstance<FeedListIntent>().flatMapConcat { i ->
                flow { emit(FeedListState(i.feed)) }
            },
            intent.filterIsInstance<SubscribeIntent>().flatMapConcat { i ->
                if (i.flag) {
                    FeedRepository.subscribe(i.feed.id, i.feed.type,
                        i.feed.url, i.feed.view, false)
                } else {
                    FeedRepository.unSubscribe(listOf(i.feed.id))
                }.map { d ->
                    SubscribeState(i.flag, d) as StateChange
                }.onStart {
                    emit(LoadingState(tag = 2))
                }.catch {
                    emit(FailState(throwable = it, tag = 2))
                }
            }
        )
    }

    override fun reduce(
        change: StateChange,
        old: FeedListViewState
    ): FeedListViewState {
        return when (change) {
            is SubsState -> {
                val hasFollow = old.subs?.firstOrNull { it.feedId == _currentFeed.value.id } != null
                old.copy(isSubLoading = false, hasFollow = hasFollow, subs = change.data)
            }
            is FeedListState -> {
                _currentFeed.value = change.feed
                val hasFollow = old.subs?.firstOrNull { it.feedId == change.feed.id } != null
                old.copy(hasFollow = hasFollow)
            }
            is SubscribeState -> {
                sendIntent(RefreshIntent())
                if (change.flag) {
                    old.copy(isLoading = false, hasFollow = change.data)
                } else {
                    old.copy(isLoading = false, hasFollow = !change.data)
                }
            }
            is LoadingState -> {
                if (change.tag == 0) {
                    old.copy(isSubLoading = true)
                } else if (change.tag == 2){
                    old.copy(isLoading = true)
                } else {
                    old
                }
            }
            is FailState -> {
                if (change.tag == 0) {
                    old.copy(isSubLoading = false)
                } else {
                    old.copy(isLoading = false)
                }
            }
            else ->  {
                old.copy(isLoading = false, isSubLoading = false)
            }
        }
    }
}