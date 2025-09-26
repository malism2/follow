package com.malism.follow.ui.me

import com.malism.widget.mvi.ViewState

data class MeViewState(
    val hasLogin: Boolean = false,
    val name: String? = null,
    val avatar: String? = null
): ViewState