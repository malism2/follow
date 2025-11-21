package com.malism.follow.ui.feed

import com.malism.follow.http.response.Entries
import com.malism.widget.mvi.Intent
import com.malism.widget.mvi.StateChange
import com.malism.widget.mvi.ViewState

data class FeedDetailViewState(
    val isLoading: Boolean = false,
    val data: Entries? = null,
    val summary: String? = null,
    val readText: String? = null,
    val mineType: Int? = null
): ViewState

class ReadMoreIntent: Intent

class FeedDetailState(val data: Entries?, val summary: String?): StateChange
class ReadMoreState(val data: String?): StateChange
