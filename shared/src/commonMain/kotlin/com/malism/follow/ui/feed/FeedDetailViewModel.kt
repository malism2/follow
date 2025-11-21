package com.malism.follow.ui.feed

import com.malism.follow.http.FeedRepository
import com.malism.widget.mvi.BaseViewModel
import com.malism.widget.mvi.FailState
import com.malism.widget.mvi.InitIntent
import com.malism.widget.mvi.Intent
import com.malism.widget.mvi.LoadingState
import com.malism.widget.mvi.StateChange
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.merge
import kotlinx.coroutines.flow.onStart

class FeedDetailViewModel(private val id: String)
    : BaseViewModel<FeedDetailViewState>(FeedDetailViewState())
{

    override fun processIntent(intent: Flow<Intent>): Flow<StateChange> {
        return merge(
            intent.filterIsInstance<InitIntent>().flatMapConcat { i ->
                FeedRepository.getEntryDetail(id).map { d ->
                    FeedDetailState(d.first, d.second) as StateChange
                }.onStart {
                    emit(LoadingState())
                }.catch {
                    emit(FailState(it))
                }
            },
            intent.filterIsInstance<ReadMoreIntent>().flatMapConcat { i ->
                FeedRepository.getReadability(id).map { d ->
                    ReadMoreState(d?.content) as StateChange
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
        old: FeedDetailViewState
    ): FeedDetailViewState {
        return when(change) {
            is FeedDetailState -> {
                old.copy(
                    isLoading = false,
                    data = change.data,
                    readText = change.data?.entries?.content,
                    summary = change.summary,
                    mineType = change.data?.entries?.attachments?.firstOrNull()?.getType()
                )
            }
            is ReadMoreState -> old.copy(isLoading = false, readText = change.data)
            is LoadingState -> old.copy(isLoading = true)
            else -> old.copy(isLoading = false)
        }
    }
}