package com.malism.follow.ui.account

import com.malism.follow.http.UserRepository
import com.malism.widget.mvi.BaseViewModel
import com.malism.widget.mvi.FailState
import com.malism.widget.mvi.Intent
import com.malism.widget.mvi.LoadingState
import com.malism.widget.mvi.StateChange
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.merge
import kotlinx.coroutines.flow.onStart

class AccountViewModel: BaseViewModel<LoginState>() {

    override fun initial() = LoginState()

    @OptIn(ExperimentalCoroutinesApi::class)
    override fun processIntent(intent: Flow<Intent>): Flow<StateChange> {
        return merge(
            intent.filterIsInstance<LoginIntent>().flatMapConcat { i ->
                UserRepository.signIn(i.token, i.email, i.pass).map {
                    LoginChangeState() as StateChange
                }.onStart { emit(LoadingState())}
                    .catch { emit(FailState(it.message))}
            },
            intent.filterIsInstance<CaptchaIntent>().flatMapConcat {
                flow { emit(CaptchaStateChange(it.code))}
            }
        )
    }

    override fun reduce(
        change: StateChange,
        old: LoginState
    ): LoginState {
        return when(change) {
            is LoginChangeState -> old.copy(isLoading = false, isCaptcha = false, hasSign = true)
            is CaptchaStateChange -> old.copy(isLoading = change.code == 0,
                isCaptcha = (change.code == 0 || change.code == 2), hasSign = false)
            else -> old.copy(isLoading = false, isCaptcha = false, hasSign = false)
        }
    }
}