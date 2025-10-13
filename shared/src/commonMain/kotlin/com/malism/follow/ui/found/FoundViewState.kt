package com.malism.follow.ui.found

import com.malism.follow.http.response.Trending
import com.malism.widget.mvi.StateChange
import com.malism.widget.mvi.ViewState

data class FoundViewState(
    val isLoading: Boolean = false,
    val trending: List<Trending>? = null
): ViewState

class FoundTradingState(val data: List<Trending>?): StateChange
