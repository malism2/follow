package com.malism.follow.ui.feed

import com.malism.follow.http.response.Entries
import com.malism.widget.mvi.ViewState

data class FeedDetailViewState(
    val isLoadingState: Boolean = false,
    val data: Entries? = null
): ViewState