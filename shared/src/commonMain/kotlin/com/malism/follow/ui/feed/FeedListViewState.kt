package com.malism.follow.ui.feed

import com.malism.follow.http.response.Subscription
import com.malism.follow.ui.Router
import com.malism.widget.mvi.Intent
import com.malism.widget.mvi.StateChange
import com.malism.widget.mvi.ViewState

data class FeedListViewState(
    val isSubLoading: Boolean = false,
    val hasFollow: Boolean = false,
    val isLoading: Boolean = false,
    val subs: List<Subscription>? = null,
): ViewState

class FeedListIntent(val feed: Router.FeedList): Intent
class SubscribeIntent(val feed: Router.FeedList, val flag: Boolean): Intent

class SubsState(val data: List<Subscription>?): StateChange
class FeedListState(val feed: Router.FeedList): StateChange
class SubscribeState(val flag: Boolean, val data: Boolean): StateChange
