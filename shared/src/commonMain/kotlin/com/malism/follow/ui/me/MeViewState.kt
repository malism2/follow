package com.malism.follow.ui.me

import com.malism.follow.http.response.UserInfo
import com.malism.widget.mvi.StateChange
import com.malism.widget.mvi.ViewState

data class MeViewState(
    val hasLogin: Boolean = false,
    val name: String? = null,
    val avatar: String? = null
): ViewState

class UserInfoState(val data: UserInfo?): StateChange
