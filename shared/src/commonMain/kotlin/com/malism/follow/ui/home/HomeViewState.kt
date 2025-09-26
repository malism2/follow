package com.malism.follow.ui.home

import com.malism.follow.http.response.Entries
import com.malism.widget.mvi.ViewState

data class HomeViewState(
    val loading: Boolean = false,
    val data: List<Entries>? = null
): ViewState