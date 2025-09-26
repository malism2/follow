package com.malism.follow.ui.subscription

import com.malism.follow.http.FeedRepository
import com.malism.follow.http.UserRepository
import com.malism.follow.http.response.Subscription
import com.malism.widget.mvi.BaseViewModel
import com.malism.widget.mvi.FailState
import com.malism.widget.mvi.InitIntent
import com.malism.widget.mvi.Intent
import com.malism.widget.mvi.LoadingState
import com.malism.widget.mvi.StateChange
import com.malism.widget.mvi.SuccessState
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.merge
import kotlinx.coroutines.flow.onStart

class SubscriptionViewModel: BaseViewModel<SubscriptionViewState>() {

    override fun initial() = SubscriptionViewState()

    @OptIn(ExperimentalCoroutinesApi::class)
    override fun processIntent(intent: Flow<Intent>): Flow<StateChange> {
        return merge(
            intent.filterIsInstance<InitIntent>().flatMapConcat { i ->
                UserRepository.config()
                UserRepository.getSession()
                FeedRepository.getSubscriptions().map { d ->
                    SuccessState(d) as StateChange
                }
            }.onStart { emit(LoadingState()) }
                .catch { emit(FailState(it.message))}
        )
    }

    override fun reduce(
        change: StateChange,
        old: SubscriptionViewState
    ): SubscriptionViewState {
        return when (change) {
            is SuccessState<*> -> { old.copy(isLoading = false, data = change.data as? List<Subscription>?) }
            is LoadingState -> old.copy(isLoading = true)
            else -> old.copy(isLoading = false)
        }
    }
}