package com.malism.follow.ui.me

import com.malism.follow.http.UserRepository
import com.malism.widget.mvi.BaseViewModel
import com.malism.widget.mvi.FailState
import com.malism.widget.mvi.InitIntent
import com.malism.widget.mvi.Intent
import com.malism.widget.mvi.LoadingState
import com.malism.widget.mvi.StateChange
import com.malism.widget.utils.Logger
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.merge
import kotlinx.coroutines.flow.onStart

class MeViewModel: BaseViewModel<MeViewState>(MeViewState()) {

    override fun processIntent(intent: Flow<Intent>): Flow<StateChange> {
        return merge(
            intent.filterIsInstance<InitIntent>().flatMapConcat { i ->
                UserRepository.getUserInfo().map { u ->
                    UserInfoState(u) as StateChange
                }
            }
        )
    }

    override fun reduce(
        change: StateChange,
        old: MeViewState
    ): MeViewState {
        return when (change) {
            is UserInfoState -> {
                val u = change.data
                Logger.d("user info $u")
                old.copy(
                    hasLogin = !u?.id.isNullOrBlank(),
                    name = u?.name,
                    avatar = u?.image
                )
            }
            else  -> old
        }
    }
}