package com.malism.follow.ui.feed

import com.malism.follow.http.response.Entries
import com.malism.widget.mvi.ViewState

data class FeedListViewState(
    val isLoading: Boolean = false,
    val hasFollow: Boolean = false,
    val data: List<Entries>? = null
): ViewState