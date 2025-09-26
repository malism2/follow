package com.malism.follow.ui.account

import com.malism.widget.mvi.Intent
import com.malism.widget.mvi.StateChange
import com.malism.widget.mvi.ViewState

data class LoginState(
    val isCaptcha: Boolean = false,
    val isLoading: Boolean = false,
    val hasSign: Boolean = false
): ViewState

class CaptchaIntent(val code: Int): Intent

class LoginIntent(
    val token: String,
    val email: String,
    val pass: String,
): Intent

class LoginChangeState: StateChange
class CaptchaStateChange(val code: Int): StateChange